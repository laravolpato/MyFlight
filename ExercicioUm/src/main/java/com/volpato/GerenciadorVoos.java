package com.volpato;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class GerenciadorVoos {
    private ArrayList<Voo> voos;

    public GerenciadorVoos() {
        this.voos = new ArrayList<>();

    }

    public void adicionar(Voo voo) {
        this.voos.add(voo);
    }

    public ArrayList<Voo> listarTodos() {
        return voos;
    }

    public ArrayList<Voo> buscarPorData(LocalDateTime data) {

        ArrayList<Voo> listaVoos = new ArrayList<>();

        for (Voo v : voos)
            if (v.getDatahora().toLocalDate().equals(data.toLocalDate()))
                listaVoos.add(v);

        return listaVoos;
    }
}