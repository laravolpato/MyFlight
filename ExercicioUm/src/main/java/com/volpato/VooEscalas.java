package com.volpato;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VooEscalas extends Voo {
    private List<Rota> rotas; 

    private static final double VELOCIDADE = 805.0;
    private static final int MINUTOS_PADRAO_POR_TRECHO = 30;

    public VooEscalas(LocalDateTime datahora) {
        super(datahora);
        this.rotas = new ArrayList<>();
    }

    public void adicionaRota(Rota r) {
        if (r != null) rotas.add(r);
    }

    @Override
    public Rota getRota() {
        return rotas.isEmpty() ? null : rotas.get(0);
    }

    public List<Rota> getRotas() {
        return new ArrayList<>(rotas);
    }

    @Override
    public Duration getDuracao() {
        double totalMinutos = 0.0;

        for (Rota r : rotas) {
            double km = Geo.distancia(r.getOrigem().getLocal(), r.getDestino().getLocal());
            double horasVoo = km / VELOCIDADE;
            totalMinutos += horasVoo * 60.0;
        }

        totalMinutos += rotas.size() * MINUTOS_PADRAO_POR_TRECHO;

        long minutosArredondados = Math.round(totalMinutos);
        return Duration.ofMinutes(minutosArredondados);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        if (rotas.isEmpty()) {
            sb.append(" - (sem rotas)");
        } else {
            sb.append(" - ");
            for (int i = 0; i < rotas.size(); i++) {
                if (i > 0) sb.append(" -> ");
                sb.append(rotas.get(i).getOrigem().getCodigo())
                  .append("->")
                  .append(rotas.get(i).getDestino().getCodigo());
            }
            sb.append(" (duração: ").append(formatDuration(getDuracao())).append(")");
        }
        return sb.toString();
    }

    private String formatDuration(Duration d) {
        long min = d.toMinutes();
        long h = min / 60;
        long m = min % 60;
        return String.format("%dh %02dm", h, m);
    }
}

/* 
import java.time.Duration;
import java.time.LocalDateTime;

public class VooEscalas extends Voo {
    private Rota rotaFinal;

    public VooEscalas(Rota rota, Rota rotaFinal, LocalDateTime datahora, Duration duracao) {
        super(datahora, duracao, rota, Status.CONFIRMADO); 
        this.rotaFinal = rotaFinal;
    }

    public Rota getRotaFinal() {
        return rotaFinal;
    }

    @Override
    public String toString() {
        return super.toString() + " -> " + rotaFinal;
    }
}
*/