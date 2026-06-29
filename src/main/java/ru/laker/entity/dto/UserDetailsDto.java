package ru.laker.entity.dto;

import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.laker.view.View;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserDetailsDto {

    @JsonView(View.UserDetails.class)
    private UserSummaryDto summary;

    @JsonView(View.UserDetails.class)
    private List<OrderDto> orders;
}
