package ru.laker.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import ru.laker.entity.Book;
import ru.laker.entity.dto.BookDto;

import java.time.Year;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface BookMapper {

    @Mapping(target = "publicationYear", expression = "java(integerToYear(bookDto.getPublicationYear()))")
    Book toEntity(BookDto bookDto);

    @Mapping(target = "publicationYear", expression = "java(yearToInteger(book.getPublicationYear()))")
    BookDto toDto(Book book);

    List<BookDto> toListBookDto(List<Book> bookList);

    default Year integerToYear(final Integer yearInt) {
        return (yearInt != null) ? Year.of(yearInt) : null;
    }

    default Integer yearToInteger(final Year yearObj) {
        return (yearObj != null) ? yearObj.getValue() : null;
    }
}
