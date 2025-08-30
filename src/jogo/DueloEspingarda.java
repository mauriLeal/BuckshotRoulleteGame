package jogo;

import java.util.Random;
import java.util.Scanner;

public class DueloEspingarda {
    private JogadorHumano jogador;
    private JogadorIA ia;
    private Espingarda espingarda;
    private Scanner scanner;

    public DueloEspingarda() {
        this.scanner = new Scanner(System.in);
        this.jogador = new JogadorHumano("Você", scanner);
        this.ia = new JogadorIA("Negociante");
        this.espingarda = new Espingarda();
    }

    public void jogar(){
        System.out.println("=====================================");
        System.out.println("===BEM VINDO AO BUCKSHOT ROULLETE!===");
        System.out.println("=====================================");

        Jogador jogadorAtual = jogador;

        while (jogador.estaVivo() && ia.estaVivo()) {
            espingarda.carregar();
            distribuirItens();

            while(!espingarda.estaVazia() && jogador.estaVivo() && ia.estaVivo()){
                exibirStatus();

                if (jogadorAtual.estaAlgemado){
                    System.out.println("\n" + jogadorAtual.getNome() + " está algemado e perde a vez!");
                    jogadorAtual.estaAlgemado = false;
                    jogadorAtual = (jogadorAtual == jogador) ? ia : jogador;
                    continue;
                }

                Jogador oponente = (jogadorAtual == jogador) ? ia : jogador;
                Acao Acao = jogadorAtual.tomarDecisao(oponente, espingarda);

                boolean turnoContinua = processarAcao(Acao, jogadorAtual, oponente);

                if (!turnoContinua){
                    jogadorAtual = oponente;
                }
            }
            System.out.println("\n[SISTEMA]: A espingarda está vazia. Preparando para a próxima rodada.");
        }
        finalizarJogo();
        scanner.close();
    }

    private boolean processarAcao(Acao acao, Jogador atirador, Jogador alvo) {
        TipoBala bala = espingarda.disparar();
        System.out.println("BOOOOM!");

        if (acao.tipo == Acao.TipoAcao.ATIRAR_EM_SI) {
            if (bala == TipoBala.REAL) {
                int dano = espingarda.getDano();
                System.out.printf("A bala era REAL! %s perdeu %d de vida.\n", atirador.getNome(), dano);
                atirador.perderVida(dano);
                return false;
            } else {
                System.out.println("A bala era de FESTIM." + atirador.getNome() + "joga de novo!");
                return true;
            }
        } else {
            if (bala == TipoBala.REAL) {
                int dano = espingarda.getDano();
                System.out.printf("A bala era REAL! %s perdeu %d de vida.\n", alvo.getNome(), dano);
                alvo.perderVida(dano);
            } else {
                System.out.println("A bala era de FESTIM. Nada aconteceu.");
            }
            return false;
        }
    }

    private void distribuirItens() {
        for(int i = 0; i < 2; i++){
            jogador.receberItem(Item.values()[new Random().nextInt(Item.values().length)]);
            ia.receberItem(Item.values()[new Random().nextInt(Item.values().length)]);
        }
    }
    private void exibirStatus(){
        System.out.println("\n-------------------------------------");
        System.out.printf("VIDA: %s %d | %s %d\n", jogador.getNome(), jogador.getVida(), ia.getNome(), ia.getVida());
        System.out.println("Seus itens: " + jogador.getInventario());
        System.out.println("\n-------------------------------------");

    }

    private void finalizarJogo(){
        System.out.println("\n--- FIM DE JOGO ---");
        if (jogador.estaVivo()) {
            System.out.println("VOCÊ VENCEU, PARABÉNS!");
        } else {
            System.out.println("VOCÊ PERDEU. O NEGOCIANTE FOI MAIS ESPERTO...");
        }
    }

    public static void main(String []args){
        DueloEspingarda jogo = new DueloEspingarda();
        jogo.jogar();
    }

}