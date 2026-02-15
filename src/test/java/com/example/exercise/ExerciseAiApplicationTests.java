package com.example.exercise;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.slf4j.Logger;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ExerciseAiApplicationTests {

    @Mock
    private Logger logger;

    @Test
    void contextLoads() {
    }

    @Test
    @DisplayName("더하기 테스트")
    void plusTest() {
        logger.info("더하기 테스트");
        assertEquals(4, plus(1,3));
        assertThat(4).isEqualTo(plus(1,3)); // 주어진 3.14라는 숫자는
    }

    @Test
    @DisplayName("곱하기 테스트")
    void multiTest() {
        logger.info("곱하기 테스트");
        assertEquals(3, multi(1,3));
        assertThat(3).isEqualTo(multi(1,3)); // 주어진 3.14라는 숫자는
    }
    @Test
    @DisplayName("뺴기 테스트")
    void minusTest() {
        logger.info("뺴기 테스트");
        assertEquals(2, minus(3,1));
        assertThat(2).isEqualTo(minus(3,1)); // 주어진 3.14라는 숫자는
    }


    public int plus(int a, int b){
        return a+b;
    }

    public int multi(int a, int b){
        return a*b;
    }

    public int minus(int a, int b){
        return a-b;
    }
}
