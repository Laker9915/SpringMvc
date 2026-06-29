package ru.laker.controller;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.laker.entity.User;
import ru.laker.entity.dto.UserDetailsDto;
import ru.laker.entity.dto.UserSummaryDto;
import ru.laker.entity.dto.UsersPageResponse;
import ru.laker.service.UserService;
import ru.laker.view.View;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserRestController {

    private final UserService userService;

    @GetMapping(produces = "application/json")
    @JsonView(View.UserSummary.class)
    public ResponseEntity<UsersPageResponse> getAllUsers(@RequestParam(required = false, defaultValue = "0") final Integer page,
                                                         @RequestParam(required = false, defaultValue = "10") final Integer limit) {
        Page<UserSummaryDto> pageDto = userService.getAllUsers(page, limit);
        UsersPageResponse response = new UsersPageResponse(
                pageDto.getContent(),
                pageDto.getNumber(),
                pageDto.getSize(),
                pageDto.getTotalElements()
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    @JsonView(View.UserDetails.class)
    public ResponseEntity<UserDetailsDto> getUserById(@PathVariable UUID id) {
        return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
    }

    @PostMapping(produces = "application/json")
    @JsonView(View.UserSummary.class)
    public ResponseEntity<UserSummaryDto> createUser(@Valid @RequestBody User user) {
        return new ResponseEntity<>(userService.saveUser(user), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", produces = "application/json")
    @JsonView(View.UserSummary.class)
    public ResponseEntity<UserSummaryDto> updateUser(@PathVariable UUID id, @Valid @RequestBody User user) {
        return new ResponseEntity<>(userService.updateUserById(id, user), HttpStatus.OK);
    }

    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable UUID id) {
        userService.deleteUserById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
