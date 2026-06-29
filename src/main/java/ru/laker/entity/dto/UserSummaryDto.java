package ru.laker.entity.dto;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.laker.view.View;

import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserSummaryDto {

    @JsonView(View.UserSummary.class)
    private UUID userId;

    @JsonView(View.UserSummary.class)
    @NotBlank(message = "Имя не может быть пустым")
    private String username;

    @JsonView(View.UserSummary.class)
    @Email(message = "Неправильный формат email")
    @NotBlank(message = "Email не может быть пустым")
    private String email;
}
