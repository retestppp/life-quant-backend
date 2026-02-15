package com.example.exercise.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExerciseRecord {
    private int id;
    private String exerciseDate;
    private String exerciseName;
    private Integer exerciseWeight;
    private Integer exerciseRepeatNumber;
    private Integer exerciseSetNumber;
    private String exerciseRemark;
    // 생성자, 게터, 세터 및 필요한 메서드 구현
}

