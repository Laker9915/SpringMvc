package ru.laker.mapper;

import org.springframework.jdbc.core.RowMapper;
import ru.laker.entity.Book;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Year;

public class BookRowMapper implements RowMapper<Book> {
    @Override
    public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Book(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("author"),
                Year.of(rs.getInt("publication_year"))
        );
    }
}
