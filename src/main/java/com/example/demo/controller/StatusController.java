package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Status;
import com.example.demo.service.StatusService;


@RestController
@RequestMapping("/status")
public class StatusController {

    private final StatusService statusService;


    StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

	@PostMapping
	public String cadastrar(@RequestParam String nomeSistema, @RequestParam String versao , @RequestParam boolean online) {
		return statusService.cadastrar(nomeSistema, versao, online);
	}
    
    
	@GetMapping
	public String returnStatus() {
		return "Sistema online!";
	}
		
	
	
	@GetMapping("/detalhado")
	public List<Status> StatusDetalhado() {
		return statusService.mostrarStatusDetalhado() ;
	}
}
