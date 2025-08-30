package jogo;

public enum Item {

    LUPA("Lupa", "Revela a natureza da próxima bala na câmara."){
        @Override
        public void aplicarEfeito(Jogador atirador, Jogador alvo, Espingarda espingarda) {
            if (espingarda.estaVazia()){
                System.out.println("A espingarda está descarregada.");
                return;
            }
            System.out.println("-> Você olha a câmara... A próxima bala é de " + espingarda.verProximaBala() + "!");
        }
    },
    MACA("Maçã", "Uma fruta suculenta que recupera 1 de vida."){
        @Override
        public void aplicarEfeito(Jogador atirador, Jogador alvo, Espingarda espingarda){
            if (atirador.recuperarVida()){
                System.out.println("-> Você come a maçã e recupera 1 de vida.");
            } else {
                System.out.println("-> Sua vida já está cheia. Você guarda a maçã.");
                atirador.receberItem(this);
            }
        }
    },
    SERRA("Serra de Cano", "Serra a ponta da espingarda, o próximo tiro com bala real dará o dobro de dano.") {
        @Override
        public void aplicarEfeito(Jogador atirador, Jogador alvo, Espingarda espingarda){
            System.out.println("-> A espingarda foi serrada. O próximo tiro dará o dobro de dano.");
            espingarda.ativarDanoDobrado();
        }
    },
    ALGEMA("Algemas", "Você algema o oponente. Ele será forçado a pular o próximo turno dele."){
        @Override
        public void aplicarEfeito(Jogador atirador, Jogador alvo, Espingarda espingarda){
            System.out.println("-> Você algema o oponente. Ele perderá a próxima vez.");
            alvo.serAlgemado();
        }
    };

    private final String nome;
    private final String descricao;

    Item(String nome, String descricao){
        this.nome = nome;
        this.descricao = descricao;
    }

    public abstract void aplicarEfeito(Jogador atirador, Jogador alvo, Espingarda espingarda);

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString(){
        return this.nome;
    }
}
