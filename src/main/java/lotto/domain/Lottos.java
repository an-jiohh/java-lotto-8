package lotto.domain;

import lotto.Lotto;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos){
        this.lottos = lottos;
    }

    public int getLottosCount(){
        return lottos.size();
    }

    public String getLottosPrintFormat() {
        StringBuilder sb = new StringBuilder();
        for(Lotto lotto:lottos){
            String lottoFormat = lotto.getNumbersPrintFormat();
            sb.append(lottoFormat);
            sb.append("\n");
        }
        return sb.toString();
    }
}
