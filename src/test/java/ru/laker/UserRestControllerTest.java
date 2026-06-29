package ru.laker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.laker.controller.UserRestController;
import ru.laker.entity.User;
import ru.laker.entity.dto.OrderDto;
import ru.laker.entity.dto.UserDetailsDto;
import ru.laker.entity.dto.UserSummaryDto;
import ru.laker.entity.enums.OrderStatus;
import ru.laker.service.UserService;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserRestController.class)
class UserRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UserService userService;

    private UUID testUserId;
    private UUID testOrderId;

    // Используем только DTO для мокинга сервиса
    private UserSummaryDto testUserSummaryDto;
    private UserDetailsDto testUserDetailsDto;

    @BeforeEach
    void setUp() {
        testUserId = UUID.randomUUID();
        testOrderId = UUID.randomUUID();

        // Моки данных для сервиса (DTO)
        testUserSummaryDto = new UserSummaryDto(testUserId, "testUser", "test@example.com");

        OrderDto orderDto = new OrderDto(testOrderId, "Laptop", new BigDecimal("1000.00"), OrderStatus.NEW);
        testUserDetailsDto = new UserDetailsDto(new UserSummaryDto(testUserId, "testUser", "test@example.com"), List.of(orderDto));
    }

    @Test
    void getAllUsers_ShouldReturnPageOfUsers_WithSummaryView() throws Exception {
        Page<UserSummaryDto> pageOfDtos = new PageImpl<>(List.of(testUserSummaryDto));
        when(userService.getAllUsers(0, 10)).thenReturn(pageOfDtos);

        mockMvc.perform(get("/api/v1/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].userId").value(testUserId.toString()))
                .andExpect(jsonPath("$.content[0].username").value("testUser"))
                .andExpect(jsonPath("$.content[0].email").value("test@example.com"))
                .andExpect(jsonPath("$.content[0].orders").doesNotExist());
    }

    @Test
    void getUserById_ShouldReturnUserWithOrders_WithDetailsView() throws Exception {
        when(userService.getUserById(testUserId)).thenReturn(testUserDetailsDto);

        mockMvc.perform(get("/api/v1/users/{id}", testUserId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.summary.userId").value(testUserId.toString()))
                .andExpect(jsonPath("$.summary.username").value("testUser"))
                .andExpect(jsonPath("$.summary.email").value("test@example.com"))
                .andExpect(jsonPath("$.orders").isArray())
                .andExpect(jsonPath("$.orders[0].orderId").value(testOrderId.toString()))
                .andExpect(jsonPath("$.orders[0].product").value("Laptop"));
    }

    // ИСПРАВЛЕНО: Удален дубликат метода

    @Test
    void createUser_ShouldCreateAndReturnNewUser() throws Exception {
        User newUser = new User(null, "new", "test@example.com", Collections.emptyList());

        // Мокаем возврат DTO от сервиса
        when(userService.saveUser(any(User.class))).thenReturn(testUserSummaryDto);

        String userJson = objectMapper.writeValueAsString(newUser);

        mockMvc.perform(post("/api/v1/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(userJson))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(testUserId.toString()))
                .andExpect(jsonPath("$.username").value("testUser"));
    }
}