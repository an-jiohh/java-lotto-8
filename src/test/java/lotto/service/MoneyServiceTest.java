package lotto.service;

import lotto.domain.Money;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoneyServiceTest {

    MoneyService moneyService;

    @BeforeEach
    void init(){
        moneyService = new MoneyService();
    }

    @Test
    void 정상_변환_테스트(){
        //given
        String input = "10000";
        int expect = 10000;
        //when
        Money result = moneyService.fetchValidatedMoney(input);
        //then
        Assertions.assertThat(result.getAmount()).isEqualTo(expect);
    }
}