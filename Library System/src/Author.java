import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

public class Author {

    private static final AtomicLong authorGlobalCounter = new AtomicLong(1);

    private Long id;
    private String name;
    private LocalDate birthday;

    public Author(String name, LocalDate birthday) {

        this.id = authorGlobalCounter.getAndIncrement();
        this.name = name;
        this.birthday = birthday;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }
}
