import model.Book;
import repo.BookRepository;
import service.BookService;

import java.util.ArrayList;
import java.util.List;

public class Main {


    public static void main(String[] args) {
        Book percJ = new Book(12345, "Percy Jackson", "The Cyclops", 200);
        Book harryP = new Book(67890, "Harry Potter", "The Prisoner of Azkaban", 250);
        Book lotr = new Book(101112, "The Lord of the Rings", "The Fellowship of the Ring", 350);

        List<Book> books = new ArrayList<>();

        books.add(percJ);
        books.add(harryP);
        books.add(lotr);
        BookService service = new BookService(new BookRepository(books));

        System.out.println(service.findById(101112));
    }
}
