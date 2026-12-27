import com.badlogic.gdx.jnigen.commons.Architecture
import com.badlogic.gdx.jnigen.gradle.JnigenExtension.*

plugins {
    id("java-library")
    id("com.badlogicgames.jnigen.jnigen-gradle") version "3.1.0"
}

val isReleaseBuild: Boolean
    get() = project.hasProperty("RELEASE")

val releaseRepositoryUrl: String
    get() = project.findProperty("RELEASE_REPOSITORY_URL")?.toString() ?: "https://ossrh-staging-api.central.sonatype.com/service/local/staging/deploy/maven2/"

val snapshotRepositoryUrl: String
    get() = project.findProperty("SNAPSHOT_REPOSITORY_URL")?.toString() ?: "https://central.sonatype.com/repository/maven-snapshots/"

val repositoryUsername: String
    get() = project.findProperty("MAVEN_USERNAME")?.toString() ?: ""

val repositoryPassword: String
    get() = project.findProperty("MAVEN_PASSWORD")?.toString() ?: ""

val jnigenVersion = property("jnigen.version") as String

dependencies {
    api("com.badlogicgames.jnigen:jnigen-loader:${jnigenVersion}")
    api("com.badlogicgames.jnigen:jnigen-runtime:${jnigenVersion}")
    implementation("com.badlogicgames.jnigen:jnigen-runtime-platform:${jnigenVersion}:natives-desktop")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly(files("build/jnigen/libs/gdx-box2d-natives-desktop.jar"))
}

tasks.javadoc {
    (options as StandardJavadocDocletOptions).apply {
        // TODO: Make gen rather generate valid javadoc
        addStringOption("Xdoclint:none,-missing", "-quiet")
    }
}

tasks.test {
    outputs.upToDateWhen { false }
    dependsOn("jnigenPackageAllDesktop")
    useJUnitPlatform()
}

jnigen {
    sharedLibName = "gdx-box2d"
    generator {
        outputPath = file("build/generated")
        basePackage = "com.badlogic.gdx.box2d"
        fileToParse = "box2d/box2d.h"
        // jnigen probes -m32 and host. Both probes must model the desktop size_t as 64 bits.
        // The generated FFI code checks sizeof and alignment against the real target headers.
        options = arrayOf("-I" + file("box2d/include").absolutePath, "-DNDEBUG", "-DB2_ENABLE_ASSERT",
            "-U__SIZE_TYPE__", "-D__SIZE_TYPE__=long long unsigned int")
    }

    all {
        val name = os.name.lowercase()

        val arch = architecture.name.lowercase() + (if(architecture == Architecture.x86 && bitness != Architecture.Bitness._32) "_" else "") + bitness.toSuffix()
        val combined = name + "_" + arch

        headerDirs += arrayOf("build/box2d/${combined}/include/")
        cFlags += arrayOf("-std=c17", "-fexceptions", "-DB2_ENABLE_ASSERT")
        cppFlags += arrayOf("-std=c++11", "-fexceptions", "-DB2_ENABLE_ASSERT")
        libraries += file("build/box2d/${combined}/libs/libbox2d.a").absolutePath
    }

    addLinux(x64, x86)
    addWindows(x64, x86)
}

allprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "signing")

    group = property("group") as String
    version = property("version") as String + if (isReleaseBuild) "" else "-SNAPSHOT"

    repositories {
        mavenCentral()
        maven {
            url = uri("https://oss.sonatype.org/content/repositories/snapshots/")
            mavenContent {
                snapshotsOnly()
            }
        }
    }

    configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8

        withSourcesJar()
        withJavadocJar()
    }

    configure<PublishingExtension> {
        publications {
            withType(MavenPublication::class) {
                pom {
                    name = property("POM_NAME") as String
                    description = property("POM_DESCRIPTION") as String
                    url = property("POM_URL") as String
                    licenses {
                        license {
                            name = property("POM_LICENCE_NAME") as String
                            url = property("POM_LICENCE_URL") as String
                            distribution = property("POM_LICENCE_DIST") as String
                        }
                    }
                    developers {
                        developer {
                            id = "Tomski"
                            name = "Tom Wojciechowski"
                            email = "tomwojciechowski@asidik.com"
                        }
                    }
                    scm {
                        connection = property("POM_SCM_CONNECTION") as String
                        developerConnection = property("POM_SCM_DEV_CONNECTION") as String
                        url = property("POM_SCM_URL") as String
                    }
                }
            }
            register("mavenJava", MavenPublication::class) {
                from(components["java"])

                versionMapping {
                    usage("java-api") {
                        fromResolutionOf("runtimeClasspath")
                    }
                    usage("java-runtime") {
                        fromResolutionResult()
                    }
                }
            }
        }
        repositories {
            maven {
                url = if(isReleaseBuild) uri(releaseRepositoryUrl) else uri(snapshotRepositoryUrl)

                if (repositoryUsername.isNotEmpty() || repositoryPassword.isNotEmpty()) {
                    credentials {
                        username = repositoryUsername
                        password = repositoryPassword
                    }
                }
            }
        }
    }

    val publishing = extensions.getByType<PublishingExtension>()
    configure<SigningExtension> {
        useGpgCmd()
        sign(publishing.publications)
    }

    //Simply using "required" in signing block doesn't work because taskGraph isn't ready yet.
    gradle.taskGraph.whenReady {
        tasks.withType<Sign> {
            onlyIf { isReleaseBuild }
        }
    }
}
