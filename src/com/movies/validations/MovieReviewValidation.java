package com.movies.validations;

import java.time.LocalDate;
import java.util.Map;

import com.movies.core.Genre;
import com.movies.core.MovieReview;
import com.movies.custom_exceptions.MovieReviewException;

public class MovieReviewValidation {
	public static MovieReview validateAllInputs(Map<String, MovieReview> map, String id, String movieName, String genre,
			String reviewerName, LocalDate date, Double rating, String comments) throws MovieReviewException {
		notBlank(movieName);
		notBlank(reviewerName);
		notBlank(comments);
		ratingCheck(rating);
		reviewDateFutureProof(date);
		checkId(map, id);
		Genre validGenre = parseAndValidateGenreAndReviewComment(genre, comments);
		
		return new MovieReview(id, movieName, validGenre, reviewerName, date, rating, comments);
	}

	private static void checkId(Map<String, MovieReview> map, String id) throws MovieReviewException {
		// TODO Auto-generated method stub
		if (map.containsKey(id))
			throw new MovieReviewException("Id should not be duplicate");
	}

	private static void reviewDateFutureProof(LocalDate date) throws MovieReviewException {
		if (date.isAfter(LocalDate.now()))
			throw new MovieReviewException("Date should not be in future");

	}

	private static void ratingCheck(Double rating) throws MovieReviewException {
		if (rating > 5.0 || rating < 1.0)
			throw new MovieReviewException("Rating should be between 1 to 5");
	}

	private static void notBlank(String field) throws MovieReviewException {
		if (field.isBlank())
			throw new MovieReviewException("Field Should not be blank");
	}
	
	private static Genre parseAndValidateGenreAndReviewComment(String genre, String comment) throws IllegalStateException, MovieReviewException{
		Genre validGenre = Genre.valueOf(genre.toUpperCase());
		
		if (comment == null || comment.isBlank()) {
			throw new MovieReviewException("Review comments can't be blank!");
		}
		
		if(comment.strip().length() < validGenre.getMinCommentLength()) {
			throw new MovieReviewException("Minimum comment length for "+validGenre.name()+" is "+validGenre.getMinCommentLength());
		}
		
		return validGenre;
	}

//	private static void ckeckEmail(String email) throws MovieReviewException {
//		String regexp = "[\\w.+-]+@[\\w.-]+\\.(in|com|org)";
//		if (email == null || !email.matches(regexp))
//			throw new MovieReviewException("Email should be valid");
//	}
}
