package com.example.BookMyShowProject.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BookMyShowProject.Model.Theater;

@Repository
public interface TheaterRepository extends JpaRepository<Theater ,Long> {
  List<Theater> findByCity(String city);
  Optional<Theater> findBycity(String city);
}
