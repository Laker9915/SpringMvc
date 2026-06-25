package ru.laker.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.laker.entity.User;
import ru.laker.entity.dto.UserDetailsDto;
import ru.laker.entity.dto.UserSummaryDto;
import ru.laker.mapper.UserMapper;
import ru.laker.repository.UserRepository;
import ru.laker.service.UserService;
import ru.laker.util.exception.UserNotFoundException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    @Override
    public Page<UserSummaryDto> getAllUsers(Integer page, Integer limit) {
        Pageable pageable = PageRequest.of(page, limit, Sort.by(Sort.Direction.ASC, "username"));

        return userMapper.toDtosPage(userRepository.findAll(pageable));
    }

    @Transactional(readOnly = true)
    @Override
    public UserDetailsDto getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found for uuid: " + id));
        return userMapper.toDetailsDto(user);
    }

    @Transactional
    @Override
    public UserSummaryDto saveUser(User user) {
        User savedUser = userRepository.save(user);
        return userMapper.toSummaryDto(savedUser);
    }

    @Transactional
    @Override
    public UserSummaryDto updateUserById(UUID id, User user) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found for uuid: " + id);
        }
        user.setUserId(id);
        User updatedUser = userRepository.save(user);
        return userMapper.toSummaryDto(updatedUser);
    }

    @Transactional
    @Override
    public void deleteUserById(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found for uuid: " + id);
        }
        userRepository.deleteById(id);
    }
}
