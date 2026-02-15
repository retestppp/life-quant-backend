package com.example.exercise.mapper;

import com.example.exercise.model.DietRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class DietMapperTest {

    @Autowired
    private DietMapper dietMapper;

    @Test
    @DisplayName("모든 식단 기록을 조회한다.")
    public void getDietRecordsTest () throws Exception {
        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(10)
                .dietName("Test Diet")
                .build();
        // when
        List<DietRecord> dietRecords = dietMapper.getDietRecords();

        // then
        assertNotNull(dietRecords);
        assertFalse(dietRecords.isEmpty());
        assertEquals(8, dietRecords.size());
        assertEquals("Apple", dietRecords.get(0).getDietName());
    }

    @Test
    @DisplayName("식단 기록을 추가한다.")
    public void insertDietRecordTest  () throws Exception {

        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("Test Diet")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(10.0)
                .dietMealType("M")
                .dietRemark("Test Remark")
                .build();

        // when
        int result = dietMapper.insertDietRecord(dietRecord);

        // then
        assertEquals(1, result);
    }

    @Test
    @DisplayName("식단 기록을 수정한다.")
    public void updateDietRecordTest  () throws Exception {

        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("Test Diet")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(10.0)
                .dietMealType("M")
                .dietRemark("Test Remark")
                .build();

        // when
        int result = dietMapper.updateDietRecord(dietRecord);

        // then
        assertEquals(1, result);
    }

    @Test
    @DisplayName("식단 기록을 삭제한다.")
    public void deleteDietRecordTest  () throws Exception {

        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("Test Diet")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(10.0)
                .dietMealType("M")
                .dietRemark("Test Remark")
                .build();

        // when
        int result = dietMapper.deleteDietRecord(dietRecord.getId());

        // then
        assertEquals(1, result);
    }
}