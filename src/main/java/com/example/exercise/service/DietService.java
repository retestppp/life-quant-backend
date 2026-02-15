package com.example.exercise.service;

import com.example.exercise.mapper.DietMapper;
import com.example.exercise.model.DietRecord;
import groovy.util.logging.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DietService {

    @Autowired
    private DietMapper dietMapper;

    public List<DietRecord> getDiets() {
        return dietMapper.getDietRecords();
    }


    public List<DietRecord> getDietsWithDates(String startDate, String endDate) {
        return dietMapper.getDietsWithDates(startDate, endDate);
    }

    public int getDietToTalCaloryWithDates(String startDate, String endDate) {
        return dietMapper.getDietToTalCaloryWithDates(startDate, endDate);
    }

    public int insertDietRecord(DietRecord dietRecord) {
        dietMapper.insertDietRecord(dietRecord);
        return dietRecord.getId();
    }

    public int updateDietRecord(DietRecord dietRecord) {
        dietMapper.updateDietRecord(dietRecord);
        return dietRecord.getId();
    }

    public int deleteDietRecord(DietRecord dietRecord) {
        dietMapper.deleteDietRecord(dietRecord.getId());
        return dietRecord.getId();
    }

    public List<DietRecord> getDietDateCal() {
        return dietMapper.getDietDateCal();
    }
}
