package PRAC_OOP;

import java.util.ArrayList;

class books {
    String title;
    String author;
    String isbn;

    books(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String toString() {
        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn;
        
    }
}

public class Book {
	public static void main(String[] args) {
		
		ArrayList<books> ls=new ArrayList<books>();
		 ls.add(new books("Java", "James", "AA"));
		 ls.add(new books("Python", "Redo", "AB"));
		 ls.add(new books("Java", "James", "AA"));
		 ls.add(new books("Python", "Redo", "AB"));
		 
		 System.out.println(ls);
		 ls.removeLast();
		 for(books s:ls) 
		 {
			 System.out.println(s);
		 }
		 
		
	}

}
