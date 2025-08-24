package com.messaging.messaging.producer;

import com.messaging.messaging.entity.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;


@Configuration
public class StudentProducer {


    @Bean
    public Supplier<Student> produce(){
        return this::getStudentData;
    }

    public Student getStudentData(){
        return Student.builder()
                .name("mohan").city("pune")
                .marks(90.78).build();
    }




}
