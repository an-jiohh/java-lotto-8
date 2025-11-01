package lotto.domain;

import lotto.Lotto;

import java.util.List;

public class WinningLotto {
    private final Lotto winningNumbers;
    private Integer bonusNumber;

    public WinningLotto(Lotto winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    public WinningLotto(Lotto winningNumbers, Integer bonusNumber) {
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public boolean isContainNumber(Integer number){
        return winningNumbers.isContainNumber(number);
    }
}
