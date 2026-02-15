package com.example.exercise.model;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class DietRecord {
    private int id;
    private String dietDate;
    private String dietMealType;
    private String dietName;
    private Double dietAmount;
    private Double dietCal;
    private String dietRemark;
    private String createdAt;
    private String updatedAt;
    // 생성자, 게터, 세터 및 필요한 메서드 구현
}
