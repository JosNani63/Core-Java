package com.constructors;

public class Movie {
	
	String name;
	String hero;
	String director;
	String heroine;
	double budget;

	public Movie(Movie m) {
		this.name=m.name;
		this.hero=m.hero;
		this.heroine=m.heroine;
		this.director=m.director;
		this.budget=m.budget;
	}
	public Movie() {
		// TODO Auto-generated constructor stub
	}
	public static void main(String[] args) {
	Movie m = new Movie();
    m.name="Varanasi";
    m.hero="Mahesh Babu";
    m.heroine="Priyanka";
    m.director="SS Rajamouli";
    m.budget=50000.00;
    m.movieInfo();
   Movie m1 = new Movie(m);
    m1.movieInfo();

	}
void movieInfo() {
	System.out.println("Name of Movie : "+name);
	System.out.println("Name of Hero : "+hero);
	System.out.println("Name of Heroine : "+heroine);
	System.out.println("Name of Director : "+director);
	System.out.println("Name of Budget : "+budget);
	System.out.println("*********************************");
}
}
