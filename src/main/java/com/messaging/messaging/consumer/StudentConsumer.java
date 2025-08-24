//////package com.messaging.messaging.consumer;
//////
//////
//////import org.springframework.context.annotation.Bean;
//////import org.springframework.integration.support.MessageBuilder;
//////import org.springframework.messaging.Message;
//////import org.springframework.stereotype.Component;
//////
//////import java.util.function.Supplier;
//////
//////@Component
//////public class StudentConsumer {
//////
//////
//////    @Bean
//////    public Supplier<Message<String>> studentProducer() {
//////        return () -> {
//////            // Create your message here
//////            String studentMessage = "New student data";
//////            return MessageBuilder
//////                    .withPayload(studentMessage)
//////                    .setHeader("custom-header", "some-value")
//////                    .build();
//////        };
//////    }
//////}
////
////
////package com.messaging.messaging.consumer;
////
////
////import com.messaging.messaging.entity.Student;
////import org.springframework.context.annotation.Bean;
////import org.springframework.stereotype.Component;
////
////import java.util.function.Consumer;
////
////@Component
////public class StudentConsumer {
////
////    @Bean
////    public Consumer<Student> consume() {
////        return student -> System.out.println("student "+student);
////    }
////}
////
////
//
//
//
//
////package com.messaging.messaging.consumer;
////
////
////import org.springframework.context.annotation.Bean;
////import org.springframework.integration.support.MessageBuilder;
////import org.springframework.messaging.Message;
////import org.springframework.stereotype.Component;
////
////import java.util.function.Supplier;
////
////@Component
////public class StudentConsumer {
////
////
////    @Bean
////    public Supplier<Message<String>> studentProducer() {
////        return () -> {
////            // Create your message here
////            String studentMessage = "New student data";
////            return MessageBuilder
////                    .withPayload(studentMessage)
////                    .setHeader("custom-header", "some-value")
////                    .build();
////        };
////    }
////}
//
//
//package com.messaging.messaging.consumer;
//
//
//import com.messaging.messaging.entity.Student;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.stereotype.Component;
//
//import java.util.function.Consumer;
//
//@Configuration
//public class StudentConsumer {
//
//    public Consumer<Student> consume() {
//        return student -> System.out.println("student "+student);
//    }
//}
//
//
