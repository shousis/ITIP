package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDate;
import java.util.List;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    static {
        objectMapper.registerModule(new JavaTimeModule());
    }
    
    public static void main(String[] args) {
        logger.info("Application started!");
        
        Person person = new Person(
            "Egor Gutnik",
            19,
            "egor@example.com",
            LocalDate.of(2006, 5, 15),
            List.of("reading", "programming", "sports")
        );
        
        try {
            String json = objectMapper.writeValueAsString(person);
            logger.info("Serialized JSON: {}", json);
            
            Person deserializedPerson = objectMapper.readValue(json, Person.class);
            logger.info("Deserialized object: {}", deserializedPerson);
            
        } catch (Exception e) {
            logger.error("JSON processing error: {}", e.getMessage());
        }
        
        logger.info("Application finished!");
    }
}