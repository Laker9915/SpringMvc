package ru.laker.mapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;
import ru.laker.entity.User;
import ru.laker.entity.dto.OrderDto;
import ru.laker.entity.dto.UserDetailsDto;
import ru.laker.entity.dto.UserSummaryDto;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserMapper {

    private final OrderMapper orderMapper;

    public UserSummaryDto toSummaryDto(User user) {
        if (user == null) {
            return null;
        }

        return new UserSummaryDto(
                user.getUserId(),
                user.getUsername(),
                user.getEmail()
        );
    }

    public UserDetailsDto toDetailsDto(User user) {
        if (user == null) {
            return null;
        }

        UserSummaryDto summary = toSummaryDto(user);

        List<OrderDto> orders = null;
        if (user.getOrders() != null) {
            orders = user.getOrders().stream()
                    .map(orderMapper::toDto)
                    .collect(Collectors.toList());
        }

        return new UserDetailsDto(summary, orders);
    }

    public Page<UserSummaryDto> toDtosPage(Page<User> page) {
        if (page == null) {
            return null;
        }

        List<UserSummaryDto> dtos = page.getContent()
                .stream()
                .map(this::toSummaryDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, page.getPageable(), page.getTotalElements());
    }

    public User toEntity(UserDetailsDto dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setUserId(dto.getSummary().getUserId());
        user.setUsername(dto.getSummary().getUsername());
        user.setEmail(dto.getSummary().getEmail());

        return user;
    }
}
