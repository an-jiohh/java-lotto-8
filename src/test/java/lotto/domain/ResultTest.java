package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

class ResultTest {

    @Test
    void Result_초기_Rank값_세팅_확인(){
        //given
        Rank testData = Rank.FOUR_MATCH;
        int testAmount = 1;
        Map<Rank, Integer> set = new EnumMap<>(Rank.class);
        set.put(testData, testAmount);
        //when
        Result result = new Result(set);
        //then
        for(Rank r : Rank.values()){
            System.out.println(r + " " + result.getCount(r));
            if(r.equals(testData)){
                Assertions.assertThat(result.getCount(r)).isEqualTo(testAmount);
                continue;
            }
            Assertions.assertThat(result.getCount(r)).isEqualTo(0);
        }
    }
}