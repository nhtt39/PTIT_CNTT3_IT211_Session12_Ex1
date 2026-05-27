package btvn.it211_ss12_ex1;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    public BookService() {
        books.add(new Book(currentId++, "Clean Code", "Robert C. Martin", 35.5));
        books.add(new Book(currentId++, "Effective Java", "Joshua Bloch", 42.0));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public Book createBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book newBook) {
        Optional<Book> optionalBook = getBookById(id);

        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setTitle(newBook.getTitle());
            book.setAuthor(newBook.getAuthor());
            book.setPrice(newBook.getPrice());
        }

        return optionalBook;
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}