package lotto.util;

import lotto.exception.InputBlankException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class MoneyValidatorTest {


    @Test
    void 입력금액이_공백일때_테스트(){
        //given
        String input = " ";
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validate(input))
                .isInstanceOf(InputBlankException.class);
    }

    @Test
    void 입력금액이_없을때_테스트(){
        //given
        String input = "";
        //when&then
        Assertions.assertThatThrownBy(()-> MoneyValidator.validate(input))
                .isInstanceOf(InputBlankException.class);
    }
}