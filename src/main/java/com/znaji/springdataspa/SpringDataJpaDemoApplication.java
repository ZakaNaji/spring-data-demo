package com.znaji.springdataspa;

import com.github.javafaker.Faker;
import com.znaji.springdataspa.entity.*;
import com.znaji.springdataspa.repository.AuthorRepository;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner runner(DataInitializer dataInitializer) {
		return args -> {
			dataInitializer.testJpaSpecification();
		};
	}
}

@Service
class DataInitializer {
	@PersistenceContext
	EntityManager em;

	@Autowired AuthorRepository authorRepository;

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

	@Transactional
	public void testAuthors() {
		Faker faker = new Faker();
		Author author = Author.builder()
				.firstName(faker.name().firstName())
				.lastName(faker.name().lastName())
				.email(faker.internet().emailAddress())
				.age(33)
				.createdAt(LocalDateTime.now())
				.build();
		authorRepository.save(author);

		//update age:

		authorRepository.updateAuthorAge(45, author.getId());
		Optional<Author> author1 = authorRepository.findById(author.getId());
		System.out.println(author1.get().getAge());
	}

	@Transactional
	public void testJpaSpecification() {
		Faker faker = new Faker();
		List<Author> authors = new ArrayList<>();
		for (int i = 0; i < 50; i++) {
			Author author = Author.builder()
					.firstName(faker.name().firstName())
					.lastName(faker.name().lastName())
					.email(faker.internet().emailAddress())
					.age(faker.number().numberBetween(25, 72))
					.createdAt(LocalDateTime.now())
					.build();
			authors.add(author);
		}
		authorRepository.saveAll(authors);

		authorRepository.findAll(Specification
						.where(findAuthorsWithAge(30))
						.and(findAuthorWithSpecificEmail("gmail")))
				.forEach(System.out::println);

	}

	public static Specification<Author> findAuthorsWithAge(int age) {
		return (root, query, cb) -> {
			if (age < 0) return null;
			return cb.greaterThan(root.get("age"), age);
		};
	}

	public static Specification<Author> findAuthorWithSpecificEmail(String email) {
		return ((root, query, criteriaBuilder)
				-> criteriaBuilder.like(root.get("email"), "%" + email + "%"));
	}
}
