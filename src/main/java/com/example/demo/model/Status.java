package com.example.demo.model;

public class Status {
	
	private String nomeSistema;
	private String versao;
	private boolean online;
	
	
	
	public Status() {
		super();
	}


	public Status(String nomeSistema, String versao, boolean online) {
		this.nomeSistema = nomeSistema;
		this.versao = versao;
		this.online = online;
	}


	public String getNomeSistema() {
		return nomeSistema;
	}

	public void setNomeSistema(String nomeSistema) {
		this.nomeSistema = nomeSistema;
	}

	public String getVersao() {
		return versao;
	}

	public void setVersao(String versao) {
		this.versao = versao;
	}

	public boolean isOnline() {
		return online;
	}

	public void setOnline(boolean online) {
		this.online = online;
	}
	
	

	
}