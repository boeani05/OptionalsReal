package service;

import model.Book;
import repo.BookRepository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        if (repo == null) {
            throw new IllegalArgumentException("cannot be null!");
        } else {
            this.repo = repo;
        }
    }

    public Optional<Book> findById(long id) {
        return repo.findById(id);
    }

    public Optional<Book> findByTitle(String title) {
        if (title == null || title.isBlank()) {
            return Optional.empty();
        }

        title = title.trim().toLowerCase();

        return repo.findByTitle(title);
    }

    public Optional<Book> findByTitleWithMinPages(String title, int minPages) {
        if (title == null || title.isBlank()) {
            return Optional.empty();
        }

        title = title.trim().toLowerCase();

        String finalTitle = title;
        Predicate<Book> bookPredicate = book -> Objects.requireNonNullElse(book.getTitle(), "").toLowerCase().equals(finalTitle) && book.getPages() >= minPages;

        return repo.findBook(bookPredicate);
    }

    public List<String> searchLines(String query, int minPages) {
        if (query == null) {
            query = "";
        }

        query = query.trim().toLowerCase();

        String finalQuery = query;

        return repo.findAll().stream()
                .filter(book -> Objects.requireNonNullElse(book.getTitle(), "").toLowerCase().contains(finalQuery))
                .filter(book -> book.getPages() >= minPages)
                .map(book -> book.getTitle() + book.getSubtitle().map(s -> " - " + s).orElse(""))
                .toList();
    }
}