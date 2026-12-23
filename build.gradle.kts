import gg.meza.stonecraft.mod

plugins {
    id("gg.meza.stonecraft")
    id("com.hypherionmc.modutils.modpublisher") version "2.2.4"
    `maven-publish`
}

loom {
    version = project.mod.version
    enableTransitiveAccessWideners = true
    runs.named("client") {
        programArgs("--uuid", "00000000-0000-0000-0000-000000000000")
    }
}


modSettings {
    clientOptions {
        fov = 110
        guiScale = 3
        narrator = false
        darkBackground = true
        musicVolume = 0.0
    }

    variableReplacements =
        mapOf(
            "minecraftVersionVirtual" to stonecutter.current.version,
            "forgeLoaderVersion" to
                if (project.mod.isForge) {
                    project.mod
                        .prop("forge_version")
                        .substringAfter("-")
                        .substringBefore(".")
                } else {
                    ""
                },
        )
}

java {
    val javaVersion = when {
        // 1.21.1 targets Java 21
        stonecutter.current.project.startsWith("1.21.1") -> 21
        // 26.2 and 26.3 both target Java 25
        stonecutter.current.project.startsWith("26.1") -> 25
        stonecutter.current.project.startsWith("26.1.1") -> 25
        stonecutter.current.project.startsWith("26.1.2") -> 25
        stonecutter.current.project.startsWith("26.2") -> 25
        stonecutter.current.project.startsWith("26.3") -> 25
        stonecutter.current.project.startsWith("26.4") -> 25
        stonecutter.current.project.startsWith("26.4.1") -> 25
        else -> 21
    }
    toolchain.languageVersion.set(JavaLanguageVersion.of(javaVersion))
}


dependencies {
    val archApiVersion = project.mod.prop("architectury_api_version")

    when {
        project.mod.isFabric -> {
            implementation("dev.architectury:architectury-fabric:$archApiVersion")
            api("teamreborn:energy:${project.mod.prop("energy")}")
        }
        stonecutter.current.project.endsWith("-neoforge") -> {
            implementation("dev.architectury:architectury-neoforge:$archApiVersion")
        }
    }
}

val modVersion = project.version.toString()
val mcVersion2 = stonecutter.current.version
val loaderName = stonecutter.current.project.substringAfterLast('-', stonecutter.current.project)

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifact(tasks.named("jar"))
            groupId = "com.github.starcatcher21.starlib"
            artifactId = "${modVersion}-${mcVersion2}"
            version = loaderName
        }
    }
}

val loader = project.name.substringAfterLast('-')
val mcVersion = project.name.substringBeforeLast('-')

tasks.named("publishMod") {
    dependsOn(if (tasks.names.contains("remapJar")) "remapJar" else "jar")
}

val dotenv: Map<String, String> = rootProject.file(".env")
    .takeIf { it.exists() }
    ?.readLines()
    ?.map { it.trim() }
    ?.filter { it.isNotEmpty() && !it.startsWith("#") && "=" in it }
    ?.associate {
        it.substringBefore("=").trim() to
                it.substringAfter("=").trim().removeSurrounding("\"")
    }
    ?: emptyMap()

fun secret(name: String): String? =
    providers.environmentVariable(name).orNull ?: dotenv[name]

publisher {
    apiKeys {
        modrinth(secret("MODRINTH_TOKEN"))
        curseforge(secret("CURSE_TOKEN"))
    }

    modrinthID.set("cQ18s4e8")
    curseID.set("1634651")


    versionType.set("release")
    projectVersion.set("${property("mod.version")}+$mcVersion-$loader")
    displayName.set("Starlib ${property("mod.version")} [$loader $mcVersion]")

    if (loader == "fabric") {
        modrinthDepends { required("fabric-api") }
        curseDepends { required("fabric-api") }
    }
    modrinthDepends {
        required("architectury-api")
    }
    curseDepends {
        required("architectury-api")
    }

    gameVersions.set(listOf(mcVersion))
    changelog.set(rootProject.file("CHANGELOG.md").takeIf { it.exists() }?.readText() ?: "No changelog provided.")
    loaders.set(listOf(loader))
    curseEnvironment.set("both")

    artifact.set(
        if (tasks.names.contains("remapJar")) tasks.named("remapJar") else tasks.named("jar")
    )
}
