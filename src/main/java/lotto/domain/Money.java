package lotto.domain;

import static lotto.constant.constants.LOTTO_PRICE;

public class Money {

    private int amount;

    public Money(int amount) {
        this.amount = amount;
    }

    public int getAmount() {
        return amount;
    }

    public boolean canBuyLotto() {
        return amount >= LOTTO_PRICE;
    }

    public int buyLotto(){
        if(!canBuyLotto()){
            throw new IllegalStateException("잔액이 부족합니다.");
        }
        this.amount -= LOTTO_PRICE;
        return this.amount;
    }
}
