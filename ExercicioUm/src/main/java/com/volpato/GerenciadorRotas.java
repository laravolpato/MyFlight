package com.volpato;

import java.util.ArrayList;

 public class GerenciadorRotas {

    private ArrayList<Rota> rotas;

    public GerenciadorRotas() {
    rotas = new ArrayList<>();
}

public void adicionar(Rota rota) {
  this.rotas.add(rota);
 }
 
public ArrayList<Rota> listarTodas() {
        return this.rotas;
    }

    public ArrayList<Rota> buscarPorOrigem(Aeroporto origem) {
        ArrayList<Rota> listaOrigem = new ArrayList<>();

        for (Rota r : rotas) {
            if (r.getOrigem().getCodigo().equalsIgnoreCase(origem.getCodigo())) {
                listaOrigem.add(r);
            }
        }
        return listaOrigem;
}

}