package com.example.demo.dto;

import com.example.demo.entity.Movie;
import com.example.demo.entity.Rating;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class MovieRatingResponseDto {
	Movie movie;
	List<Rating> allRatings;
	Double avgRating;
	int totalRatings;
	Map<Integer,Long> scoreDistribution;
}
