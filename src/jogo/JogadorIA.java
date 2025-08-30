package jogo;

import java.util.Random;


public class JogadorIA extends Jogador {

    private Random random = new Random();

    public JogadorIA(String nome) {
        super(nome);
    }

    @Override
    public Acao tomarDecisao(Jogador oponente, Espingarda espingarda) {
        System.out.println("\nÉ a vez de " + this.nome + "...");

        long festimRestantes = espingarda.contarBalas(TipoBala.FESTIM);
        long reaisRestantes = espingarda.contarBalas(TipoBala.REAL);
        if (festimRestantes > reaisRestantes && random.nextBoolean()) {
            System.out.println(this.nome + "decide atirar em si mesmo...");
            return new Acao(Acao.TipoAcao.ATIRAR_EM_SI);
        } else {
            System.out.println(this.nome + " aponta a arma para você!");
            return new Acao(Acao.TipoAcao.ATIRAR_NO_ALVO);
        }
    }
}

