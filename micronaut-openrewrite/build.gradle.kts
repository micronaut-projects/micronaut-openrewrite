plugins {
    id("io.micronaut.build.internal.openrewrite-module")
}

dependencies {
    api(libs.micronaut.rewrite)
    constraints {
        // rewrite-core pins micrometer-core 1.9.17, which is affected by GHSA-g3pr-3p32-fp23
        api(libs.micrometer.core)
        api(libs.jackson2.core) {
            because("fixes GHSA-7hhh-6rmp-j9qf and GHSA-p6pp-m3f8-5c89 in the OpenRewrite transitive dependencies")
        }
        api(libs.jackson2.databind) {
            because("fixes GHSA-cxp5-3px4-pw24, GHSA-gx83-3vf8-gh7j, GHSA-q4xh-88c3-wmh7, GHSA-wjgm-6hv5-3cvf and GHSA-wv8q-qhhj-9h54 in the OpenRewrite transitive dependencies")
        }
        api(libs.guava) {
            because("fixes GHSA-xxph-c9ww-hj94 in the OpenRewrite transitive dependencies")
        }
    }
}
