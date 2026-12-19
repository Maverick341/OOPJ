package com.movies.core;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class MovieReview {
	private String id;
	private String movieName;
	private Genre genre;
	private String reviewerName;
	private LocalDate date;
	private Double rating;
	private String comments;
}
