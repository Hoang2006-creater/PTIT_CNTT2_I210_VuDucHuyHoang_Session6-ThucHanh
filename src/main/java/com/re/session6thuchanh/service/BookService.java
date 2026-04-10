package com.re.session6thuchanh.service;

import com.re.session6thuchanh.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    public List<Book> listAllBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Tý Quậy", "Tô hoài", 200000));
        books.add(new Book(2, "Dế mèn", "Tố Hữu", 100000));
        books.add(new Book(3, "Chị Dậu", "Nam Cao ", 300000));
        books.add(new Book(4, "Ông lão", "Nam Cao", 300000));
        return books;
    }

}