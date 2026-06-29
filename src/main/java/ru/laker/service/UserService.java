package ru.laker.service;

import org.springframework.data.domain.Page;
import ru.laker.entity.User;
import ru.laker.entity.dto.UserDetailsDto;
import ru.laker.entity.dto.UserSummaryDto;

import java.util.UUID;

public interface UserService {


    Page<UserSummaryDto> getAllUsers(Integer page, Integer limit);

    UserDetailsDto getUserById(UUID id);

    UserSummaryDto saveUser(User user);

    UserSummaryDto updateUserById(UUID id, User user);

    void deleteUserById(UUID id);
}
