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
public class UsersPageResponse {

    @JsonView(View.UserSummary.class)
    private final List<UserSummaryDto> content;

    @JsonView(View.ApiResponse.class)
    private final int number;

    @JsonView(View.ApiResponse.class)
    private final int size;

    @JsonView(View.ApiResponse.class)
    private final long totalElements;
}
