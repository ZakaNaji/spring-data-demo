package com.znaji.springdataspa;

import com.znaji.springdataspa.entity.*;
import jakarta.persistence.*;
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
			dataInitializer.testResource();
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

	@Transactional
	public void testResource() {
		Video video = new Video();
		video.setName("The 300");
		video.setSize(200);
		video.setLength(150);

		File file = new File();
		file.setName("Doc");
		file.setType("txt");
		file.setSize(100);

		em.persist(video);
		em.persist(file);

		System.out.println("All resources: ");
		TypedQuery<Resource> query = em.createQuery("SELECT r from Resource r", Resource.class);
		query.getResultList().forEach(System.out::println);

		System.out.println("All video: ");
		TypedQuery<Video> videoQuery = em.createQuery("select v from Video v", Video.class);
		videoQuery.getResultList().forEach(System.out::println);
	}
}
