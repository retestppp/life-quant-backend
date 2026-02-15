package com.example.exercise.service;

import com.example.exercise.mapper.DietMapper;
import com.example.exercise.model.DietRecord;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doReturn;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class DietServiceTest {

    @InjectMocks
    private DietService dietService;

    @Mock
    private DietMapper dietMapper;

    @Test
    @DisplayName("getDietsServiceTest")
    public void getDietRecordsServiceTest () throws Exception {
        // given (사전 조건 설정)
        List<DietRecord> dietRecordList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            dietRecordList.add(DietRecord.builder().id(i).dietName("식단이름 " + i).build());
        }
        for (int i = 0; i < 10; i++) {
            log.info("dietRecordList : {}", dietRecordList.get(i).getDietName());
        }
        doReturn(dietRecordList).when(dietMapper).getDietRecords();

        // when (테스트 실행)
        List<DietRecord> resultList = dietService.getDiets();

        // then (테스트 결과 검증)
        assertThat(resultList.size()).isEqualTo(10);
    }

    @Test
    @DisplayName("insertDietRecordTest")
    public void insertDietRecordTest () throws Exception {
        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();

        doReturn(1).when(dietMapper).insertDietRecord(dietRecord);

        // when
        int result = dietService.insertDietRecord(dietRecord);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("updateDietRecordTest")
    public void updateDietRecordTest () throws Exception {
        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();

        doReturn(1).when(dietMapper).updateDietRecord(dietRecord);

        // when
        int result = dietService.updateDietRecord(dietRecord);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("deleteDietRecordTest")
    public void deleteDietRecordTest () throws Exception {
        // given
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();

        doReturn(1).when(dietMapper).deleteDietRecord(dietRecord.getId());

        // when
        int result = dietService.deleteDietRecord(dietRecord);

        // then
        assertThat(result).isEqualTo(1);
    }
}