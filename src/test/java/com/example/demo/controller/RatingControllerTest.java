package com.example.demo.controller;

import com.example.demo.dto.MovieRatingResponseDto;
import com.example.demo.entity.Movie;
import com.example.demo.entity.Rating;
import com.example.demo.exception.GlobalExceptionHandler;
import com.example.demo.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RatingControllerTest {
	@Autowired
private MockMvc mockMvc;

@MockitoBean
private RatingService ratingService;

	@Test
	void createMovieRating() {
	}

	@Test
	void getMovieRatings() throws Exception {
		//Given
		String movieCode = "MOV123";
		MovieRatingResponseDto responseDto = MovieRatingResponseDto.builder()
				.movie(Movie.builder().build())
				.allRatings(List.of(Rating.builder().build()))
				.avgRating(1.0)
				.scoreDistribution(Map.of(1,1L))
				.build();

		//When
		when(ratingService.getMovieWithRatings(movieCode))
				.thenReturn(responseDto);

		//Then
		mockMvc.perform(get("/api/movies/{movieCode}",movieCode))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.avgRating").value(1.0));
	}
}