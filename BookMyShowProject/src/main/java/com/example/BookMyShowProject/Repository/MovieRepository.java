package com.example.BookMyShowProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookMyShowProject.Model.Movie;

public interface MovieRepository extends JpaRepository <Movie ,Long> {
  
	List<Movie> findByLanguage(String language);
	
	List<Movie> findByGenre(String Genre);
	
	List<Movie> findByTitleContaining(String title);
	}
