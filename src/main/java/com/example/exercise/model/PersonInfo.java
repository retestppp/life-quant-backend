package com.example.exercise.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PersonInfo {
    private int id;
    private String name;
    private String gender;
    private Double height;
    private Double weight;
    private int age;
    private int adjustCal;
}