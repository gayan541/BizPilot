pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "BizPilot"
include(":app")
include(":core")
include(":domain")
include(":data")
include(":feature-auth")
include(":feature-dashboard")
include(":feature-customers")
include(":feature-plans")
include(":feature-attendance")
include(":feature-ai")
