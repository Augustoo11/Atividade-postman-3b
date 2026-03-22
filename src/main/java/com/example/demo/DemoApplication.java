package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@SpringBootApplication

	public class DemoApplication {
	@GetMapping("/contato")
	public String buscarContato() { 
		return "GET: Contato buscado com sucesso!";
	}

	@PostMapping("/contato")
	public String criarContato() { 
		return "POST: Contato criado com sucesso";
	}

	@PutMapping("/contato")
	public String atualizarContato() { 
		return "PUT: Contato atualizado com sucesso!";
	}

	@DeleteMapping("/contato")
	public String deletarContato() { 
		return "DELETE: Contato deletado com sucesso!";
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
