package com.techlabz.myfirstproject;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.techlabz.myfirstproject.entities.Category;
import com.techlabz.myfirstproject.entities.Product;
import com.techlabz.myfirstproject.repositories.CategoryRepository;
import com.techlabz.myfirstproject.repositories.ProductRepository;

@SpringBootApplication
public class MyfirstprojectApplication implements CommandLineRunner {
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private ProductRepository productRepository;
	

	public static void main(String[] args) {
		SpringApplication.run(MyfirstprojectApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Category cat1 = new Category(null, "Eletronicos");
		Category cat2 = new Category(null, "Livros");
		Category cat3 = new Category(null, "Notebooks");
		categoryRepository.save(cat1);
		categoryRepository.save(cat2);
		categoryRepository.save(cat3);
		
		Product prod1 = new Product(null, "Fone de ouvido", 25.0, cat1);
		Product prod2 = new Product(null, "Mouse sem fio", 75.0, cat1);
		Product prod3 = new Product(null, "Java: Use a cabeça", 100.0, cat2);
		Product prod4 = new Product(null, "Delphi a bíblia", 155.0, cat2);
		Product prod5 = new Product(null, "Notebook Lenovo Yoga", 2700.0, cat3);
		productRepository.save(prod1);
		productRepository.save(prod2);
		productRepository.save(prod3);
		productRepository.save(prod4);
		productRepository.save(prod5);
		
		cat1.getProducts().addAll(Arrays.asList(prod1, prod2));
		cat2.getProducts().addAll(Arrays.asList(prod3, prod4));
		cat3.getProducts().addAll(Arrays.asList(prod5));
		
		
		
		
		
	}

}
