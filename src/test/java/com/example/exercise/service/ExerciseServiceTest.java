package com.example.exercise.service;

import com.example.exercise.mapper.ExerciseMapper;
import com.example.exercise.model.ExerciseRecord;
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
public class ExerciseServiceTest {

    @InjectMocks
    private ExerciseService exerciseService;

    @Mock
    private ExerciseMapper exerciseMapper;

    @Test
    public void getExercises() throws Exception {
        // given (사전 조건 설정)
        List<ExerciseRecord> exerciseRecordList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            exerciseRecordList.add(ExerciseRecord.builder().id(i).exerciseName("운동이름 " + i).build());
        }
        for (int i = 0; i < 10; i++) {
            log.info("exerciseRecordList : {}", exerciseRecordList.get(i).getExerciseName());
        }
        doReturn(exerciseRecordList).when(exerciseMapper).getExerciseRecords();

        // when (테스트 실행)
//        int result = exerciseService.getExerciseListSize();
        List<ExerciseRecord> resultList = exerciseService.getExercises();
        int result = resultList.size();

        // then (테스트 결과 검증)
        assertThat(result).isEqualTo(10);
    }

    @Test
    @DisplayName("insertExerciseRecordTest")
    public void insertExerciseRecordTest() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder().id(1).exerciseName("운동이름").build();
        doReturn(1).when(exerciseMapper).insertExerciseRecord(exerciseRecord);

        // when
        int result = exerciseService.insertExerciseRecord(exerciseRecord);

        // then
        assertThat(result).isEqualTo(1);
    }


    @Test
    @DisplayName("updateExerciseRecordTest")
    public void updateExerciseRecordTest() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder().id(1).exerciseName("운동이름").build();
        doReturn(1).when(exerciseMapper).updateExerciseRecord(exerciseRecord);

        // when
        int result = exerciseService.updateExerciseRecord(exerciseRecord);

        // then
        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("deleteExerciseRecordTest")
    public void deleteExerciseRecordTest() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder().id(1).exerciseName("운동이름").build();
        doReturn(1).when(exerciseMapper).deleteExerciseRecord(exerciseRecord.getId());

        // when
        int result = exerciseService.deleteExerciseRecord(exerciseRecord);

        // then
        assertThat(result).isEqualTo(1);
    }
}