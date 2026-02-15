package com.example.exercise.mapper;

import com.example.exercise.model.DietRecord;
import com.example.exercise.model.ExerciseRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Mapper
public interface ExerciseMapper {
    public int insertExerciseRecord(ExerciseRecord exerciseRecord);

    public List<ExerciseRecord> getExerciseRecords();

    public List<DietRecord> getDietsWithDates(
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );

    public List<ExerciseRecord> getExercisesWithDates(String startDate, String endDate);

    public int updateExerciseRecord(ExerciseRecord exerciseRecord);

    public int deleteExerciseRecord(int id);
}
