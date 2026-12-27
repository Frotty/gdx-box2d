from pathlib import Path

# jnigen writes into build/generated. Keep the handwritten assertion class in src.
root = Path(__file__).resolve().parents[1]
src = root / "build/generated"
dst = root / "src/main/java"
box = Path("com/badlogic/gdx/box2d")
if not (src / box / "structs/b2JointDef.java").exists():
    raise SystemExit("Generate the 3.2 bindings before applying the Java hooks")


def replace(text, old, new):
    if text.count(old) != 1:
        raise ValueError(f"Expected exactly one occurrence of {old!r}")
    return text.replace(old, new)


for f in src.rglob("*.java"):
    text = f.read_text(encoding="utf-8")
    if f.name == "Box2d.java":
        # C array parameters decay to pointers. A cast to the array type is invalid C++.
        text = replace(text, "id, (uint32_t[3])values", "id, (uint32_t*)values")
        text = replace(text, "b2LoadContactId((uint32_t[3])values", "b2LoadContactId((uint32_t*)values")
        text = replace(text, "        CHandler.init();", """        new com.badlogic.gdx.jnigen.loader.SharedLibraryLoader().load("gdx-box2d");
        CHandler.init();""")
        text = replace(text, "        init(IllegalArgumentException.class, CXXException.class);", """        init(IllegalArgumentException.class, CXXException.class);
        // The native handler is process-wide. The closure must outlive all worlds.
        b2SetAssertCallback(ClosureObject.fromClosure((condition, fileName, lineNumber) -> {
            throw new Box2dAssertionError("BOX2D ASSERTION: " + condition.getString() + ", " + fileName.getString() + ", line " + lineNumber);
        }));""")
    if f.name == "b2WorldDef.java":
        # Pointing already exposes int getCapacity() for its storage.
        text = replace(text, "b2Capacity getCapacity()", "b2Capacity copyCapacity()")
    output = dst / f.relative_to(src)
    output.parent.mkdir(exist_ok=True, parents=True)
    output.write_text("// Regenerated for Box2D 3.2.0 in the Frotty desktop fork.\n" +
                      "\n".join(line.rstrip() for line in text.splitlines()) + "\n", encoding="utf-8", newline="\n")
