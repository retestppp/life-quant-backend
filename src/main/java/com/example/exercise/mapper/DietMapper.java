package com.example.exercise.mapper;

import com.example.exercise.model.DietRecord;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Mapper
public interface DietMapper {
    public List<DietRecord> getDietRecords();

    public List<DietRecord> getDietsWithDates(String startDate, String endDate);

    public int getDietToTalCaloryWithDates(String startDate, String endDate);

    public int insertDietRecord(DietRecord dietRecord);

    public int updateDietRecord(DietRecord dietRecord);

    public int deleteDietRecord(int id);

    public List<DietRecord> getDietDateCal();
}
