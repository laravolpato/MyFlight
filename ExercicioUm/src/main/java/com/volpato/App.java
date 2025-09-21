package com.volpato;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {

        Geo poaGeo = new Geo(-30.033056, -51.230000);
        Geo gruGeo = new Geo(-23.435556, -46.473056);
        Geo gigGeo = new Geo(-22.809999, -43.250555);

        Aeroporto POA = new Aeroporto("POA", "Porto Alegre", poaGeo);
        Aeroporto GRU = new Aeroporto("GRU", "Guarulhos", gruGeo);
        Aeroporto GIG = new Aeroporto("GIG", "Galeão", gigGeo);

        CiaAerea cia = new CiaAerea("G3", "Gol");
        Aeronave a320 = new Aeronave("A320", "Airbus A320", 180);

        Rota r1 = new Rota(cia, POA, GRU, a320);
        Rota r2 = new Rota(cia, GRU, GIG, a320);

        double km = Geo.distancia(POA.getLocal(), GRU.getLocal());
        System.out.printf("Distância POA-GRU: %.2f km%n", km);

        VooDireto vd = new VooDireto(LocalDateTime.of(2025, 9, 21, 14, 0), r1);
        System.out.println("VooDireto: " + vd);
        System.out.println("Duração VooDireto: " + vd.getDuracao());

        VooEscalas ve = new VooEscalas(LocalDateTime.of(2025, 9, 22, 8, 30));
        ve.adicionaRota(r1); // POA -> GRU
        ve.adicionaRota(r2); // GRU -> GIG
        System.out.println("VooEscalas: " + ve);
        System.out.println("Duração VooEscalas: " + ve.getDuracao());

        GerenciadorVoos ger = new GerenciadorVoos();
        ger.adicionar(vd);
        ger.adicionar(ve);

        System.out.println("\n--- Todos os voos no gerenciador ---");
        for (Voo v : ger.listarTodos()) {
            System.out.println(v);
        }
    }
}
