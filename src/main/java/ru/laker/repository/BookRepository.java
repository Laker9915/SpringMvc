package ru.laker.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.laker.entity.Book;
import ru.laker.entity.dto.BookDto;
import ru.laker.mapper.BookMapper;
import ru.laker.mapper.BookRowMapper;
import ru.laker.util.exception.BookNotFoundException;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;
    private final BookMapper mapper;

    public List<Book> findAllBooks() {
        return jdbcTemplate.query("SELECT * FROM books", new BookRowMapper());
    }

    public Book findBookById(Long id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        Book book;

        try {
            book = jdbcTemplate.queryForObject(sql, new BookRowMapper(), id);
        } catch (EmptyResultDataAccessException exception) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    public Book createBook(BookDto dto) {
        String sql = "INSERT INTO books (title, author, publication_year) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, dto.getTitle());
            ps.setString(2, dto.getAuthor());
            ps.setObject(3, dto.getPublicationYear(), java.sql.Types.INTEGER);


            return ps;
        }, keyHolder);

        dto.setId((Long) keyHolder.getKeyList().get(0).get("id"));
        return mapper.toEntity(dto);
    }

    public void updateBook(Long id, BookDto dto) {
        String sql = "UPDATE books SET title = ?, author = ?, publication_year = ? WHERE id = ?";

        int rows = jdbcTemplate.update(sql, dto.getTitle(), dto.getAuthor(), dto.getPublicationYear(), id);

        if (rows == 0) {
            throw new BookNotFoundException(id);
        }
    }

    public void deleteBook(Long id) {
        String sql = "DELETE FROM books WHERE id = ?";

        int rows = jdbcTemplate.update(sql, id);

        if (rows == 0) {
            throw new BookNotFoundException(id);
        }
    }
}
