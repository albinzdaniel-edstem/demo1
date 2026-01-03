package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class RatingRequestDto {
	@Min(0)
	@Max(10)
	private int score;
	@NotBlank
	private String reviewText;
	@NotNull
	private LocalDate ratedOn;
}
