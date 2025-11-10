package com.example.BookMyShowProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyShowProject.Dto.TheaterDto;
import com.example.BookMyShowProject.Model.Theater;
import com.example.BookMyShowProject.Service.TheaterService;

import com.example.BookMyShowProject.Dto.TheaterDto;
import com.example.BookMyShowProject.Service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@CrossOrigin(origins = "*") // Allow frontend access
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    /**
     * ✅ Create a new theater
     * Example: POST /api/theaters
     */
    @PostMapping
    public ResponseEntity<TheaterDto> createTheater(@RequestBody TheaterDto theaterDto) {
        TheaterDto createdTheater = theaterService.createTheater(theaterDto);
        return ResponseEntity.ok(createdTheater);
    }

    /**
     * ✅ Get theater by ID
     * Example: GET /api/theaters/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<TheaterDto> getTheaterById(@PathVariable Long id) {
        TheaterDto theater = theaterService.getTheaterById(id);
        return ResponseEntity.ok(theater);
    }

    /**
     * ✅ Get all theaters
     * Example: GET /api/theaters
     */
    @GetMapping
    public ResponseEntity<List<TheaterDto>> getAllTheaters() {
        List<TheaterDto> theaters = theaterService.getAllTheaters();
        return ResponseEntity.ok(theaters);
    }

    /**
     * ✅ Get theaters by city
     * Example: GET /api/theaters/city/{city}
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<TheaterDto>> getAllTheaterByCity(@PathVariable String city) {
        List<TheaterDto> theaters = theaterService.getAllTheaterByCity(city);
        return ResponseEntity.ok(theaters);
    }

    /**
     * ✅ Update theater by ID
     * Example: PUT /api/theaters/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<TheaterDto> updateTheater(@PathVariable Long id, @RequestBody TheaterDto theaterDto) {
        TheaterDto updatedTheater = theaterService.updateTheater(id, theaterDto);
        return ResponseEntity.ok(updatedTheater);
    }

    /**
     * ✅ Delete theater by city
     * Example: DELETE /api/theaters/city/{city}
     */
    @DeleteMapping("/city/{city}")
    public ResponseEntity<String> deleteTheater(@PathVariable String city) {
        theaterService.deleteTheater(city);
        return ResponseEntity.ok("Theater in city '" + city + "' deleted successfully.");
    }
}

