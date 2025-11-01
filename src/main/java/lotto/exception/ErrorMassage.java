package lotto.exception;

public enum ErrorMassage {
    INPUT_BLACK_EXCEPTION_MESSAGE("[ERROR] 빈칸이 입력되었습니다."),
    DATA_TYPE_RANGE_EXCEPTION_MESSAGE("[ERROR] 입력값이 허용된 범위를 벗어났습니다"),
    MONEY_ZERO_EXCEPTION_MESSAGE("[ERROR] 금액은 0이 될 수 없습니다."),
    INCLUDE_CHAR_EXCEPTION_MESSAGE("[ERROR] 문자가 포함되어 있습니다"),
    MONEY_UNIT_DIVIDE_EXCEPTION_MESSAGE("[ERROR] 입력은 1000원단위이여야 합니다.");


    private String message;

    ErrorMassage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
