package com.example.BookMyShowProject.Dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {
    private Long id;
    private String bookingNumber;
    private LocalDateTime bookingTime;
    private UserDto user;
    private ShowDto show;
    private double totalAmount;
    private List<ShowSeatDto> seats;
    private PaymentDto paymentDto;
    public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	private String status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getBookingNumber() {
		return bookingNumber;
	}
	public void setBookingNumber(String bookingNumber) {
		this.bookingNumber = bookingNumber;
	}
	public LocalDateTime getBookingTime() {
		return bookingTime;
	}
	public void setBookingTime(LocalDateTime bookingTime) {
		this.bookingTime = bookingTime;
	}
	public UserDto getUser() {
		return user;
	}
	public void setUser(UserDto user) {
		this.user = user;
	}
	public ShowDto getShow() {
		return show;
	}
	public void setShow(ShowDto show) {
		this.show = show;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public List<ShowSeatDto> getSeats() {
		return seats;
	}
	public void setSeats(List<ShowSeatDto> seats) {
		this.seats = seats;
	}
	public PaymentDto getPaymentDto() {
		return paymentDto;
	}
	public void setPaymentDto(PaymentDto paymentDto) {
		this.paymentDto = paymentDto;
	}
    
}
