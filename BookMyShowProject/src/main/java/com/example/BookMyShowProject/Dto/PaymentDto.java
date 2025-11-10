package com.example.BookMyShowProject.Dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {
   private Long id;
   private String transactionId;
   private Double amount;
   private LocalDateTime paymentTime;
   private String paymentMethod;
   private String status;
   public Long getId() {
	return id;
   }
   public void setId(Long id) {
	this.id = id;
   }
   public String getTransactionId() {
	return transactionId;
   }
   public void setTransactionId(String transactionId) {
	this.transactionId = transactionId;
   }
   public Double getAmount() {
	return amount;
   }
   public void setAmount(Double amount) {
	this.amount = amount;
   }
   public LocalDateTime getPaymentTime() {
	return paymentTime;
   }
   public void setPaymentTime(LocalDateTime paymentTime) {
	this.paymentTime = paymentTime;
   }
   public String getPaymentMethod() {
	return paymentMethod;
   }
   public void setPaymentMethod(String paymentMethod) {
	this.paymentMethod = paymentMethod;
   }
   public String getStatus() {
	return status;
   }
   public void setStatus(String status) {
	this.status = status;
   }
   
}
