package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Status;

@Service
public class StatusService {

	private List<Status> status = new ArrayList<>();
	
	public String cadastrar (String nomeSistema , String versao, boolean online) {
		status.add(new Status(nomeSistema, versao, online));
		return "Sistema cadastrado com sucesso!";
	}


	public List<Status> mostrarStatusDetalhado(){
		return status;
	}
	
	
	
	
}
