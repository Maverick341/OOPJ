package com.movies.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.movies.core.MovieReview;
import com.movies.custom_exceptions.MovieReviewException;

public interface MovieReviewService {
	String addMovieReview(String id, String movieName, String genre,
			String reviewerName, LocalDate date, Double rating, String comments) throws MovieReviewException;
	void displayAllReview();
	
	String updateByMovieReview(String id, Double rating) throws MovieReviewException;
	
	String deleteById(String id) throws MovieReviewException;
	
	String displayReviewByReviewerName(String name)  throws MovieReviewException;
	
	String displayReviewByMovieName(String name) throws MovieReviewException;
	
	public List<MovieReview> sortByRating();
	
	public Map<String, MovieReview>  sortById();
}
