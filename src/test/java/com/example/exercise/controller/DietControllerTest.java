package com.example.exercise.controller;

import com.example.exercise.model.DietRecord;
import com.example.exercise.service.DietService;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mybatis.spring.boot.test.autoconfigure.AutoConfigureMybatis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@WebMvcTest(DietController.class)
@ExtendWith(SpringExtension.class)
@AutoConfigureMybatis   // Mybatis를 포함하고 있는 프로젝트라면 꼭 사용해주세요. 테스트 코드에서 맵퍼 빈등록을 자동으로 해주는 어노테이션
public class DietControllerTest {
    @MockBean
    private DietRecord dietRecord;

    @Autowired
    private DietController dietController;

    @MockBean
    private DietService dietService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private Gson gson;

    /*
    mockMvc 있는지 확인
     */
    @Test
    @DisplayName("mockMvcNotNull 확인")
    public void mockMvcNotNull() throws Exception {
        assertThat(dietController).isNotNull();
        assertThat(mockMvc).isNotNull();
    }

    /**
     * 각각의 테스트가 실행되기 전에 초기화
     * 컨트롤러 테스트를 위해 @WebMvcTest 이용 가능
     * 하지만 테스트 속도가 느리므로 직접 MockMvc 생성
     */
    @BeforeEach
    public void init() {
        gson = new Gson();
    }



    @Test
    @DisplayName("DietController getDietTDD 테스트")
    public void getDietTDD () throws Exception {
        // given
        String expected = "getDietTDD String";
        String url = "/api/diet/testTDD";

        // when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get(url));

        // then
        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().string(expected))
                .andDo(print());
    }


    @Test
    @DisplayName("DietController getDietRecords 테스트")
    public void getDietRecordsTest () throws Exception {
        // given
        int listSize = 10;
        String url = "/api/diet/getDiets";
        List<DietRecord> dietRecords = Collections.nCopies(10, dietRecord);
        doReturn(dietRecords).when(dietService).getDiets();

        // when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get(url));
        resultActions.andExpect(status().isOk());

        // then
        int actual = gson.fromJson(resultActions.andReturn().getResponse().getContentAsString(), List.class).size();
        assertEquals(listSize, actual);
    }

    @Test
    @DisplayName("DietController insertDietRecord 테스트")
    public void insertDietRecordTest() throws Exception {
        // given
        String url = "/api/diet/addDietRecord";
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();
        doReturn(1).when(dietService).insertDietRecord(dietRecord);

        // when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.post(url)
                        .contentType("application/json")
                        .content(gson.toJson(dietRecord)));

        // then
        resultActions.andExpect(status().isOk());
    }

    @Test
    @DisplayName("DietController updateDietRecord 테스트")
    public void updateDietRecordTest() throws Exception {
        // given
        String url = "/api/diet/modifyDietRecord";
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();
        doReturn(1).when(dietService).updateDietRecord(dietRecord);

        // when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.put(url)
                        .contentType("application/json")
                        .content(gson.toJson(dietRecord)));

        // then
        resultActions.andExpect(status().isOk());
    }

    @Test
    @DisplayName("DietController deleteDietRecord 테스트")
    public void deleteDietRecordTest() throws Exception {
        // given
        String url = "/api/diet/deleteDietRecord";
        DietRecord dietRecord = DietRecord.builder()
                .id(1)
                .dietName("dietName")
                .dietDate("2024-05-20")
                .dietCal(10.0)
                .dietAmount(100.0)
                .dietMealType("M")
                .dietRemark("dietName 비고").build();
        doReturn(1).when(dietService).deleteDietRecord(dietRecord);

        // when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.post(url)
                        .contentType("application/json")
                        .content(gson.toJson(dietRecord)));

        // then
        resultActions.andExpect(status().isOk());
    }


}