package com.messaging.messaging.entity;

import lombok.*;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Configuration
@ToString
@Builder
public class Student {
    private String name;
    private String city;
    private Double marks;
}
