package com.example.BookMyShowProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BookMyShowProject.Model.Screen;


@Repository
public interface ScreenRepository extends JpaRepository<Screen,Long> {
   List<Screen> findByTheaterId(Long theaterId);
}
