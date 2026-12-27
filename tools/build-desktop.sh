#!/usr/bin/env bash
# Build the Box2D submodule and the two JNI libraries from the same revision.
set -euo pipefail
cd "$(dirname "$0")/.."
root=$PWD
src=build/jnigen/jni
lib=build/jnigen/libs
test -f "$src/com_badlogic_gdx_box2d_Box2d.cpp" || { echo "Run ./gradlew jnigen first" >&2; exit 1; }

for os in linux windows; do
    target=${os}_x86_64
    dep="$root/build/box2d/$target"
    build="$root/build/cmake/$target"
    cmake -B "$build" -S "$root/box2d" -DCMAKE_BUILD_TYPE=Release \
        "-DCMAKE_TOOLCHAIN_FILE=$root/box2d_build/toolchain_$target.cmake" \
        -DBOX2D_SAMPLES=OFF -DBOX2D_UNIT_TESTS=OFF -DBOX2D_BENCHMARKS=OFF \
        -DBOX2D_PROFILE=OFF -DBOX2D_VALIDATE=OFF -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
        "-DCMAKE_C_FLAGS=-fexceptions -DB2_ENABLE_ASSERT" \
        "-DCMAKE_STAGING_PREFIX=$dep" "-DCMAKE_INSTALL_LIBDIR=$dep/libs"
    cmake --build "$build" --parallel "${JOBS:-4}"
    cmake --install "$build"
    if [[ $os == windows ]]; then
        cxx=x86_64-w64-mingw32-g++
        plat=win32
        out="$lib/windows64/gdx-box2d64.dll"
        flags=(-static -static-libstdc++ -static-libgcc)
    else
        cxx=g++
        plat=linux
        out="$lib/linux64/libgdx-box2d64.so"
        flags=(-pthread -Wl,--no-undefined)
    fi
    mkdir -p "$(dirname "$out")"
    "$cxx" -std=c++17 -fexceptions -DB2_ENABLE_ASSERT -DNDEBUG -O2 -fPIC -shared \
        -I"$src" -I"$src/jni-headers" -I"$src/jni-headers/$plat" -I"$dep/include" \
        "$src"/*.cpp "$dep/libs/libbox2d.a" "${flags[@]}" -lm -o "$out"
done
