package com.example.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.time.Year;

@Data
@Builder
public class CreateMovieRequestDto {
	@NotBlank
	private String movieCode;
	@NotBlank
	private String title;
	@NotBlank
	private String director;
	@NotNull
	private Year releaseYear;
	@NotNull
	@Valid
	private RatingRequestDto ratingRequestDto;
}
