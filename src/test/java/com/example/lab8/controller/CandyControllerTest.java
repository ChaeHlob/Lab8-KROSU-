package com.example.lab8.controller;

import com.example.lab8.model.Candy;
import com.example.lab8.service.CandyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class CandyControllerTest {

    @Mock
    private CandyService candyService;

    @InjectMocks
    private CandyController candyController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {
        Candy candy = new Candy("Roshen Choco", 25.0, true);
        when(candyService.getAll()).thenReturn(List.of(candy));

        List<Candy> candies = candyController.getAll();

        assertThat(candies).isNotEmpty();
        assertThat(candies.get(0).getName()).isEqualTo("Roshen Choco");
        verify(candyService, times(1)).getAll();
    }

    @Test
    void testGetById() {
        Candy candy = new Candy("Roshen Choco", 25.0, true);
        when(candyService.getById(1L)).thenReturn(candy);

        Candy result = candyController.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Roshen Choco");
        verify(candyService, times(1)).getById(1L);
    }

    @Test
    void testCreate() {
        Candy candy = new Candy("Roshen Choco", 25.0, true);
        when(candyService.save(candy)).thenReturn(candy);

        Candy result = candyController.create(candy);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Roshen Choco");
        verify(candyService, times(1)).save(candy);
    }

    @Test
    void testUpdate() {
        Candy candy = new Candy("Roshen Bar", 30.0, true);
        Candy updatedCandy = new Candy("Roshen Bar", 30.0, true);

        when(candyService.update(1L, candy)).thenReturn(updatedCandy);

        Candy result = candyController.update(1L, candy);

        assertThat(result).isNotNull();
        assertThat(result.getPrice()).isEqualTo(30.0);
        verify(candyService, times(1)).update(1L, candy);
    }

    @Test
    void testDelete() {
        doNothing().when(candyService).delete(1L);

        candyController.delete(1L);

        verify(candyService, times(1)).delete(1L);
    }
}
