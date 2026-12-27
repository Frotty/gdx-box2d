plugins {
    id("java-library")
}

val gdxVersion = property("gdx.version") as String

dependencies {
    api(project(":"))
    api("com.badlogicgames.gdx:gdx:${gdxVersion}")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly(files(rootProject.file("build/jnigen/libs/gdx-box2d-natives-desktop.jar")))
    testImplementation("com.badlogicgames.gdx:gdx-platform:${gdxVersion}:natives-desktop")
    testImplementation("com.badlogicgames.gdx:gdx-backend-lwjgl3:${gdxVersion}")
}

tasks.test {
    outputs.upToDateWhen { false }
    dependsOn(":jnigenPackageAllDesktop")
    useJUnitPlatform()
}
