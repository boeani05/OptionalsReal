package model;

import java.util.Optional;

public class Book {
    private final long id;
    private final String title;
    private final String subtitle;
    private final int pages;

    public Book(long id, String title, String subtitle, int pages) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.pages = pages;
    }

    public Optional<String> getSubtitle() {
        return Optional.ofNullable(subtitle);
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }
}
