package com.volpato;

import java.time.Duration;
import java.time.LocalDateTime;

public class VooDireto extends Voo {
    private Rota rota;

    private static final double VELOCIDADE = 805.0;
    private static final int MINUTOS_PADRAO_POR_TRECHO = 30;

    public VooDireto(LocalDateTime datahora, Rota rota) {
        super(datahora);
        this.rota = rota;
    }

    @Override
    public Rota getRota() {
        return rota;
    }

    @Override
    public Duration getDuracao() {
        double km = Geo.distancia(rota.getOrigem().getLocal(), rota.getDestino().getLocal());
        double horasVoo = km / VELOCIDADE;
        double minutosVoo = horasVoo * 60.0;

        double totalMinutos = minutosVoo + MINUTOS_PADRAO_POR_TRECHO; // 30 min extra
        long minutosArredondados = Math.round(totalMinutos);
        return Duration.ofMinutes(minutosArredondados);
    }

    @Override
    public String toString() {
        return super.toString() + " - " + rota + " (duração: " + formatDuration(getDuracao()) + ")";
    }

    private String formatDuration(Duration d) {
        long min = d.toMinutes();
        long h = min / 60;
        long m = min % 60;
        return String.format("%dh %02dm", h, m);
    }
}

/* VooVariasEscalas
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VooVariasEscalas extends Voo {
    private List<Rota> escalas;

    public VooVariasEscalas(Rota rotaInicial, LocalDateTime datahora, Duration duracao) {
        super(datahora, duracao, rotaInicial, Status.CONFIRMADO);
        this.escalas = new ArrayList<>();
    }

    public void adicionarEscala(Rota escala) {
        escalas.add(escala);
    }

    public List<Rota> getEscalas() {
        return escalas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        for (Rota r : escalas) {
            sb.append(" -> ").append(r);
        }
        return sb.toString();
    }
} */