rootProject.name = "IsaiX"

pluginManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/interactive")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

include(":app")
include(":core:audio")
include(":core:network")
include(":core:database")
include(":core:model")
include(":core:designsystem")
include(":feature:home")
include(":feature:player")
include(":feature:search")
include(":feature:library")
include(":feature:lyrics")
include(":feature:settings")
include(":feature:download")
