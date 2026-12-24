plugins {
    id("io.micronaut.build.internal.openrewrite-module")
}

dependencies {
    api(libs.micronaut.rewrite)
    constraints {
        api(libs.guava) {
            because("refaster-support brings in Guava 33.6.0-jre (GHSA-xxph-c9ww-hj94)")
        }
        api(libs.jackson.core) {
            because("OpenRewrite uses Jackson 2.21.5, which has multiple deserialization vulnerabilities")
        }
        api(libs.jackson.databind)
        api(libs.micrometer.core) {
            because("rewrite-core pins micrometer-core 1.9.17, which is affected by GHSA-g3pr-3p32-fp23")
        }
    }
}
