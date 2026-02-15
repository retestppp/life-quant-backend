package com.example.exercise.controller;

import com.example.exercise.model.ExerciseRecord;
import com.example.exercise.service.ExerciseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;



@Slf4j
@RestController
@RequestMapping("/api/exercise")
public class ExerciseController {

    private final ExerciseService exerciseService;

    @Autowired
    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

     @GetMapping("/testTDD")
     public String getTestTDD() {
         log.info("testTDD");
         return "getTestTDD String";
     }

    @GetMapping("/getExercises")
    public List<ExerciseRecord> getExercises() {
        log.info("getExercises");
        List<ExerciseRecord> list = new ArrayList<>();
        list = exerciseService.getExercises();
        return list;
    }

    @GetMapping("/getExercisesWithDates")
    public List<ExerciseRecord> getExercisesWithDates(@RequestParam String startDate, @RequestParam String endDate) {
        log.info("getExercisesWithDates");
        List<ExerciseRecord> list = new ArrayList<ExerciseRecord>();
        list = exerciseService.getExercisesWithDates(startDate, endDate);
        return list;
    }

    @GetMapping("/getExercisesListSize")
    public int getExercisess() {
        int size = exerciseService.getExerciseListSize();
        return size;
    }

    @PostMapping("/addExerciseRecord")
    public int insertExerciseRecord(@RequestBody ExerciseRecord exerciseRecord) {
        log.info("insertExerciseRecord");
        log.info("ExerciseRecord : {}", exerciseRecord.toString());
        exerciseService.insertExerciseRecord(exerciseRecord);
        return exerciseRecord.getId();
    }


    @PutMapping("/updateExerciseRecord")
    public int updateExerciseRecord(@RequestBody ExerciseRecord exerciseRecord) {
        log.info("updateExerciseRecord");
        log.info("ExerciseRecord : {}", exerciseRecord.toString());
        exerciseService.updateExerciseRecord(exerciseRecord);
        return exerciseRecord.getId();
    }

    @PostMapping("/deleteExerciseRecord")
    public int deleteExerciseRecord(@RequestBody ExerciseRecord exerciseRecord) {
        log.info("deleteExerciseRecord");
        log.info("ExerciseRecord : {}", exerciseRecord.toString());
        return exerciseService.deleteExerciseRecord(exerciseRecord);
    }
}
