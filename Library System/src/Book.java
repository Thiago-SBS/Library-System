import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

public class Book {

    private static final AtomicLong bookGlobalCounter = new AtomicLong(1);

    private Long id;
    private String title;
    private Author author;
    private boolean available;
    private LocalDate registrationDate;
    private LocalDate updateDate;

    public Book(String title, Author author) {

        this.id = bookGlobalCounter.getAndIncrement();
        this.title = title;
        this.author = author;
        this.available = true;
        this.registrationDate = LocalDate.now();
        this.updateDate = LocalDate.now();
    }

    public void setUnavailable() {
        this.available = false;
        this.updateDate = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }
}
