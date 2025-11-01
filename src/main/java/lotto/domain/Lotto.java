package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public boolean isContainNumber(Integer number){
        return numbers.contains(number);
    }

    public int countMatchNumbers(Lotto matchTarget){
        return (int) numbers.stream().filter(matchTarget::isContainNumber).count();
    }

    public Rank calculateRank(WinningLotto winningLotto){
        int matchCount = this.countMatchNumbers(winningLotto.getWinningNumbers());
        boolean bonus = this.isContainNumber(winningLotto.getBonusNumber());
        return Rank.of(matchCount, bonus);
    }

    public String getNumbersPrintFormat() {
        List<String> parsedNumbers = numbers.stream().map((number) -> Integer.toString(number)).toList();
        return "[" + String.join(", ", parsedNumbers) + "]";
    }
}
