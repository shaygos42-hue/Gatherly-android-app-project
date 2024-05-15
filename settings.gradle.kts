pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // Mapbox Maven repository
        maven {
            url = uri("https://api.mapbox.com/downloads/v2/releases/maven")
            authentication.create<BasicAuthentication>("basic")
            credentials {
                username = "mapbox"
                password =
                    "sk.eyJ1Ijoia2ltY2FiaWdhcyIsImEiOiJjbHZkbm10MGswMHFhMnFsbXdhNDZ3bzlrIn0.ka4hJYiyZD_jDq8VssDE_Q"
            }

        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "Gatherly"
include(":app")
 