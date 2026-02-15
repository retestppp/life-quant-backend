package com.example.exercise.mapper;

import com.example.exercise.model.ExerciseRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ExerciseMapperTest {

    @Autowired
    private ExerciseMapper exerciseMapper;

    @Test
    @DisplayName("모든 운동 기록을 조회한다.")
    void getExerciseRecords() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(10)
                .exerciseName("Test Exercise")
                .build();
        exerciseMapper.insertExerciseRecord(exerciseRecord);

        // when
        List<ExerciseRecord> exerciseRecords = exerciseMapper.getExerciseRecords();

        // then
        assertNotNull(exerciseRecords);
        assertFalse(exerciseRecords.isEmpty());
        assertEquals(23, exerciseRecords.size());
        assertEquals("운동1", exerciseRecords.get(0).getExerciseName());
    }


    @Test
    @DisplayName("운동 기록을 추가한다.")
    void insertExerciseRecordTest() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(1)
                .exerciseName("Test Exercise")
                .build();

        // when
        int result = exerciseMapper.insertExerciseRecord(exerciseRecord);

        // then
        assertEquals(1, result);
    }

    @Test
    @DisplayName("운동 기록을 추가한다.")
    void updateExerciseRecordTest() {
        // given
        ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(1)
                .exerciseName("Test Exercise")
                .build();

        // when
        int result = exerciseMapper.updateExerciseRecord(exerciseRecord);

        // then
        assertEquals(1, result);
    }


}