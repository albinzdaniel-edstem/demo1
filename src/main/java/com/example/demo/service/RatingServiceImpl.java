package com.example.demo.service;

import com.example.demo.dto.CreateMovieRequestDto;
import com.example.demo.dto.CreateMovieResponseDto;
import com.example.demo.dto.MovieRatingResponseDto;
import com.example.demo.entity.Movie;
import com.example.demo.entity.Rating;
import com.example.demo.exception.MovieNotFoundException;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService{
	private final MovieRepository movieRepository;
	private final RatingRepository ratingRepository;

public CreateMovieResponseDto createMovieWithRating(CreateMovieRequestDto request){
	Movie newMovie = Movie.builder()
			.movieCode(request.getMovieCode())
			.title(request.getTitle())
			.director(request.getDirector())
			.releaseYear(request.getReleaseYear())
			.build();

	Movie savedMovie = movieRepository.save(newMovie);

	Rating newRating = Rating.builder()
			.movie(savedMovie)
			.score(request.getRatingRequestDto().getScore())
			.reviewText(request.getRatingRequestDto().getReviewText())
			.ratedOn(request.getRatingRequestDto().getRatedOn())
			.build();

	Rating savedRating = ratingRepository.save(newRating);

	return CreateMovieResponseDto.builder()
			.movie(savedMovie)
			.rating(savedRating)
			.build();
}

public MovieRatingResponseDto getMovieWithRatings(String movieCode){
Optional<Movie> movie = movieRepository.findMovieByMovieCodeIs(movieCode);
	if (movie.isPresent()){
		List<Rating> allRatingList = ratingRepository.findRatingsByMovie_Id(movie.get().getId());
		Double avgRating = allRatingList.stream()
				.mapToInt(Rating::getScore)
				.average()
				.orElse(0.0);
		int ratingCount = allRatingList.size();
		Map<Integer,Long> ratingDistribution = allRatingList.stream()
				.collect(Collectors.groupingBy(Rating::getScore,Collectors.counting()));

		return MovieRatingResponseDto.builder()
				.movie(movie.get())
				.allRatings(allRatingList)
				.avgRating(avgRating)
				.totalRatings(ratingCount)
				.scoreDistribution(ratingDistribution)
				.build();
	}
	else throw new MovieNotFoundException("Movie not found with code:"+movieCode);
}
}
