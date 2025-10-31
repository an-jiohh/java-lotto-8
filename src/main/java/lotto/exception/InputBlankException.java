package lotto.exception;

public class InputBlankException extends IllegalArgumentException {
    public InputBlankException() {
        super(ErrorMassage.INPUT_BLACK_MESSAGE.getMessage());
        System.out.println(ErrorMassage.INPUT_BLACK_MESSAGE.getMessage());
    }
}
