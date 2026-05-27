package btvn.it211_ss12_ex1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<?> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(book -> ResponseEntity.ok(book))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        if (!isValidBook(book)) {
            return ResponseEntity.badRequest().body("Du lieu sach khong hop le");
        }

        Book createdBook = bookService.createBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book book) {
        if (!isValidBook(book)) {
            return ResponseEntity.badRequest().body("Du lieu sach khong hop le");
        }

        return bookService.updateBook(id, book)
                .map(updatedBook -> ResponseEntity.ok(updatedBook))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    private boolean isValidBook(Book book) {
        return book != null
                && book.getTitle() != null
                && !book.getTitle().isBlank()
                && book.getAuthor() != null
                && !book.getAuthor().isBlank()
                && book.getPrice() != null
                && book.getPrice() >= 0;
    }
}