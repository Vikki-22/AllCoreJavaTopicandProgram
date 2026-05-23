package PRAC_OOP;

class Books {
    String[] books = new String[10];
    int i = 0;

    // Add Book
    void addBook(String s) {
        if (i < books.length) {
            books[i] = s;
            i++;
            System.out.println("Book Added...!");
        } else {
            System.out.println("Library Full");
        }
    }

    // Remove Book
    void removeBook(String s) {
        boolean found = false;

        for (int n = 0; n < i; n++) {
            if (books[n].equals(s)) {
                found = true;

                // Shift logic
                for (int j = n; j < i - 1; j++) {
                    books[j] = books[j + 1];
                }

                books[i - 1] = null;
                i--;

                System.out.println("Book Removed...!");
                break;
            }
        }

        if (!found) {
            System.out.println("Book not found");
        }
    }

    // Display
    public void display() {
        System.out.println("Books List:");
        for (int m = 0; m < i; m++) {
            System.out.println(books[m]);
        }
    }
}

public class library {
    public static void main(String args[]) {
        Books ob = new Books();

        ob.addBook("Java");
        ob.addBook("Python");
        ob.addBook("C++");

        ob.display();

        ob.removeBook("Python");

        ob.display();
    }
}