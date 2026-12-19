package com.movies.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.movies.core.Genre;
import com.movies.core.MovieReview;
import com.movies.custom_exceptions.MovieReviewException;

import static com.movies.validations.MovieReviewValidation.validateAllInputs;

public class MovieReviewServiceImpl implements MovieReviewService {
	
	Map<String, MovieReview> map = new HashMap<>();
	
	public MovieReviewServiceImpl() {
		map.put("101", new MovieReview("101", "RRR",Genre.ACTION, "Ram", LocalDate.parse("2026-12-10"), 4.5, "Excellent movie"));
		
		map.put("105", new MovieReview("105", "Hera Pheri", Genre.COMEDY, "Sita", LocalDate.parse("2026-12-11"), 4.0, "Very funny"));

		map.put("103", new MovieReview("103", "Pushpa", Genre.ACTION, "Aditi", LocalDate.parse("2026-12-12"), 3.5, "Good acting"));

		map.put("109", new MovieReview("109", "Sita Gita", Genre.COMEDY, "Gita", LocalDate.parse("2026-12-13"), 4.2, "Badiya movie"));

		map.put("108", new MovieReview("108", "KGF", Genre.ACTION, "Rahul", LocalDate.parse("2026-12-14"), 5.0, "Amazing movie"));
	}

	@Override
	public String addMovieReview(String id, String movieName, String genre,
			String reviewerName, LocalDate date, Double rating, String comments) throws MovieReviewException {
		// TODO Auto-generated method stub
		MovieReview mov = validateAllInputs(map, id, movieName, genre, reviewerName, date, rating, comments);
		map.put(id, mov);
		return "Movie Review with id: "+id+" added successfully";
	}

	@Override
	public void displayAllReview() {
		// TODO Auto-generated method stub
		map.values().forEach(System.out::println);
	}

	@Override
	public String updateByMovieReview(String id, Double rating) throws MovieReviewException {
		if(!map.containsKey(id)) {
			throw new MovieReviewException("Id not found");
		}
		
		if(rating<1.0 || rating>5.0) {
			throw new MovieReviewException("Rating not valid");
		}
		
		MovieReview review = map.get(id);
		review.setRating(rating);
		return "Rating updated";
	}

	@Override
	public String deleteById(String id) throws MovieReviewException {
		// TODO Auto-generated method stub
		if(!map.containsKey(id)) {
			throw new MovieReviewException("Id not found");
		}
		
		map.remove(id);
		
		return "Review deleted successfully";
	}

	@Override
	public String displayReviewByReviewerName(String name) throws MovieReviewException {
		String result = map.values().stream().filter(review -> review.getReviewerName().equalsIgnoreCase(name))
//				.forEach(System.out::println)
				.map(MovieReview::toString)
		        .collect(Collectors.joining("\n"));
		if(result.isEmpty()) {
			throw new MovieReviewException("No reviews found for the reviewer "+name);
		}
		return result;
	}

	@Override
	public String displayReviewByMovieName(String name) throws MovieReviewException {
		// TODO Auto-generated method stub
		return map.values().stream().filter(review -> review.getMovieName().equalsIgnoreCase(name))
//				.forEach(System.out::println)
				.map(MovieReview::toString)
		        .collect(Collectors.joining("\n")); 
	}

	@Override
	public List<MovieReview> sortByRating() {
		
//	    List<MovieReview> sortedList = new ArrayList<>(map.values());
//
//	    Collections.sort(sortedList, new Comparator<MovieReview>() {
//	        @Override
//	        public int compare(MovieReview r1, MovieReview r2) {
//	            return Double.compare(r1.getRating(), r2.getRating()); // Use Integer.compare() if rating is an int
//	        }
//	    });
//	    return sortedList;
		
		return map.values()
				.stream()
				.sorted(Comparator.comparing(MovieReview::getRating))
				.toList();
	}

	@Override
	public Map<String, MovieReview> sortById() {
		// TODO Auto-generated method stub
		return new TreeMap<>(map);
	}

}
