package com.example.BookMyShowProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyShowProject.Dto.BookingDto;
import com.example.BookMyShowProject.Dto.BookingRequestDto;
import com.example.BookMyShowProject.Service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/bookings")
@CrossOrigin(origins = "*") 
public class BookingController {
	
	  @Autowired
	  
      BookingService bookingService;
	  @PostMapping
      public ResponseEntity<BookingDto> createBooking(@Valid @RequestBody BookingRequestDto bookingRequest){
    	    return new ResponseEntity<>(bookingService.createBooking(bookingRequest),HttpStatus.CREATED);
      }
	  
	  @GetMapping("/{id}")
	    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long id) {
	        BookingDto bookingDto = bookingService.getBookingById(id);
	        return ResponseEntity.ok(bookingDto);
	    }
	  
	  @GetMapping("/number/{bookingNumber}")
	    public ResponseEntity<BookingDto> getBookingByNumber(@PathVariable String bookingNumber) {
	        BookingDto bookingDto = bookingService.getBookingByNumber(bookingNumber);
	        return ResponseEntity.ok(bookingDto);
	    }
	  
	  @GetMapping("/user/{userId}")
	    public ResponseEntity<List<BookingDto>> getBookingsByUserId(@PathVariable Long userId) {
	        List<BookingDto> bookings = bookingService.getBookingByUserId(userId);
	        return ResponseEntity.ok(bookings);     
	    }
	  @PutMapping("/cancel/{id}")
	  public ResponseEntity<BookingDto> cancelBooking(@PathVariable Long id) {
	        BookingDto cancelledBooking = bookingService.cancelBooking(id);
	        return ResponseEntity.ok(cancelledBooking);
	    }
}
