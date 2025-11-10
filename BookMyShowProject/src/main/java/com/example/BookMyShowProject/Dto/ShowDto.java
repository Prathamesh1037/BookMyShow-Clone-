package com.example.BookMyShowProject.Dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowDto {
     private Long id;
     private LocalDateTime startTime;
     private LocalDateTime endTime;
     private MovieDto movie;
     private ScreenDto screen;
     private List<ShowSeatDto> availableSeats;
	 public Long getId() {
		 return id;
	 }
	 public void setId(Long id) {
		 this.id = id;
	 }
	 public LocalDateTime getStartTime() {
		 return startTime;
	 }
	 public void setStartTime(LocalDateTime startTime) {
		 this.startTime = startTime;
	 }
	 public LocalDateTime getEndTime() {
		 return endTime;
	 }
	 public void setEndTime(LocalDateTime endTime) {
		 this.endTime = endTime;
	 }
	 public MovieDto getMovie() {
		 return movie;
	 }
	 public void setMovie(MovieDto movie) {
		 this.movie = movie;
	 }
	 public ScreenDto getScreen() {
		 return screen;
	 }
	 public void setScreen(ScreenDto screen) {
		 this.screen = screen;
	 }
	 public List<ShowSeatDto> getAvailableSeats() {
		 return availableSeats;
	 }
	 public void setAvailableSeats(List<ShowSeatDto> availableSeats) {
		 this.availableSeats = availableSeats;
	 }
     
}
