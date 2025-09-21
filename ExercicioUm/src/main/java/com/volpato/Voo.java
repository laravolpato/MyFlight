package com.volpato;

/* public class Voo {
	
	public enum Status { CONFIRMADO, ATRASADO, CANCELADO };
	
	private LocalDateTime datahora;
	private Duration duracao;
	private Rota rota;
	private Status status;
	
	public Voo(LocalDateTime datahora, Duration duracao, Rota rota, Status CONFIRMADO) {
		this.rota = rota;
		this.datahora = datahora;
		this.duracao = duracao;
		this.status = Status.CONFIRMADO; 
	
	}

	public Voo(Rota rota, Duration duracao) {
		this.datahora = LocalDateTime.of(2016, 8, 12, 12, 0);
        this.rota = rota;
		this.duracao = duracao;
		this.status = Status.CONFIRMADO;
	}

	public Rota getRota() {
		return rota;
	}
	
	public LocalDateTime getDatahora() {
		return datahora;
	}
	
	public Duration getDuracao() {
		return duracao;
	}
	
	public Status getStatus() {
		return status;
	}
	
	public void setStatus(Status novo) {
		this.status = novo;
	}

	@Override
	public String toString() {
		return "\n Data e hora: " +datahora+ "\nDuração:" +duracao+ " \nRota: " + rota + "( " + status + ")";
	}
} */

import java.time.LocalDateTime;

public abstract class Voo {
    public enum Status { CONFIRMADO, ATRASADO, CANCELADO };

    private LocalDateTime datahora;
    private Status status;

    public Voo(LocalDateTime datahora) {
        this.datahora = datahora;
        this.status = Status.CONFIRMADO;
    }

    public LocalDateTime getDatahora() {
        return datahora;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status s) {
        this.status = s;
    }

    // Interface pública exigida pelo enunciado
    public abstract Rota getRota();
    public abstract java.time.Duration getDuracao();

    @Override
    public String toString() {
        return status + " " + datahora;
    }
}
