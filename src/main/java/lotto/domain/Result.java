package lotto.domain;

import java.security.PublicKey;
import java.util.EnumMap;
import java.util.Map;

import static lotto.exception.ErrorMassage.NULL_POINTER_EXCEPTION_MASSAGE;

public class Result {
    private final Map<Rank, Integer> rankResult;

    public Result(Map<Rank, Integer> rankResult) {
        validate(rankResult);
        this.rankResult = new EnumMap<>(rankResult);
        setInitRank();
    }

    private void setInitRank(){
        for(Rank rank:Rank.values()){
            rankResult.put(rank, rankResult.getOrDefault(rank, 0));
        }
    }

    private void validate(Map<Rank, Integer> rankResult){
        if(rankResult == null){
            throw new NullPointerException(NULL_POINTER_EXCEPTION_MASSAGE.getMessage());
        }
    }

    public int getCount(Rank rank){
        return rankResult.get(rank);
    }
}

