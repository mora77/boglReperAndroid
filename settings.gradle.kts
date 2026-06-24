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

rootProject.name = "BOGLReperAndroid"
//modulo app
include(":app")
//modulo core
include(":core:common")
include(":core:navigation")
include(":core:designsystem")
//modulo de oos features
include(":feature:auth")
include(":feature:home")
include(":feature:onboarding")
include(":feature:performance")
include(":feature:repertoire")
include(":feature:statistics")
