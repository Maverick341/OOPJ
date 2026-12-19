package com.movies.core;

public enum Genre {
	ACTION(10), COMEDY(5), DRAMA(15), THRILLER(10), ROMANCE(10), HORROR(10), SCI_FI(15), DOCUMENTARY(20);
	
	private final int minCommentLength;

	private Genre(int minCommentLength) {
		this.minCommentLength = minCommentLength;
	}
	
	public int getMinCommentLength() {
		return minCommentLength;
	}
	
	@Override
    public String toString() {
        return name() + " (Min comment length: "
                + minCommentLength + ")";
    }
}
