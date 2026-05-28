package school.hei.arith.endpoint.rest.validator;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;
import school.hei.arith.endpoint.rest.exception.BadRequestException;

@Component
public class ArithValidator {
  public void validate(BigDecimal a, BigDecimal b) {
    if (a.compareTo(BigDecimal.ZERO) < 0 || b.compareTo(BigDecimal.ZERO) < 0) {
      throw new BadRequestException("a and b must be positive");
    }
  }

  public void validateDiviseur(BigDecimal b) {
    if (b.compareTo(BigDecimal.ZERO) == 0) {
      throw new BadRequestException("b can't be equal to 0");
    }
  }
}
