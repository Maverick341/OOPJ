package com.movies.ui;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

import com.movies.core.Genre;
import com.movies.core.MovieReview;
import com.movies.custom_exceptions.MovieReviewException;
import com.movies.service.MovieReviewService;
import com.movies.service.MovieReviewServiceImpl;

public class MovieReviewTest {

	public static void main(String[] args) {
		MovieReviewService reviewService = new MovieReviewServiceImpl();
		try (Scanner sc = new Scanner(System.in)) {
			int choice = -1;
			do {
				System.out.println("\n===== MOVIE REVIEW SERVICE =====");
				System.out.println("1. Add New Review");
				System.out.println("2. View Reviews By Movie");
				System.out.println("3. Update Review Rating");
				System.out.println("4. Delete Review");
				System.out.println("5. View Reviews By Reviewer");
				System.out.println("6. Sort Reviews By Rating");
				System.out.println("7. Sort Reviews By ID");
				System.out.println("8. Display All Reviews");
				System.out.println("0. Exit");

				try {
					System.out.println("\nEnter your choice: ");
					choice = Integer.parseInt(sc.nextLine().trim());
					switch (choice) {
					case 1:
						System.out.print("Enter Review ID: ");
						String id = sc.nextLine().trim();

						System.out.print("Enter Movie Name: ");
						String movie = sc.nextLine();

						System.out.println("Available Genres: " + Arrays.toString(Genre.values()));

						System.out.print("Enter Genre: ");
						String genre = sc.nextLine().trim();

						System.out.print("Enter Reviewer Name: ");
						String reviewer = sc.nextLine();

						System.out.print("Enter Rating: ");
						Double rating = Double.parseDouble(sc.nextLine().trim());

						System.out.print("Enter Review Date (yyyy-MM-dd): ");
						LocalDate date = LocalDate.parse(sc.nextLine().trim());

						System.out.print("Enter Comments: ");
						String comments = sc.nextLine();

						System.out.println(
								reviewService.addMovieReview(id, movie, genre, reviewer, date, rating, comments));
						break;
					case 2:
						System.out.print("Enter Movie Name: ");
						String movieName = sc.nextLine();

						System.out.println(reviewService.displayReviewByMovieName(movieName));
						break;
					case 3:
						System.out.print("Enter Review ID: ");
						String updateId = sc.nextLine().trim();

						System.out.print("Enter New Rating: ");
						double newRating = Double.parseDouble(sc.nextLine().trim());

						System.out.println(reviewService.updateByMovieReview(updateId, newRating));

						break;
					case 4:
						System.out.print("Enter Review ID: ");
						String deleteId = sc.nextLine().trim();
						System.out.println(reviewService.deleteById(deleteId));

						break;
					case 5:
						System.out.print("Enter Reviewer Name: ");
						String reviewerName = sc.nextLine();

						System.out.println(reviewService.displayReviewByReviewerName(reviewerName));

						break;
					case 6:
						reviewService.sortByRating().forEach(System.out::println);
						break;
					case 7:
						reviewService.sortById().values().forEach(System.out::println);
						break;
					case 8:
						reviewService.displayAllReview();
						break;

					case 0:
						System.out.println("Thank you for using Movie Review Service!");
						break;

					default:
						System.out.println("Invalid menu choice!");
					}
				} catch (MovieReviewException e) {
					System.out.println("Error: " + e.getMessage());
				} catch (NumberFormatException e) {

					System.out.println("Error: Please enter a valid number.");

				} catch (java.time.format.DateTimeParseException e) {

					System.out.println("Error: Invalid date. Use yyyy-MM-dd format.");

				} catch (IllegalArgumentException e) {

					System.out.println("Error: Invalid genre or input.");

				}
			} while (choice != 0);
		}
	}

}
