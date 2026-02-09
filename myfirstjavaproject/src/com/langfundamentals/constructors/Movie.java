package com.langfundamentals.constructors;

//Copy Constructor
public class Movie {

	String name;
	String director;
	double budget;
	String hero;
	String heroine;

	public Movie() {
		System.out.println("No arg constructor called !");
	}

	Movie(String director, double budget) {
		System.out.println("two arg constructor director and Budget called");
		this.director = director;
		this.budget = budget;

	}

	Movie(String hero, Movie mv) {
		this.hero = hero;
		this.director = mv.director;
		this.budget = mv.budget;

	}

	Movie(String name, String heroine, Movie mo) {
		this.hero = mo.hero;
		this.director = mo.director;
		this.budget = mo.budget;
		this.name = name;
		this.heroine = heroine;

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Movie m1 = new Movie();
		m1.show();

		Movie m2 = new Movie("Sujith", 2500000000.00);
		m2.show();

		Movie m3 = new Movie("Power Star Pawan Kalyan", m2);
		m3.show();

		Movie m4 = new Movie("OG", "Priyanka Mohan", m3);
		m4.show();

	}

	void show() {
		System.out.println("---------------------------------");
		System.out.println("Name of The Movie : " + name);
		System.out.println("Director of the Movie : " + director);
		System.out.println("Budget of the MOvie : " + budget);
		System.out.println("Hero of the Movie : " + hero);
		System.out.println("Heroine of the Movie : " + heroine);

	}

}
