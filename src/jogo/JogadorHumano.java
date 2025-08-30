package jogo;

import java.util.Scanner;

public class JogadorHumano extends Jogador {
    private Scanner scanner;

    public JogadorHumano(String nome, Scanner scanner) {
        super(nome);
        this.scanner = scanner;
    }

    @Override
    public Acao tomarDecisao(Jogador oponente, Espingarda espingarda) {
        while (true) {
            System.out.println("\n Sua vez. Escolha uma ação:");
            System.out.println("1. Usar um Item");
            System.out.println("2. Atirar em si mesmo (chance de jogar novamente)");
            System.out.println("3. Atirar no oponente (" + oponente.getNome() + ")");

            int escolha = lerEscolha(1, 3);

            if (escolha == 1) {
                usarItem(oponente, espingarda);
            } else if (escolha == 2) {
                return new Acao(Acao.TipoAcao.ATIRAR_EM_SI);
            } else {
                return new Acao(Acao.TipoAcao.ATIRAR_NO_ALVO);
            }
        }
    }

    private void usarItem(Jogador oponente, Espingarda espingarda) {
        if (this.inventario.isEmpty()) {
            System.out.println("Você não tem itens!");
            return;
        }

        System.out.println("Escolha um item para usar:");
        for (int i = 0; i < this.inventario.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, this.inventario.get(i).getNome());
        }
        System.out.printf("%d. Voltar\n", this.inventario.size() + 1);

        int escolhaItem = lerEscolha(1, this.inventario.size() + 1) -1;

        if (escolhaItem == this.inventario.size()) return;

        Item itemEscolhido = this.inventario.remove(escolhaItem);
        itemEscolhido.aplicarEfeito(this, oponente, espingarda);
    }

    private int lerEscolha(int min, int max) {
        int escolha;
        while (true) {
            System.out.println(">> ");
            try {
                String linha = scanner.nextLine();
                escolha = Integer.parseInt(linha);
                if (escolha >= min && escolha <= max){
                    return escolha;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor digite um número.");
            }
        }
    }
}