package PRAC_OOP;

import java.util.ArrayList;

class movie{
	  private String tital;
	private String director;
	 private String actor;
	 private String reviews;
	 public movie(String tital, String director, String actor, String reviews) {
		super();
		this.tital = tital;
		this.director = director;
		this.actor = actor;
		this.reviews = reviews;
	 }
	 public movie() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 public String getTital() {
		 return tital;
	 }
	 public void setTital(String tital) {
		 this.tital = tital;
	 }
	 public String getDirector() {
		 return director;
	 }
	 public void setDirector(String director) {
		 this.director = director;
	 }
	 public String getActor() {
		 return actor;
	 }
	 public void setActor(String actor) {
		 this.actor = actor;
	 }
	 public String getReviews() {
		 return reviews;
	 }
	 public void setReviews(String reviews) {
		 this.reviews = reviews;
	 }
	 @Override
	 public String toString() {
		return "movie [tital=" + tital + ", director=" + director + ", actor=" + actor + ", reviews=" + reviews + "]";
	 }
	 
	 
	 
}
public class Movie14 {
	
       public static void main(String[] args) {
		ArrayList<movie> m=new ArrayList<movie>();
		m.add(new movie("a", "Aaaaaa", "xxxxx", "yyyyyy"));
		m.add(new movie("b", "ccc", "vvvv", "zzzzz"));
		m.get(1);
		m.remove(1);
		
	}
	
}
