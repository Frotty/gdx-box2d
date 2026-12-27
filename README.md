# gdx-box2d for Box2D 3.2.0

This desktop fork of [libgdx/gdx-box2d](https://github.com/libgdx/gdx-box2d)
targets Windows and Linux x86-64. The submodule pins
[Box2D 3.2.0](https://github.com/erincatto/box2d/tree/178495ba35695aefe9c321e569d2277f06db3b90).
Keep the Java bindings, utilities and native JAR at the same revision.
The fork uses the local Maven group `io.github.frotty` and version `3.2.0-1`.

## Build both desktop libraries

On Linux x86-64 use a JDK 21, CMake 3.22 or newer, GCC, G++ and the MinGW-w64
x86-64 cross compiler. Start with a clean clone and run the following.

```sh
git submodule update --init
./gradlew -PRELEASE jnigen :jar :gdx-box2d-utils:jar generatePomFileForMavenJavaPublication generatePomFileForJniPlatformPublication
bash tools/build-desktop.sh
./gradlew -PRELEASE jnigenPackageAllDesktop test
```

The two Java JARs are in `build/libs` and `gdx-box2d-utils/build/libs`.
Use `build/jnigen/libs/gdx-box2d-natives-desktop.jar` as the
`gdx-box2d-platform` artifact with classifier `natives-desktop`.
To test the same binaries on Windows, copy both native library directories
under `build/jnigen/libs` and run the last command with `gradlew.bat`.
The release flag sets the version for local packaging. No publishing is required.

## Updating the C API

The checked-in Java sources are generated from the submodule. With clang,
libclang, 32-bit libc development headers and Python 3.10+ installed, regenerate
in a clean tree before the build above.

```sh
LIBCLANG_DISABLE_CRASH_RECOVERY=1 JAVA_TOOL_OPTIONS="-XX:TieredStopAtLevel=1" ./gradlew jnigenGenerateBindings
python3 tools/install-bindings.py
```

The generator probes both word sizes. Both are configured for 64-bit
`size_t` because these bindings target x86-64. Check removed API files when
updating headers. The installer reapplies the loader, assertion callback,
C array parameter casts for contact IDs and `copyCapacity()` accessor.
The 3.2 joint definitions place body IDs and local frames under `base()`.
See [the migration notes](https://box2d.org/documentation/md_release__notes__v320.html)
and the slider test in `Box2d32Test`.

## Usage

At first, you need to call `com.badlogic.gdx.box2d.Box2d#initialize`. This will load the shared libraries and set up the native code.
After that, `com.badlogic.gdx.box2d.Box2d` provides all entry points into Box2D.

### Closure
Closures can be allocated with `ClosureObject#fromClosure`.

### Memory handling
Structs and Pointer are part of the java GC cycle. If a struct/pointer gets allocated in java, it will be freed once the GC collects the java object.
All pointer types provide constructors to make them not freed by GC. You need to free those manually.
Closures always need to be freed manually.
If a box2d method returns a pointer, it will not be registered for GC.

> [!NOTE]
> For more information on the bindings see the [documentation](https://github.com/libgdx/gdx-jnigen/blob/master/RUNTIME.MD#the-runtime).

### Working with VoidPointer context or user data
Box2d supports passing a `void*` context to callbacks or attaching user data to a type.
In java interop, we usually want this to be a java object. In a thread-safe manner, this can be implemented with an ID table.
```java
public class Box2DIDFactory<T> {

    private long id = 0;
    private LongMap<T> map = new LongMap<>();

    public VoidPointer putData(T obj) {
        synchronized (this) {
            id += 1;
            map.put(id, obj);
            return new VoidPointer(id, false);
        }
    }

    public void putData(T obj, VoidPointer pointer) {
        synchronized (this) {
            id += 1;
            map.put(id, obj);
            pointer.setPointer(id);
        }
    }

    public long putDataRaw(T obj) {
        synchronized (this) {
            id += 1;
            map.put(id, obj);
            return id;
        }
    }

    public T obtainData(VoidPointer pointer) {
        synchronized (this) {
            return map.get(pointer.getPointer());
        }
    }

    public T obtainDataRaw(long pointer) {
        synchronized (this) {
            return map.get(pointer);
        }
    }
}
```

This is a very barebones example. It assumes you would want a factory per type. It is also designed thread-safe, which is not necessary.


## Assertions

The build enables native assertions. Initialization installs a process-wide
handler that throws `Box2dAssertionError` on a failed check. Applications can
replace it with `b2SetAssertCallback`. Keep the closure alive as long as
Box2D can call it.
