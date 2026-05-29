package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.example.demo.controller.HelloWorldController;
import com.example.demo.service.HellowWorldService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class HelloWorldControllerTest {

  @InjectMocks
  private HelloWorldController helloWorldController;

  @Mock
  private HellowWorldService hellowWorldService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testGetMessage() {

    // Arrange
    String name = "John";
    String expectedMessage = "Hello John";

    when(hellowWorldService.getMessage(name))
        .thenReturn(expectedMessage);

    // Act
    String actualMessage = helloWorldController.getMessage(name);

    // Assert
    assertEquals(expectedMessage, actualMessage);
  }
}

