import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if(books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("ID\tTitle\tAuthor\tIssued");
        for(Book b : books) {
            System.out.println(b.getId() + "\t" + b.getTitle() + "\t" + b.getAuthor() + "\t" + (b.isIssued() ? "Yes" : "No"));
        }
    }

    public void issueBook(int id) {
        for(Book b : books) {
            if(b.getId() == id) {
                if(!b.isIssued()) {
                    b.setIssued(true);
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book is already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void returnBook(int id) {
        for(Book b : books) {
            if(b.getId() == id) {
                if(b.isIssued()) {
                    b.setIssued(false);
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
        System.out.println("Book deleted successfully (if existed).");
    }
}
