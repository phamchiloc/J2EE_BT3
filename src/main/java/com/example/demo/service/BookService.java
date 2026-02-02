package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Book;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();

    public BookService() {
        // Khởi tạo dữ liệu mẫu
        books.add(new Book(1, "Java Programming", "John Smith"));
        books.add(new Book(2, "Spring Boot Guide", "Jane Doe"));
        books.add(new Book(3, "Database Design", "Bob Johnson"));
    }

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Lấy sách theo id
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Thêm sách mới
    public void addBook(Book book) {
        books.add(book);
    }

    // Cập nhật thông tin sách
    public void updateBook(int id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    // Xóa sách theo id
    public void deleteBook(int id) {
        System.out.println("Service: Xóa sách ID = " + id);
        System.out.println("Số sách trước khi xóa: " + books.size());
        books.removeIf(book -> book.getId() == id);
        System.out.println("Số sách sau khi xóa: " + books.size());
    }
}
