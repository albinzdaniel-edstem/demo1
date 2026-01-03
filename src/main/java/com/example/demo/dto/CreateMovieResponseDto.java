package com.example.demo.dto;

import com.example.demo.entity.Movie;
import com.example.demo.entity.Rating;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateMovieResponseDto {
	private Movie movie;
	private Rating rating;
}
