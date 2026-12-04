package br.com.escola.jogos;

import java.util.Random;

public class Dado {
    private int lados;
    private int valorAtual;
    private Random random = new Random();

    public Dado() {
        this.lados = 6;
    }

    public int lancar() {
        valorAtual = random.nextInt(lados) + 1;
        return valorAtual;
    }

    public int getValorAtual() {
        return valorAtual;
    }

    public int getLados() {
        return lados;
    }
}
