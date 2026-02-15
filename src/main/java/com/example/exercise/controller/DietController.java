package com.example.exercise.controller;

import com.example.exercise.model.DietRecord;
import com.example.exercise.service.DietService;
import com.example.exercise.service.PersonInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/diet")
public class DietController {

    @Autowired
    DietService dietService;

    @Autowired
    PersonInfoService personInfoService;

    @RequestMapping("/testTDD")
    public String getDietTDD() {
        log.info("getDietTDD");
        return "getDietTDD String";
    }

    @RequestMapping("/getDiets")
    public List<DietRecord> getDiets() {
        log.info("getDiets");
        return dietService.getDiets();
    }

    @RequestMapping("/getDietsWithDates")
    public List<DietRecord> getDietsWithDates(@RequestParam String startDate, @RequestParam String endDate) {
        log.info("getDietsWithDates : " + startDate + " " + endDate);
        return dietService.getDietsWithDates(startDate, endDate);
    }


    @PostMapping("/addDietRecord")
    public int insertExerciseRecord(@RequestBody DietRecord dietRecord) {
        log.info("insertDietRecord");
        log.info("DietRecord : {}", dietRecord.toString());
        dietService.insertDietRecord(dietRecord);
        return dietRecord.getId();
    }

    @PutMapping("/modifyDietRecord")
    public int updateDietRecord(@RequestBody DietRecord dietRecord) {
        log.info("modifyDietRecord");
        log.info("DietRecord : {}", dietRecord.toString());
        dietService.updateDietRecord(dietRecord);
        return dietRecord.getId();
    }

    @PostMapping("/deleteDietRecord")
    public int deleteDietRecord(@RequestBody DietRecord dietRecord) {
        log.info("deleteDietRecord");
        log.info("DietRecord : {}", dietRecord.toString());
        return dietService.deleteDietRecord(dietRecord);
    }


    @RequestMapping("/getDietRecordTrafficLight")
    public String getDietRecordTrafficLight(@RequestParam String startDate, @RequestParam String endDate, @RequestParam int id) {
        log.info("getDietRecordTrafficLight : " + startDate + " " + endDate);
        int adjustCalory = personInfoService.getAdjsutCalory(id);
        int totalCalory = dietService.getDietToTalCaloryWithDates(startDate, endDate);
        if (totalCalory < adjustCalory-500) {
            return "yellow";
        } else if (totalCalory < adjustCalory) {
            return "green";
        } else if (totalCalory > adjustCalory) {
            return "red";
        }
        return "green";
    }

    @RequestMapping("/getDietDateCal")
    public List<DietRecord> getDietDateCal() {
        log.info("getDietDateCal : ");
        return dietService.getDietDateCal();
    }
}
