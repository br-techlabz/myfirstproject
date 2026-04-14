package com.techlabz.myfirstproject.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlabz.myfirstproject.entities.Category;

@RestController
@RequestMapping(value = "/categories")
public class CategoryResource {
	
	
	//Lista todas aas categorias
	@GetMapping
	public ResponseEntity<List<Category>> findAll(){
		List<Category> lista = new ArrayList<>();
		lista.add(new Category(1L, "Eletronicos"));
		lista.add(new Category(2L, "Livros"));
		
		return ResponseEntity.ok().body(lista);
	}
	
	//Lista somente uma categoria. Neste caso ira listar somente a categoria 1 por estar hardcode! 
	@GetMapping(value = "/{id}")
	public ResponseEntity<Category> findById(@PathVariable Long id){
		Category cat = new Category(1L, "Eletronicos"); 
		return ResponseEntity.ok().body(cat);
	}
	
}
