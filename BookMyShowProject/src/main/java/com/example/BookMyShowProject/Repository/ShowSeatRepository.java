package com.example.BookMyShowProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BookMyShowProject.Model.ShowSeat;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
  List<ShowSeat> findByShowId(Long movieId);
  
  List <ShowSeat> findByShowIdAndStatus (Long showId ,String status);
}
