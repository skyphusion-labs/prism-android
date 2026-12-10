plugins {
  kotlin("jvm") version "2.4.21" apply false
  kotlin("plugin.serialization") version "2.4.21" apply false
  kotlin("android") version "2.4.21" apply false
  kotlin("plugin.compose") version "2.4.21" apply false
  id("com.android.application") version "9.5.3" apply false
}

// Dependabot: Netty / BouncyCastle / jose4j / jdom2 arrive only on the
// Android Gradle Plugin + tooling *build* classpath (grpc-netty, signing,
// jetifier). They are not on the app releaseRuntimeClasspath. Force patched
// versions so the dependency graph / Dependabot alerts clear without waiting
// on a Google AGP pin. See docs/dependabot.md.
//
// Note: strings are inlined inside each force() because buildscript {} has its
// own script scope and cannot see top-level vals from the outer root script.

buildscript {
  repositories {
    google()
    mavenCentral()
  }
  configurations.configureEach {
    resolutionStrategy {
      force(
        "io.netty:netty-buffer:4.2.21.Final",
        "io.netty:netty-codec:4.2.21.Final",
        "io.netty:netty-codec-http:4.2.21.Final",
        "io.netty:netty-codec-http2:4.2.21.Final",
        "io.netty:netty-codec-socks:4.2.21.Final",
        "io.netty:netty-common:4.2.21.Final",
        "io.netty:netty-handler:4.2.21.Final",
        "io.netty:netty-handler-proxy:4.2.21.Final",
        "io.netty:netty-resolver:4.2.21.Final",
        "io.netty:netty-transport:4.2.21.Final",
        "io.netty:netty-transport-native-unix-common:4.2.21.Final",
        "org.bouncycastle:bcprov-jdk18on:1.87",
        "org.bouncycastle:bcpkix-jdk18on:1.87",
        "org.bouncycastle:bcutil-jdk18on:1.87",
        "org.bitbucket.b_c:jose4j:0.9.7",
        "org.jdom:jdom2:2.0.6.1",
        "com.google.protobuf:protobuf-java:4.36.2",
        "com.google.protobuf:protobuf-kotlin:4.36.2",
        "com.google.protobuf:protobuf-java-util:4.36.2",
        "org.apache.commons:commons-compress:1.28.0",
        "org.apache.commons:commons-lang3:3.22.0",
        "org.apache.httpcomponents:httpclient:4.5.14",
        "com.google.guava:guava:33.8.0-jre",

      )
    }
  }
}

allprojects {
  buildscript {
    repositories {
      google()
      mavenCentral()
    }
    configurations.configureEach {
      resolutionStrategy {
        force(
          "io.netty:netty-buffer:4.2.21.Final",
          "io.netty:netty-codec:4.2.21.Final",
          "io.netty:netty-codec-http:4.2.21.Final",
          "io.netty:netty-codec-http2:4.2.21.Final",
          "io.netty:netty-codec-socks:4.2.21.Final",
          "io.netty:netty-common:4.2.21.Final",
          "io.netty:netty-handler:4.2.21.Final",
          "io.netty:netty-handler-proxy:4.2.21.Final",
          "io.netty:netty-resolver:4.2.21.Final",
          "io.netty:netty-transport:4.2.21.Final",
          "io.netty:netty-transport-native-unix-common:4.2.21.Final",
          "org.bouncycastle:bcprov-jdk18on:1.87",
          "org.bouncycastle:bcpkix-jdk18on:1.87",
          "org.bouncycastle:bcutil-jdk18on:1.87",
          "org.bitbucket.b_c:jose4j:0.9.7",
          "org.jdom:jdom2:2.0.6.1",
        "com.google.protobuf:protobuf-java:4.36.2",
        "com.google.protobuf:protobuf-kotlin:4.36.2",
        "com.google.protobuf:protobuf-java-util:4.36.2",
        "org.apache.commons:commons-compress:1.28.0",
        "org.apache.commons:commons-lang3:3.22.0",
        "org.apache.httpcomponents:httpclient:4.5.14",
        "com.google.guava:guava:33.8.0-jre",

        )
      }
    }
  }
  configurations.configureEach {
    resolutionStrategy {
      force(
        "io.netty:netty-buffer:4.2.21.Final",
        "io.netty:netty-codec:4.2.21.Final",
        "io.netty:netty-codec-http:4.2.21.Final",
        "io.netty:netty-codec-http2:4.2.21.Final",
        "io.netty:netty-codec-socks:4.2.21.Final",
        "io.netty:netty-common:4.2.21.Final",
        "io.netty:netty-handler:4.2.21.Final",
        "io.netty:netty-handler-proxy:4.2.21.Final",
        "io.netty:netty-resolver:4.2.21.Final",
        "io.netty:netty-transport:4.2.21.Final",
        "io.netty:netty-transport-native-unix-common:4.2.21.Final",
        "org.bouncycastle:bcprov-jdk18on:1.87",
        "org.bouncycastle:bcpkix-jdk18on:1.87",
        "org.bouncycastle:bcutil-jdk18on:1.87",
        "org.bitbucket.b_c:jose4j:0.9.7",
        "org.jdom:jdom2:2.0.6.1",
        "com.google.protobuf:protobuf-java:4.36.2",
        "com.google.protobuf:protobuf-kotlin:4.36.2",
        "com.google.protobuf:protobuf-java-util:4.36.2",
        "org.apache.commons:commons-compress:1.28.0",
        "org.apache.commons:commons-lang3:3.22.0",
        "org.apache.httpcomponents:httpclient:4.5.14",
        "com.google.guava:guava:33.8.0-jre",

      )
    }
  }
}
