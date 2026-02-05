import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Author> authors = new ArrayList<>();
    private List<Loan> loan = new ArrayList<>();

    public void addAuthor(List<Author> args) {
        authors.addAll(args);
    }

    public void addBook(List<Book> args) {
        books.addAll(args);
    }

    public void addLoan(Loan args) {
        loan.add(args);
    }

    public void listAvailableBooks() {
        books.stream().filter(Book::isAvailable)
                .forEach(book -> System.out.printf("%2d   %s\n", book.getId(), book.getTitle()));
    }

    public Book searchBookById(Long id) {
       for (Book book : books) {
        if (book.getId() == id && book.isAvailable()) return book;
        }
       return null;
    }
}
