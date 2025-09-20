package com.volpato;

import java.time.LocalDateTime;
import java.time.Duration;

public class App {

	public static void main(String[] args) {

        // Gerenciadores
        GerenciadorCias gerCias = new GerenciadorCias();
        GerenciadorAeronaves gerAeronaves = new GerenciadorAeronaves();
        GerenciadorAeroportos gerAeroportos = new GerenciadorAeroportos();
        GerenciadorRotas gerRotas = new GerenciadorRotas();
        GerenciadorVoos gerVoos = new GerenciadorVoos();

        // Cadastrar companhias
        CiaAerea latam = new CiaAerea("JJ", "LATAM");
        CiaAerea gol = new CiaAerea("G3", "GOL");
        gerCias.adicionar(latam);
        gerCias.adicionar(gol);

        // Cadastrar aeronaves
        Aeronave b737 = new Aeronave("733", "Boeing 737-300", 140);
        Aeronave a380 = new Aeronave("380", "Airbus A380", 644);
        gerAeronaves.adicionar(b737);
        gerAeronaves.adicionar(a380);

        // Cadastrar aeroportos
        Aeroporto gru = new Aeroporto("GRU", "Guarulhos Intl", new Geo(-23.4356, -46.4731));
        Aeroporto poa = new Aeroporto("POA", "Salgado Filho Intl", new Geo(-29.9939, -51.1711));
        gerAeroportos.adicionar(gru);
        gerAeroportos.adicionar(poa);

        // Criar rota
        Rota rota1 = new Rota(latam, gru, poa, b737);
        gerRotas.adicionar(rota1);

        // Criar voos
        LocalDateTime datahora = LocalDateTime.of(2023, 9, 15, 8, 0);
        Duration duracao1 = Duration.ofMinutes(120);
        Voo voo = new Voo(datahora, duracao1, rota1, Voo.Status.CONFIRMADO);
		
		gerVoos.adicionar(voo);

        // Exibir
        System.out.println("=== Companhias ===");
        for (CiaAerea c : gerCias.listarTodas())
            System.out.println(c);

        System.out.println("\n=== Aeronaves ===");
        for (Aeronave a : gerAeronaves.listarTodas())
            System.out.println(a);

        System.out.println("\n=== Aeroportos ===");
        for (Aeroporto a : gerAeroportos.listarTodos())
            System.out.println(a);

        System.out.println("\n=== Rotas ===");
        for (Rota r : gerRotas.listarTodas())
            System.out.println(r);

        System.out.println("\n=== Voos ===");
        for (Voo v : gerVoos.listarTodos())
            System.out.println(v);
    }
}