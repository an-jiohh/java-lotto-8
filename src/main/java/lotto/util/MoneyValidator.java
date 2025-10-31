package lotto.util;

import lotto.exception.InputBlankException;

public class MoneyValidator {
    public static void validate(String readline){
        checkBlack(readline);

    }

    private static void checkBlack(String readline){
        if(readline.isBlank()){
            throw new InputBlankException();
        }
    }
}
