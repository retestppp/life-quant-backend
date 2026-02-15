package com.example.exercise.controller;

import com.example.exercise.model.ExerciseRecord;
import com.example.exercise.service.ExerciseService;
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
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@Slf4j
@WebMvcTest(ExerciseController.class)
@ExtendWith(SpringExtension.class)
@AutoConfigureMybatis   // Mybatis를 포함하고 있는 프로젝트라면 꼭 사용해주세요. 테스트 코드에서 맵퍼 빈등록을 자동으로 해주는 어노테이션
public class ExerciseControllerTest {

    @Autowired
    private ExerciseController exerciseController;

    @MockBean
    private ExerciseService exerciseService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private Gson gson;


    /**
     * 각각의 테스트가 실행되기 전에 초기화
     * 컨트롤러 테스트를 위해 @WebMvcTest 이용 가능
     * 하지만 테스트 속도가 느리므로 직접 MockMvc 생성
     */
    @BeforeEach
    public void init() {
        gson = new Gson();
        mockMvc = MockMvcBuilders.standaloneSetup(exerciseController)
                .build();
    }

    /*
    mockMvc 있는지 확인
     */
    @Test
    @DisplayName("mockMvcNotNull 확인")
    public void mockMvcNotNull() throws Exception {
        assertThat(exerciseController).isNotNull();
        assertThat(mockMvc).isNotNull();
    }

    @Test
    @DisplayName("getTestTDD test")
    public void getTestTDD() throws Exception {
        //given
        final String url = "/api/exercise/testTDD";

        //when
        final ResultActions resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get(url));

        //then
        resultActions.andExpect(status().isOk());
        resultActions.andExpect(content().string("getTestTDD String"))
                .andDo(print());
    }

    // USE 전통적인 MOCKITO - Mock Object를 이용한 테스트
    @Test
    @DisplayName("getExerciseListTestDoReturn")
    void getExerciseListTestDoReturn() throws Exception {
//        Given: 테스트의 사전 조건을 설정합니다.
//        여기서는 TestService의 getExerciseListSize 메서드가 10을 반환하도록 설정하고 있습니다.
//        이는 Mockito의 doReturn 메서드를 사용하여 수행됩니다.
        // given
        final String url = "/api/exercise/getExercisesListSize";
        doReturn(10).when(exerciseService).getExerciseListSize();

//        When: 테스트의 대상이 되는 동작을 수행합니다.
//        여기서는 getExerciseListSize URL에 GET 요청을 보내는 것입니다.
//        이 요청은 MockMvc 객체의 perform 메서드를 사용하여 수행됩니다.
        // when
        final ResultActions resultActions;
        resultActions = mockMvc.perform(
                MockMvcRequestBuilders.get(url)
        );

//        Then: 테스트의 기대 결과를 검증합니다.
//        여기서는 응답 본문이 "10"인지 확인하고 있습니다.
//        이는 ResultActions 객체의 andExpect 메서드를 사용하여 수행됩니다.
        // then
        resultActions.andExpect(content().string(String.valueOf(10)))
                .andDo(print());
//        resultActions.andExpect(content().string(String.valueOf(10))) 부분은 HTTP 응답 본문이 "10"인지 확인합니다.
//        content().string(String.valueOf(10))는 응답 본문이 "10"이라는 문자열과 일치하는지 검사하는 ResultMatcher를 생성합니다.
//        andDo(print())는 테스트 결과를 출력합니다.
    }

    // USE BBD - Behavor Based Development 를 이용한 테스트
    @Test
    @DisplayName("getExerciseListTestGiven")
    void getExerciseListTestGiven() throws Exception {
        // given
        final String url = "/api/exercise/getExercisesListSize";
        given(exerciseService.getExerciseListSize()).willReturn(10);

        // when
        mockMvc.perform(get(url))
                .andExpect(status().isOk())
                .andExpect(content().string("10"));

        // then
        then(exerciseService).should().getExerciseListSize();
    }

    @Test
    @DisplayName("insertExerciseRecordTest")
    void insertExerciseRecordTest() throws Exception {
        // given
        final String url = "/api/exercise/addExerciseRecord";
        final ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(1)
                .exerciseDate("2021-09-01")
                .exerciseName("test")
                .exerciseWeight(10)
                .exerciseRepeatNumber(10)
                .exerciseSetNumber(10)
                .exerciseRemark("test")
                .build();
        given(exerciseService.insertExerciseRecord(exerciseRecord)).willReturn(1);

        // when
        mockMvc.perform(MockMvcRequestBuilders.post(url)
                .contentType("application/json")
                .content(gson.toJson(exerciseRecord)))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));

        int result = exerciseService.insertExerciseRecord(exerciseRecord);
        // then
        assertThat(result).isEqualTo(1);
        log.info("insertExerciseRecordTest is success");

//        then(exerciseService).should().insertExerciseRecord(exerciseRecord);

//        // 이건 서비스 단에서 테스트 해야할 내용이다.하지만 되는것은 확인
//        then(exerciseService).should().insertExerciseRecord(ExerciseRecord.builder()
//                .id(1)
//                .exerciseDate("2021-09-01")
//                .exerciseName("test")
//                .exerciseWeight(10)
//                .exerciseRepeatNumber(10)
//                .exerciseSetNumber(10)
//                .exerciseRemark("test")
//                .build());
    }

    @Test
    @DisplayName("updateExerciseRecordTest")
    void updateExerciseRecordTest() throws Exception {
        // given
        final String url = "/api/exercise/updateExerciseRecord";
        final ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(1)
                .exerciseDate("2021-09-01")
                .exerciseName("test")
                .exerciseWeight(10)
                .exerciseRepeatNumber(10)
                .exerciseSetNumber(10)
                .exerciseRemark("test")
                .build();
        given(exerciseService.updateExerciseRecord(exerciseRecord)).willReturn(1);

        // when
        mockMvc.perform(MockMvcRequestBuilders.put(url)
                .contentType("application/json")
                .content(gson.toJson(exerciseRecord)))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));

        int result = exerciseService.updateExerciseRecord(exerciseRecord);
        // then
        assertThat(result).isEqualTo(1);
        log.info("updateExerciseRecordTest is success");
    }

    @Test
    @DisplayName("deleteExerciseRecordTest")
    void deleteExerciseRecordTest() throws Exception {
        // given
        final String url = "/api/exercise/deleteExerciseRecord";
        final ExerciseRecord exerciseRecord = ExerciseRecord.builder()
                .id(1)
                .exerciseDate("2021-09-01")
                .exerciseName("test")
                .exerciseWeight(10)
                .exerciseRepeatNumber(10)
                .exerciseSetNumber(10)
                .exerciseRemark("test")
                .build();
        given(exerciseService.deleteExerciseRecord(exerciseRecord)).willReturn(1);

        // when
        mockMvc.perform(MockMvcRequestBuilders.post(url)
                .contentType("application/json")
                .content(gson.toJson(exerciseRecord)))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));

        int result = exerciseService.deleteExerciseRecord(exerciseRecord);
        // then
        assertThat(result).isEqualTo(1);
        log.info("deleteExerciseRecordTest is success");
    }
}