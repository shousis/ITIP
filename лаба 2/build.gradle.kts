plugins {
    id("java")
    id("application")
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

group = "org.example"
version = "1.0-SNAPSHOT"

application {
    mainClass = "org.example.Main"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":string-utils"))
    implementation("org.apache.commons:commons-lang3:3.12.0")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    implementation("org.slf4j:slf4j-api:2.0.9")
    
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    manifest {
        attributes(Pair("Main-Class", "org.example.Main"))
    }
}

abstract class PrintInfoTask : DefaultTask() {
    
    @TaskAction
    fun print() {
        println("======================================")
        println("My first custom Gradle task!")
        println("Project: ${project.name}")
        println("Gradle version: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Print project info"
}

abstract class GenerateBuildPassportTask : DefaultTask() {
    
    @TaskAction
    fun generate() {

        val resourcesDir = project.file("src/main/resources")
        resourcesDir.mkdirs()
        

        val outputFile = resourcesDir.resolve("build-passport.properties")
        
        
        val userName = System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"
        val osName = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        
        
        val buildTime = "Build completed successfully"
        
        val welcomeMessage = "Hello from Gradle build!"
        
        
        outputFile.writeText(
            "build.user=$userName\n" +
            "build.os=$osName\n" +
            "build.java=$javaVersion\n" +
            "build.time=$buildTime\n" +
            "build.message=$welcomeMessage"
        )
        
        println("Generated build-passport.properties at ${outputFile.absolutePath}")
    }
}

tasks.register<GenerateBuildPassportTask>("generateBuildPassport") {
    group = "Custom"
    description = "Generates build-passport.properties with build info"
}

tasks.named("processResources") {
    dependsOn(tasks.named("generateBuildPassport"))
}