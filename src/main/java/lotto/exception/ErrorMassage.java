package lotto.exception;

public enum ErrorMassage {
    INPUT_BLACK_MESSAGE("[ERROR] 빈칸이 입력되었습니다.");

    private String message;

    ErrorMassage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
