package ru.laker.entity.dto;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.laker.entity.enums.OrderStatus;
import ru.laker.view.View;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class OrderDto {

    @JsonView(View.UserDetails.class)
    private UUID orderId;

    @NotBlank(message = "Название товара не может быть пустым")
    @JsonView(View.UserDetails.class)
    private String product;

    @NotNull(message = "Сумма должна быть указана")
    @Positive(message = "Сумма не может быть меньше 0")
    @JsonView(View.UserDetails.class)
    private BigDecimal amount;

    @NotNull(message = "Статус не может быть пустым")
    @JsonView(View.UserDetails.class)
    private OrderStatus status;
}