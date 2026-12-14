package ua.chmnu.library;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import ua.chmnu.library.model.Book;
import ua.chmnu.library.service.BookService;

class BookServiceTest {

    @Test
    void containsInitialBooks() {
        assertThat(new BookService().findAll()).hasSize(4);
    }

    @Test
    void addAssignsIdAndBorrowChangesAvailability() {
        BookService service = new BookService();
        Book saved = service.add(new Book(null, "Kubernetes in Action", "Marko Luksa", 2017, true));

        assertThat(saved.id()).isEqualTo(4L);
        assertThat(service.setAvailable(4L, false)).hasValueSatisfying(b -> assertThat(b.available()).isFalse());
    }
}
