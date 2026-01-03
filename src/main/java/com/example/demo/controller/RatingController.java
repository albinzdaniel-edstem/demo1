package com.example.demo.controller;

import com.example.demo.dto.CreateMovieRequestDto;
import com.example.demo.dto.CreateMovieResponseDto;
import com.example.demo.dto.MovieRatingResponseDto;
import com.example.demo.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/movies")
public class RatingController {
	private final RatingService ratingService;

	@PostMapping
	ResponseEntity<CreateMovieResponseDto> createMovieRating(@RequestBody @Valid CreateMovieRequestDto request){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ratingService.createMovieWithRating(request));
	}

	@GetMapping("/{movieCode}")
	ResponseEntity<MovieRatingResponseDto> getMovieRatings(@PathVariable String movieCode){
		log.info("Getting movie with code:{}", movieCode);
		return new ResponseEntity<>(ratingService.getMovieWithRatings(movieCode), HttpStatus.OK);
	}
}
