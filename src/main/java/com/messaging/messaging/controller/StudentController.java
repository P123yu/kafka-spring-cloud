//package com.messaging.messaging.controller;
//
//import com.messaging.messaging.entity.Student;
//import com.messaging.messaging.producer.StudentProducer;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@CrossOrigin
//@RequestMapping("/student")
//public class StudentController {
//
//    @Autowired
//    private StudentProducer studentProducer;
//
////    @PostMapping("/create")
////    public Supplier<Student> sendMessage(@RequestBody Student student){
////        System.out.println("called");
////        return studentProducer.produce(student);
////    }
//
//
//    @PostMapping("/create")
//    public String sendMessage(@RequestBody Student student){
//        System.out.println("called");
//        return studentProducer.produce(student);
//    }
//
//}
