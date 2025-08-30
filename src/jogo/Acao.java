package jogo;

public class Acao {
    enum TipoAcao { USAR_ITEM, ATIRAR_EM_SI, ATIRAR_NO_ALVO }

    public TipoAcao tipo;
    public Item item; // Usado se a ação for USAR_ITEM

    public Acao(TipoAcao tipo) { this.tipo = tipo; }
    public Acao(Item item) {
        this.tipo = TipoAcao.USAR_ITEM;
        this.item = item;
    }
}