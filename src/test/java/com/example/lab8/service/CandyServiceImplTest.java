package com.example.lab8.service;

import com.example.lab8.exception.ResourceNotFoundException;
import com.example.lab8.model.Candy;
import com.example.lab8.repository.CandyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandyServiceImplTest {

    @Mock
    private CandyRepository repository;

    @InjectMocks
    private CandyServiceImpl service;

    @Test
    void testGetAll() {
        when(repository.findAll()).thenReturn(List.of(
                new Candy("Roshen Choco", 25.0, true)
        ));
        List<Candy> candies = service.getAll();
        assertThat(candies).isNotEmpty();
    }

    @Test
    void testGetById_Success() {
        Candy candy = new Candy("Roshen Jelly", 15.0, true);
        candy.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(candy));

        Candy result = service.getById(1L);
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Roshen Jelly");
    }

    @Test
    void testGetById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Candy not found with id 1");
    }

    @Test
    void testSave() {
        Candy candy = new Candy("Roshen Bar", 20.0, true);
        when(repository.save(candy)).thenReturn(candy);

        Candy result = service.save(candy);
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Roshen Bar");
    }

    @Test
    void testUpdate() {
        Candy existing = new Candy("Roshen Old", 10.0, true);
        existing.setId(1L);

        Candy updated = new Candy("Roshen New", 12.0, false);

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Candy result = service.update(1L, updated);
        assertThat(result.getName()).isEqualTo("Roshen New");
        assertThat(result.getPrice()).isEqualTo(12.0);
        assertThat(result.getAvailable()).isFalse();
    }

    @Test
    void testDelete() {
        Candy candy = new Candy("Roshen Delete", 5.0, true);
        candy.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(candy));
        doNothing().when(repository).delete(candy);

        service.delete(1L);
        verify(repository, times(1)).delete(candy);
    }
}
