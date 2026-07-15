package ru.laker.service;

import ru.laker.entity.dto.BookDto;

import java.util.List;

public interface BookService {

    List<BookDto> getAllBooks();

    BookDto getBookById(Long id);

    BookDto createBook(BookDto dto);

    BookDto updateBook(Long id, BookDto dto);

    void deleteBookById(Long id);
}
