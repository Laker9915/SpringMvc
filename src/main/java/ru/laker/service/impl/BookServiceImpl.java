package ru.laker.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.laker.entity.dto.BookDto;
import ru.laker.mapper.BookMapper;
import ru.laker.repository.BookRepository;
import ru.laker.service.BookService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper mapper;

    @Override
    public List<BookDto> getAllBooks() {
        return mapper.toListBookDto(bookRepository.findAllBooks());
    }

    @Override
    public BookDto getBookById(Long id) {
        return mapper.toDto(bookRepository.findBookById(id));
    }

    @Override
    @Transactional
    public BookDto createBook(BookDto dto) {
        return mapper.toDto(bookRepository.createBook(dto));
    }

    @Override
    @Transactional
    public BookDto updateBook(Long id, BookDto dto) {
        bookRepository.updateBook(id, dto);

        return mapper.toDto(bookRepository.findBookById(id));
    }

    @Override
    @Transactional
    public void deleteBookById(Long id) {
        bookRepository.deleteBook(id);
    }
}
