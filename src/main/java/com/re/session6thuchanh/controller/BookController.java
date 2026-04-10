package com.re.session6thuchanh.controller;

import com.re.session6thuchanh.model.Book;
import com.re.session6thuchanh.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/thuchanh")
@Controller
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping("/book")
    public String showDishList(Model model) {
        List<Book> books = bookService.listAllBooks();
        model.addAttribute("books", books);
        return "book-list";
    }


}