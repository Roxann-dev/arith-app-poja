package school.hei.arith.endpoint.rest.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import school.hei.arith.endpoint.rest.exception.BadRequestException;
import school.hei.arith.endpoint.rest.service.ArithService;
import school.hei.arith.endpoint.rest.validator.ArithValidator;

@ExtendWith(MockitoExtension.class)
public class ArithControllerTest {

  @Mock private ArithService arithService;

  @Mock private ArithValidator arithValidator;

  @InjectMocks private ArithController arithController;

  // addition
  @Test
  void addShouldReturnCorrectResult() {
    BigDecimal a = new BigDecimal("2");
    BigDecimal b = new BigDecimal("3");
    when(arithService.add(a, b)).thenReturn(new BigDecimal("5"));

    ResponseEntity<BigDecimal> response = arithController.add(a, b);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(new BigDecimal("5"), response.getBody());
  }

  @Test
  void addShouldThrowWhenNegativeParams() {
    BigDecimal a = new BigDecimal("-1");
    BigDecimal b = new BigDecimal("3");
    doThrow(new BadRequestException("a and b must be positive"))
        .when(arithValidator)
        .validate(a, b);

    assertThrows(BadRequestException.class, () -> arithController.add(a, b));
  }

  // soustraction
  @Test
  void subtractShouldReturnCorrectResult() {
    BigDecimal a = new BigDecimal("5");
    BigDecimal b = new BigDecimal("3");
    when(arithService.subtract(a, b)).thenReturn(new BigDecimal("2"));

    ResponseEntity<BigDecimal> response = arithController.subtract(a, b);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(new BigDecimal("2"), response.getBody());
  }

  @Test
  void subtractShouldThrowWhenNegativeParams() {
    BigDecimal a = new BigDecimal("5");
    BigDecimal b = new BigDecimal("-3");
    doThrow(new BadRequestException("a and b must be positive"))
        .when(arithValidator)
        .validate(a, b);

    assertThrows(BadRequestException.class, () -> arithController.subtract(a, b));
  }

  // multiplication
  @Test
  void multiplyShouldReturnCorrectResult() {
    BigDecimal a = new BigDecimal("4");
    BigDecimal b = new BigDecimal("3");
    when(arithService.multiply(a, b)).thenReturn(new BigDecimal("12"));

    ResponseEntity<BigDecimal> response = arithController.multiply(a, b);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(new BigDecimal("12"), response.getBody());
  }

  @Test
  void multiplyShouldThrowWhenNegativeParams() {
    BigDecimal a = new BigDecimal("-4");
    BigDecimal b = new BigDecimal("3");
    doThrow(new BadRequestException("a and b must be positive"))
        .when(arithValidator)
        .validate(a, b);

    assertThrows(BadRequestException.class, () -> arithController.multiply(a, b));
  }

  // division
  @Test
  void divideShouldReturnCorrectResult() {
    BigDecimal a = new BigDecimal("10");
    BigDecimal b = new BigDecimal("2");
    when(arithService.divide(a, b)).thenReturn(new BigDecimal("5"));

    ResponseEntity<BigDecimal> response = arithController.divide(a, b);

    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(new BigDecimal("5"), response.getBody());
  }

  @Test
  void divideShouldThrowWhenNegativeParams() {
    BigDecimal a = new BigDecimal("10");
    BigDecimal b = new BigDecimal("-2");
    doThrow(new BadRequestException("a and b must be positive"))
        .when(arithValidator)
        .validate(a, b);

    assertThrows(BadRequestException.class, () -> arithController.divide(a, b));
  }

  @Test
  void divideShouldThrowWhenBIsZero() {
    BigDecimal a = new BigDecimal("10");
    BigDecimal b = new BigDecimal("0");
    doThrow(new BadRequestException("b can't be equal to 0"))
        .when(arithValidator)
        .validateDiviseur(b);

    assertThrows(BadRequestException.class, () -> arithController.divide(a, b));
  }
}
