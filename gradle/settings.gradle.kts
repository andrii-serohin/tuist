rootProject.name = "tuist-gradle-plugin"

plugins {
    id("dev.tuist") version "0.23.2"
}

tuist {
    coverage {
        enabled = true
    }
}

buildCache {
    local {
        isEnabled = System.getenv("CI") == null
    }
}
