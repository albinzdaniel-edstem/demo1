package com.example.demo.service;

import com.example.demo.dto.CreateMovieRequestDto;
import com.example.demo.dto.CreateMovieResponseDto;
import com.example.demo.dto.MovieRatingResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface RatingService {

CreateMovieResponseDto createMovieWithRating(CreateMovieRequestDto request);

MovieRatingResponseDto getMovieWithRatings(String movieCode);
}
