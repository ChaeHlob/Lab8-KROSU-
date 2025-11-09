package com.example.lab8.service;

import com.example.lab8.model.User;
import com.example.lab8.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setName("John Doe");
        user.setEmail("john@example.com");
    }

    @Test
    void testGetAll() {
        when(repository.findAll()).thenReturn(List.of(user));

        List<User> users = userService.getAll();

        assertThat(users).isNotEmpty();
        assertThat(users.get(0).getName()).isEqualTo("John Doe");
        verify(repository, times(1)).findAll();
    }

    @Test
    void testGetById_Found() {
        when(repository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getEmail()).isEqualTo("john@example.com");
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testGetById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.getById(1L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("User not found with id 1");
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void testCreate() {
        when(repository.save(user)).thenReturn(user);

        User created = userService.create(user);

        assertThat(created).isNotNull();
        assertThat(created.getName()).isEqualTo("John Doe");
        verify(repository, times(1)).save(user);
    }

    @Test
    void testUpdate() {
        User updatedUser = new User();
        updatedUser.setName("Jane Doe");
        updatedUser.setEmail("jane@example.com");

        when(repository.findById(1L)).thenReturn(Optional.of(user));
        when(repository.save(any(User.class))).thenReturn(updatedUser);

        User result = userService.update(1L, updatedUser);

        assertThat(result.getName()).isEqualTo("Jane Doe");
        assertThat(result.getEmail()).isEqualTo("jane@example.com");
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(user);
    }

    @Test
    void testDelete() {
        when(repository.findById(1L)).thenReturn(Optional.of(user));
        doNothing().when(repository).delete(user);

        userService.delete(1L);

        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).delete(user);
    }
}
