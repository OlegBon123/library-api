package ua.chmnu.library.web;

import java.net.URI;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ua.chmnu.library.model.Book;
import ua.chmnu.library.service.BookService;

@RestController
@RequestMapping("/api")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of(
                "service", "library-api",
                "author", "Oleh Bondarenko",
                "java", System.getProperty("java.version"));
    }

    @GetMapping("/books")
    public List<Book> all() {
        return service.findAll();
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> one(@PathVariable long id) {
        return ResponseEntity.of(service.findById(id));
    }

    @PostMapping("/books")
    public ResponseEntity<Book> create(@Valid @RequestBody Book book) {
        Book saved = service.add(book);
        return ResponseEntity.created(URI.create("/api/books/" + saved.id())).body(saved);
    }

    @PostMapping("/books/{id}/borrow")
    public ResponseEntity<Book> borrow(@PathVariable long id) {
        return ResponseEntity.of(service.setAvailable(id, false));
    }

    @PostMapping("/books/{id}/return")
    public ResponseEntity<Book> giveBack(@PathVariable long id) {
        return ResponseEntity.of(service.setAvailable(id, true));
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
