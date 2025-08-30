package jogo;

import java.util.ArrayList;
import java.util.List;

public abstract class Jogador {
    protected String nome;
    protected int vida;
    protected List<Item> inventario;
    protected boolean estaAlgemado;
    protected static final int VIDA_MAXIMA = 4;
    protected static final int MAX_ITENS = 4;

    public Jogador(String nome){
        this.nome = nome;
        this.vida = VIDA_MAXIMA;
        this.inventario = new ArrayList<>();
        this.estaAlgemado = false;
    }

    public abstract Acao tomarDecisao(Jogador oponente, Espingarda espingarda);

    public void receberItem(Item item){
        if (this.inventario.size() < MAX_ITENS){
            this.inventario.add(item);
        }
    }

    public void perderVida(int dano){
            this.vida -= dano;
    }

    public boolean recuperarVida(){
        if (this.vida < VIDA_MAXIMA){
            this.vida++;
            return true;
        }
        return false;
    }

    public void serAlgemado(){
        this.estaAlgemado = true;
    }
    public boolean estaVivo(){
        return this.vida > 0;
    }

    public String getNome() { return nome; }
    public int getVida() { return vida; }
    public List<Item> getInventario() { return inventario; }
}

