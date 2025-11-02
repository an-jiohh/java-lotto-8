package lotto.domain;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public enum Rank {
    ZERO_MATCH(0, 0L, "0"),
    ONE_MATCH(0, 0L, "0"),
    TWO_MATCH(0, 0L, "0"),
    THREE_MATCH(3, 5000L, "5,000"),
    FOUR_MATCH(4, 50000L, "50,000"),
    FIVE_MATCH(5, 1500000L, "1,500,000"),
    SIX_MATCH(6, 2000000000L, "2,000,000,000"),
    FIVE_AND_BONUS_MATCH(5, 30000000L, "30,000,000");


    final private int count;
    final private long prize;
    final private String separatePrize;

    Rank(int count, long prize, String separatePrize) {
        this.count = count;
        this.prize = prize;
        this.separatePrize = separatePrize;
    }

    public static Rank of(int matchCount, boolean hasBonus){
        if(matchCount == 5 && hasBonus) return FIVE_AND_BONUS_MATCH;
        if(matchCount == 6){
            return SIX_MATCH;
        } if(matchCount == 5){
            return FIVE_MATCH;
        } if(matchCount == 4){
            return FOUR_MATCH;
        } if(matchCount == 3){
            return THREE_MATCH;
        } if(matchCount == 2){
            return TWO_MATCH;
        } if(matchCount == 1){
            return ONE_MATCH;
        }
        return ZERO_MATCH;
    }

    public int getCount() {
        return count;
    }

    public long getPrize() {
        return prize;
    }

    public String getSeparatePrize() {
        return separatePrize;
    }

    public static List<Rank> sortRank() {
        Rank[] ranks = Rank.values();
        Arrays.sort(ranks, Comparator.comparingLong(Rank::getPrize));
        return Arrays.stream(ranks).filter(rank -> rank.getPrize() != 0).toList();
    }
}
