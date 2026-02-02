package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {
    
    @Autowired
    private BookService bookService;
    
    // Trang chủ
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
    // Hiển thị danh sách sách
    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "book";
    }
    
    // Hiển thị form thêm sách
    @GetMapping("/books/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "addbook";
    }
    
    // Xử lý thêm sách
    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }
    
    // Hiển thị form cập nhật sách
    @GetMapping("/books/update/{id}")
    public String showUpdateForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "Updatebook";
    }
    
    // Xử lý cập nhật sách
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable int id, @ModelAttribute Book book) {
        bookService.updateBook(id, book);
        return "redirect:/books";
    }
    
    // Hiển thị form xóa sách
    @GetMapping("/books/delete/{id}")
    public String showDeleteForm(@PathVariable int id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "detelebook";
    }
    
    // Xử lý xóa sách
    @PostMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        System.out.println("Đang xóa sách có ID: " + id);
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
