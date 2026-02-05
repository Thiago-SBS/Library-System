import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
    private static final String AFFIRMATiVE_CONSTANT = "sim";
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Library library = new Library();

        Author author1 = new Author("Machado de Assis", LocalDate.of(1839,6,21));
        Author author2 = new Author("J. K. Rowling", LocalDate.of(1965, 7, 31));
        Author author3 = new Author("Clarice Lispector", LocalDate.of(1920, 12, 10));
        library.addAuthor(List.of(author1, author2, author3));

        Book book1 = new Book("Dom Casmurru", author1);
        Book book2 = new Book("Memórias Póstumas de Brás Cubas", author1);
        Book book3 = new Book("Harry Potter e a Pedra Filosofal", author2);
        Book book4 = new Book("Harry Potter e a Câmara Secreta", author2);
        Book book5 = new Book("A Hora da Estrela", author3);
        library.addBook(List.of(book1, book2, book3, book4, book5));

        String loanNewBook;

        System.out.println("\n--****************-- Biblioteca --****************--");
        System.out.println("Deseja ver a lista de livros disponíveis? (sim/não)");
        String response = input.next();

        if (!response.equalsIgnoreCase(AFFIRMATiVE_CONSTANT)) {
            System.out.println("Obrigado por vir a biblioteca. Até a próxima!");
            return;
        }

        do {
            System.out.println("\nLivros disponíveis:");
            library.listAvailableBooks();

            System.out.println("\nDigite o ID do livro desejado:");
            Long idChosenBook = input.nextLong();

            Book chosenBook = library.searchBookById(idChosenBook);

            if (chosenBook == null) {
                System.out.println("Livro invalido ou indisponível.");
                return;
            }

            System.out.println("Digite seu nome: ");
            String costumerName = input.next();

            library.addLoan(new Loan(chosenBook, costumerName));

            System.out.println("\nEmpréstimo realizado com sucesso!");
            System.out.println("Deseja pegar mais algum livro? (sim/não)");
            loanNewBook = input.next();

        } while (loanNewBook.equalsIgnoreCase(AFFIRMATiVE_CONSTANT));

        System.out.println("\nAproveite a leitura, até a próxima!");
    }
}
