package org.example;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    
    public static void main(String[] args) {
        logger.info("Program started");
        
        readBuildPassport();
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a word: ");
        String input = scanner.nextLine();
        
        String reversed = StringProcessor.reverse(input);
        String capitalized = StringUtils.capitalize(input);
        
        System.out.println("Reversed: " + reversed);
        System.out.println("Capitalized: " + capitalized);
        
        logger.info("Input: {}", input);
        logger.info("Reversed: {}", reversed);
        logger.info("Capitalized: {}", capitalized);
        
        scanner.close();
        
        logger.info("Program finished");
    }
    
    private static void readBuildPassport() {
        try (InputStream input = Main.class.getClassLoader()
                .getResourceAsStream("build-passport.properties")) {
            
            if (input == null) {
                logger.warn("build-passport.properties not found");
                return;
            }
            
            Properties props = new Properties();
            props.load(input);
            
            logger.info("=== Build Passport ===");
            logger.info("User: {}", props.getProperty("build.user"));
            logger.info("OS: {}", props.getProperty("build.os"));
            logger.info("Java version: {}", props.getProperty("build.java"));
            logger.info("Build time: {}", props.getProperty("build.time"));
            logger.info("Message: {}", props.getProperty("build.message"));
            
        } catch (Exception e) {
            logger.error("Error reading build-passport.properties", e);
        }
    }
}