package com.example.BookMyShowProject.Dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDto {
    
	 private Long userid;
     protected Long showId;
     private List<Long> seatIds;
     private String paymentMethod;
     public Long getUserid() {
 		return userid;
 	}
 	public void setUserid(Long userid) {
 		this.userid = userid;
 	}
 	public Long getShowId() {
 		return showId;
 	}
 	public void setShowId(Long showId) {
 		this.showId = showId;
 	}
 	public List<Long> getSeatIds() {
 		return seatIds;
 	}
 	public void setSeatIds(List<Long> seatIds) {
 		this.seatIds = seatIds;
 	}
 	public String getPaymentMethod() {
 		return paymentMethod;
 	}
 	public void setPaymentMethod(String paymentMethod) {
 		this.paymentMethod = paymentMethod;
 	}
}
