class LibraryBook {
    String title;
    String author;
    double price;
    boolean available = true;

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book not available.");
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
    }

    public static void main(String[] args) {
        LibraryBook b = new LibraryBook();

        b.title = "Java Basics";
        b.author = "James";
        b.price = 400;

        b.display();
        b.borrowBook();
        b.display();
    }
}