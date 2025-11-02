package lotto.service;

import lotto.domain.*;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResultServiceTest {
    ResultService resultService;

    @BeforeEach
    void init(){
        resultService = new ResultService();
    }

    @Test
    void 결과_생성_기능_테스트(){
        //given
        Lottos lottos = new Lottos(List.of(
                new Lotto(List.of(1,2,3,4,5,6)), // SIX_MATCH
                new Lotto(List.of(1,2,3,4,5,7)), // FIVE_AND_BONUS_MATCH (5 + bonus)
                new Lotto(List.of(1,2,3,4,5,8)), // FIVE_MATCH
                new Lotto(List.of(1,2,3,4,9,10)), // FOUR_MATCH
                new Lotto(List.of(1,2,3,11,12,13)), // THREE_MATCH
                new Lotto(List.of(31,32,33,34,35,36)) // ZERO_MATCH
        ));
        WinningLotto winning = new WinningLotto(new Lotto(List.of(1,2,3,4,5,6)), 7);
        //when
        Result result = resultService.createResult(lottos, winning);
        //then
        Assertions.assertThat(result.getCount(Rank.SIX_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FIVE_AND_BONUS_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FIVE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.FOUR_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.THREE_MATCH)).isEqualTo(1);
        Assertions.assertThat(result.getCount(Rank.ZERO_MATCH)).isEqualTo(1);

    }
}