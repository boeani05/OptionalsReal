package repo;

import model.Book;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class BookRepository {
    private final List<Book> books;

    public BookRepository(List<Book> books) {
        if (books == null) {
            throw new IllegalArgumentException("cannot be null!");
        } else {
            this.books = List.copyOf(books);
        }
    }

    public Optional<Book> findById(long id) {
        return findBook(book -> book.getId() == id);
    }

    public Optional<Book> findByTitle(String title) {
        if (title == null || title.isBlank()) {
            return Optional.empty();
        }

        return findBook(book -> book.getTitle().equals(title));
    }

    public Optional<Book> findBook(Predicate<Book> bookPredicate) {
        for (Book book : this.books) {
            if (bookPredicate.test(book)) {
                return Optional.of(book);
            }
        }
        return Optional.empty();
    }

    public List<Book> findAll() {
        return books;
    }
}
