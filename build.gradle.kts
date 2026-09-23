plugins {
    java
    `maven-publish`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(8)
    }
}

group = "com.tcoded.lightlibs"
version = "0.0.23"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()

    var passed = 0
    var failed = 0
    var skipped = 0

    afterTest(KotlinClosure2({ _: TestDescriptor, result: TestResult ->
        when (result.resultType) {
            TestResult.ResultType.SUCCESS -> passed++
            TestResult.ResultType.FAILURE -> failed++
            TestResult.ResultType.SKIPPED -> skipped++
        }
    }))

    doLast {
        println("\n--- Test Results ---")
        println("Passed:  $passed")
        println("Failed:  $failed")
        println("Skipped: $skipped")
        println("Total:   ${passed + failed + skipped}")
    }
}

tasks.build {
    dependsOn(tasks.test)
}

publishing {
    publications {
        create<MavenPublication>("mavenJavaLocal") {
            from(components["java"])
        }
    }
}

val enablePublishing: Boolean = project.findProperty("enableUploadPublish")?.toString()?.toBoolean() == true

if (enablePublishing) {
    publishing {
        repositories {
            maven {
                name = "reposilite"
                url = uri("https://repo.tcoded.com/releases")

                credentials {
                    username = project.findProperty("REPOSILITE_USER")?.toString()
                            ?: System.getenv("REPOSILITE_USER")
                            ?: error("REPOSILITE_USER property or environment variable is not set")
                    password = project.findProperty("REPOSILITE_PASS")?.toString()
                            ?: System.getenv("REPOSILITE_PASS")
                            ?: error("REPOSILITE_PASS property or environment variable is not set")
                }

                authentication {
                    register<BasicAuthentication>("basic")
                }
            }
        }
    }

    tasks.named("publishMavenJavaLocalPublicationToReposiliteRepository") {
        dependsOn(tasks.jar)
    }

}