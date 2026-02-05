import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

public class Loan {

    private static final AtomicLong loanGlobalCounter = new AtomicLong(1);


    private Long id;
    private Book book;
    private String customerName;
    private LocalDate loanDate;
    private LocalDate returnDate;

    public Loan(Book book, String customerName) {

        book.setUnavailable();
        this.id = loanGlobalCounter.getAndIncrement();
        this.book = book;
        this.customerName = customerName;
        this.loanDate = LocalDate.now();
        this.returnDate = null;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDate loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
