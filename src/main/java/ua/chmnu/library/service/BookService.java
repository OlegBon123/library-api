package ua.chmnu.library.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import ua.chmnu.library.model.Book;

/** Зберігання книг у пам'яті: для демонстрації CI/CD база даних не потрібна. */
@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public BookService() {
        add(new Book(null, "Кобзар", "Тарас Шевченко", 1840, true));
        add(new Book(null, "Clean Code", "Robert C. Martin", 2008, true));
        add(new Book(null, "Docker Deep Dive", "Nigel Poulton", 2023, false));
    }

    public List<Book> findAll() {
        List<Book> result = new ArrayList<>(books.values());
        result.sort((a, b) -> Long.compare(a.id(), b.id()));
        return result;
    }

    public Optional<Book> findById(long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book add(Book book) {
        Book saved = book.withId(sequence.incrementAndGet());
        books.put(saved.id(), saved);
        return saved;
    }

    public Optional<Book> setAvailable(long id, boolean available) {
        return Optional.ofNullable(books.computeIfPresent(id, (k, b) -> b.withAvailable(available)));
    }

    public boolean delete(long id) {
        return books.remove(id) != null;
    }
}
