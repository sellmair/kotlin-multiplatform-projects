pluginManagement {
    repositories {
        mavenCentral()
    }

    plugins {
        val kotlinVersion = "2.4.21"
        kotlin("multiplatform") version kotlinVersion
    }
}

dependencyResolutionManagement {
    repositories {
        mavenLocal()
        mavenCentral()
    }
}
