package com.example.exercise.service;

import com.example.exercise.mapper.ExerciseMapper;
import com.example.exercise.model.ExerciseRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Service
@Slf4j
public class ExerciseService {

    @Autowired
    private ExerciseMapper exerciseMapper;



    public List<ExerciseRecord> getExercises() {
        List<ExerciseRecord> list = exerciseMapper.getExerciseRecords();
        log.info("getExercises 서비스에서의 로그 log 개수 {}", exerciseMapper.getExerciseRecords().size());
        return exerciseMapper.getExerciseRecords();
    }

    public List<ExerciseRecord> getExercisesWithDates(String startDate, String endDate) {
        List<ExerciseRecord> list = exerciseMapper.getExercisesWithDates(startDate, endDate);
        log.info("getExercises 서비스에서의 로그 log 개수 {}", exerciseMapper.getExercisesWithDates(startDate, endDate).size());
        return exerciseMapper.getExercisesWithDates(startDate, endDate);
    }

    public int getExerciseListSize() {
        List<ExerciseRecord> list = exerciseMapper.getExerciseRecords();
        return list.size();
    }

    public int insertExerciseRecord(ExerciseRecord exerciseRecord) {
        return exerciseMapper.insertExerciseRecord(exerciseRecord);
    }

    public int updateExerciseRecord(ExerciseRecord exerciseRecord) {
        return exerciseMapper.updateExerciseRecord(exerciseRecord);
    }

    public int deleteExerciseRecord(ExerciseRecord exerciseRecord) {
        return exerciseMapper.deleteExerciseRecord(exerciseRecord.getId());
    }
}
