package com.znaji.springdataspa.repository;

import com.znaji.springdataspa.entity.Author;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface AuthorRepository extends JpaRepository<Author, Long>, JpaSpecificationExecutor<Author> {

    //@Transactional
    @Modifying()
    @Query("UPDATE Author a SET a.age= :newAge WHERE a.id = :id")
    public int updateAuthorAge(@Param("newAge") int newAge, Long id);

}