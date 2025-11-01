package lotto.domain;

import java.util.List;

public class WinningLotto {
    private final List<Integer> numbers;
    private Integer bonusNumber;

    public WinningLotto(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public boolean isContainNumber(Integer number){
        return numbers.contains(number);
    }

    public String getNumbersPrintFormat() {
        List<String> parsedNumbers = numbers.stream().map((number) -> Integer.toString(number)).toList();
        return "[" + String.join(", ", parsedNumbers) + "]";
    }
}
