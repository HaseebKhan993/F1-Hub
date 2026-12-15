pluginManagement {
    repositories {
        google {
            content { includeGroupByRegex("com[.]android.*"); includeGroupByRegex("androidx.*"); includeGroupByRegex("com[.]google.*") }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
rootProject.name = "Pitwall"
include(":core", ":app")
