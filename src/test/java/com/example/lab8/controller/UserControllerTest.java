package com.example.lab8.controller;

import com.example.lab8.model.User;
import com.example.lab8.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john@example.com");
        when(userService.getAll()).thenReturn(List.of(user));

        List<User> users = userController.getAll();

        assertThat(users).isNotEmpty();
        assertThat(users.get(0).getName()).isEqualTo("John Doe");
        verify(userService, times(1)).getAll();
    }

    @Test
    void testGetById() {
        User user = new User();
        user.setName("John Doe");
        user.setEmail("john@example.com");
        when(userService.getById(1L)).thenReturn(user);

        User result = userController.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("John Doe");
        verify(userService, times(1)).getById(1L);
    }

    @Test
    void testCreate() {
        User user = new User();
        user.setName("Jane Doe");
        user.setEmail("jane@example.com");
        when(userService.create(user)).thenReturn(user);

        User result = userController.create(user);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("jane@example.com");
        verify(userService, times(1)).create(user);
    }

    @Test
    void testUpdate() {
        User user = new User();
        user.setName("Jane Updated");
        user.setEmail("jane_updated@example.com");

        when(userService.update(1L, user)).thenReturn(user);

        User result = userController.update(1L, user);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Jane Updated");
        verify(userService, times(1)).update(1L, user);
    }

    @Test
    void testDelete() {
        doNothing().when(userService).delete(1L);

        userController.delete(1L);

        verify(userService, times(1)).delete(1L);
    }
}
