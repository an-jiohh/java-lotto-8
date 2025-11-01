package lotto;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_숫자가_포함되어_있는지_확인한다(){
        //given
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));
        int target = 3;
        boolean expect = true;
        //when
        boolean result = lotto.isContainNumber(target);
        //then
        Assertions.assertThat(result).isEqualTo(expect);
    }

    @Test
    void 로또_두개_같은_숫자_카운트(){
        //given
        Lotto lotto1 = new Lotto(List.of(1,2,3,4,5,6));
        Lotto lotto2 = new Lotto(List.of(3,4,5,6,7,8));
        int expect = 4;
        //when
        int result = lotto1.countMatchNumbers(lotto2);
        //then
        Assertions.assertThat(result).isEqualTo(expect);
    }

    @Test
    @DisplayName("당첨 등수 계산")
    void calculate_rank() {
        //given
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,7));
        WinningLotto winning = new WinningLotto(new Lotto(List.of(1,2,3,4,5,6)), 7);
        //when
        Rank rank = lotto.calculateRank(winning);
        //then
        Assertions.assertThat(rank).isEqualTo(Rank.FIVE_AND_BONUS_MATCH);
    }
}
