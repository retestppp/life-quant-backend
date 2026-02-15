package com.example.exercise;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.exercise.mapper")   //문제의 그녀석
public class ExerciseAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExerciseAiApplication.class, args);
    }

}
