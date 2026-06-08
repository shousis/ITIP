package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Person {
    @JsonProperty("full_name")
    private String name;
    private int age;
    private String email;
    private LocalDate birthDate;
    private List<String> hobbies;
    
    public Person() {
        this.hobbies = new ArrayList<>();
    }
    
    public Person(String name, int age, String email, LocalDate birthDate, List<String> hobbies) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.birthDate = birthDate;
        
        this.hobbies = (hobbies != null) ? new ArrayList<>(hobbies) : new ArrayList<>();
    }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    
    public List<String> getHobbies() { 
        
        return Collections.unmodifiableList(hobbies);
    }
    
    public void setHobbies(List<String> hobbies) {
        
        this.hobbies = (hobbies != null) ? new ArrayList<>(hobbies) : new ArrayList<>();
    }
    
    @Override
    public String toString() {
        return String.format("Person{name='%s', age=%d, email='%s', birthDate=%s, hobbies=%s}",
                name, age, email, birthDate, hobbies);
    }
}