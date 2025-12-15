pluginManagement {
    repositories {
        mavenCentral()
        google()
        gradlePluginPortal()
        // Альтернативные зеркала
        maven {
            url = uri("https://maven.aliyun.com/repository/public")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/google")
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        // Альтернативные зеркала для Kotlin
        maven {
            url = uri("https://maven.aliyun.com/repository/public")
        }
        maven {
            url = uri("https://maven.aliyun.com/repository/google")
        }
        google()
    }
}

rootProject.name = "Android_First_HM"
include(":app")
