package com.example.BookMyShowProject.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookMyShowProject.Dto.ShowDto;
import com.example.BookMyShowProject.Model.Show;
import com.example.BookMyShowProject.Service.ShowService;

@RestController
@RequestMapping("/api/shows")
@CrossOrigin(origins = "*") // allow access from frontend apps
public class ShowController {

    @Autowired
    private ShowService showService;

    /**
     * ✅ Create a new show
     * Example: POST /api/shows
     */
    @PostMapping
    public ResponseEntity<ShowDto> createShow(@RequestBody ShowDto showDto) {
        ShowDto createdShow = showService.createShow(showDto);
        return ResponseEntity.ok(createdShow);
    }

    /**
     * ✅ Get show by ID
     * Example: GET /api/shows/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ShowDto> getShowById(@PathVariable Long id) {
        ShowDto show = showService.getShowById(id);
        return ResponseEntity.ok(show);
    }

    /**
     * ✅ Get all shows
     * Example: GET /api/shows
     */
    @GetMapping
    public ResponseEntity<List<ShowDto>> getAllShows() {
        List<ShowDto> shows = showService.getAllShows();
        return ResponseEntity.ok(shows);
    }

    /**
     * ✅ Get shows by movie ID
     * Example: GET /api/shows/movie/{movieId}
     */
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowDto>> getShowsByMovie(@PathVariable Long movieId) {
        List<ShowDto> shows = showService.getShowsByMovie(movieId);
        return ResponseEntity.ok(shows);
    }

    /**
     * ✅ Get shows by movie and city
     * Example: GET /api/shows/movie/{movieId}/city/{city}
     */
    @GetMapping("/movie/{movieId}/city/{city}")
    public ResponseEntity<List<ShowDto>> getShowsByMovieAndCity(
            @PathVariable Long movieId,
            @PathVariable String city) {
        List<ShowDto> shows = showService.getShowsByMovieAndCity(movieId, city);
        return ResponseEntity.ok(shows);
    }

    /**
     * ✅ Get shows within a date range
     * Example: GET /api/shows/date-range?startDate=2025-11-01T00:00:00&endDate=2025-11-08T23:59:59
     */
    @GetMapping("/date-range")
    public ResponseEntity<List<ShowDto>> getShowsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<ShowDto> shows = showService.getShowsByDateRange(startDate, endDate);
        return ResponseEntity.ok(shows);
    }
}