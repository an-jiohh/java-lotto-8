package lotto.service;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.WinningLotto;
import lotto.exception.DataTypeRangeException;
import lotto.util.LottoNumberValidator;
import static lotto.constant.constants.SEPARATOR;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class WinningNumberService {

    public Lotto fetchWinningNumber(){
        while (true){
            try{
                String readLine = Console.readLine();
                LottoNumberValidator.validateReadLine(readLine);
                List<Integer> winningNumbers = validateParseNumbers(readLine);
                LottoNumberValidator.validateLottoNumber(winningNumbers);
                return new Lotto(winningNumbers);
            } catch (IllegalArgumentException ex){
                System.out.println(ex.getMessage());
            }
        }
    }

    public List<Integer> validateParseNumbers(String readLine){
        try{
            String[] splitReadLine = readLine.split(String.valueOf(SEPARATOR));
            return Arrays.stream(splitReadLine).map(Integer::parseInt).collect(Collectors.toList());
        } catch (NumberFormatException ex){
            throw new DataTypeRangeException();
        }
    }
}
