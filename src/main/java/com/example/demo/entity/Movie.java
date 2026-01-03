package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Year;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	private String movieCode;
	private String title;
	private String director;
	private Year releaseYear;
}
