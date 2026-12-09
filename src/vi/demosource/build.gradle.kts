import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "Demo Source"
    versionCode = 1
    contentWarning = ContentWarning.SAFE

    source {
        lang = "vi"
        baseUrl = "https://example.com"
    }
}
