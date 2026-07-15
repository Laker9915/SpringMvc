package ru.laker.entity.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookDto {

    private Long id;

    @NotBlank(message = "Название обязательно")
    private String title;

    @NotBlank(message = "Автор обязателен")
    private String author;

    @NotNull(message = "Год выпуска обязателен")
    @PositiveOrZero(message = "Год выпуска должен быть после 0 года н.э")
    private Integer publicationYear;
}
