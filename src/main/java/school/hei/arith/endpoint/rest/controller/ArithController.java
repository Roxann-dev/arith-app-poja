package school.hei.arith.endpoint.rest.controller;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import school.hei.arith.endpoint.rest.service.ArithService;
import school.hei.arith.endpoint.rest.validator.ArithValidator;

@AllArgsConstructor
@RestController
public class ArithController {

  private final ArithService arithService;
  private final ArithValidator arithValidator;

  @GetMapping("/add")
  public ResponseEntity<BigDecimal> add(
      @RequestParam("a") BigDecimal a, @RequestParam("b") BigDecimal b) {
    arithValidator.validate(a, b);
    return ResponseEntity.status(HttpStatus.OK).body(arithService.add(a, b));
  }

  @GetMapping("/subtract")
  public ResponseEntity<BigDecimal> subtract(
      @RequestParam("a") BigDecimal a, @RequestParam("b") BigDecimal b) {
    arithValidator.validate(a, b);
    return ResponseEntity.status(HttpStatus.OK).body(arithService.subtract(a, b));
  }

  @GetMapping("/multiply")
  public ResponseEntity<BigDecimal> multiply(
      @RequestParam("a") BigDecimal a, @RequestParam("b") BigDecimal b) {
    arithValidator.validate(a, b);
    return ResponseEntity.status(HttpStatus.OK).body(arithService.multiply(a, b));
  }

  @GetMapping("/divide")
  public ResponseEntity<BigDecimal> divide(
      @RequestParam("a") BigDecimal a, @RequestParam("b") BigDecimal b) {
    arithValidator.validate(a, b);
    arithValidator.validateDiviseur(b);
    return ResponseEntity.status(HttpStatus.OK).body(arithService.divide(a, b));
  }
}
