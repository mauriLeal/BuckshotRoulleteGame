package jogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.List;


public class Espingarda {
    private List<TipoBala> pente;
    private boolean danoDobradoAtivado;
    private Random random = new Random();

    public Espingarda() {
        this.pente = new ArrayList<>();
        this.danoDobradoAtivado = false;
    }

    public void carregar() {
        this.pente.clear();
        this.danoDobradoAtivado = false;

        int maxTotal = 6;
        int minTotal = 2;
        int totalBalas = random.nextInt(maxTotal - minTotal + 1) + minTotal;

        int minReais = 1;
        int maxReais = totalBalas - 1;
        if (maxReais < 1) maxReais = 1;

        int balasReais = random.nextInt(maxReais - minReais + 1) + minReais;
        int balasFestim = totalBalas - balasReais;

        for (int i = 0; i < balasReais; i++) pente.add(TipoBala.REAL);
        for (int i = 0; i < balasFestim; i++) pente.add(TipoBala.FESTIM);

        Collections.shuffle(pente);

        System.out.printf("\n [SISTEMA]: A espingarda foi carregada com %d balas REAIS e %d de FESTIM. (Total: %d)\n", balasReais, balasFestim, totalBalas);
    }

    public TipoBala disparar() {
        if (estaVazia()) {
            return null;
        }
        return pente.remove(0);
    }

    public int getDano() {
        if (danoDobradoAtivado) {
            this.danoDobradoAtivado = false;
            return 2;
        }
        return 1;
    }

    public void ativarDanoDobrado(){
        this.danoDobradoAtivado = true;
    }

    public boolean estaVazia(){
        return pente.isEmpty();
    }

    public TipoBala verProximaBala(){
        if (estaVazia()) return null;
        return pente.get(0);
    }

    public long contarBalas(TipoBala tipo){
        return pente.stream().filter(b -> b == tipo).count();
    }
}
