package com.znaji.springdataspa;

import com.znaji.springdataspa.entity.Author;
import com.znaji.springdataspa.entity.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;

@SpringBootApplication
public class SpringDataJpaDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner runner(DataInitializer dataInitializer) {
		return args -> {
			dataInitializer.test();
		};
	}
}

@Service
class DataInitializer {
	@PersistenceContext
	EntityManager em;

	@Transactional
	public void test() {
		Author author = Author.builder().firstName("Zakaria").lastName("naji").email("znaji@gmail.com").createdAt(LocalDateTime.now()).age(30).books(new ArrayList<>()).build();
		Book book = Book.builder().title("Spring jpa for noobs").description("Explain jpa for noobs").authors(new ArrayList<>()).build();

		author.getBooks().add(book);
		try {
			em.persist(book);
			em.persist(author);

			//
			Book fetchedBook = em.find(Book.class, 1l);
			System.out.println(fetchedBook.getAuthors());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
