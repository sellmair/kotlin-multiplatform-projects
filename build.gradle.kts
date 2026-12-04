plugins {
    kotlin("multiplatform") version "2.4.21"
}

kotlin {
    jvm().binaries {
        this.executable {
            this.mainClass = "MainKt"
        }
    }

    macosArm64 {
        binaries {
            executable {
                entryPoint = "main"
            }
        }
    }
}

