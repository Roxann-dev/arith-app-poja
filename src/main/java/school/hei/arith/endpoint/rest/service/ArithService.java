package school.hei.arith.endpoint.rest.service;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;

@Service
public class ArithService {
  public BigDecimal add(BigDecimal a, BigDecimal b) {
    return a.add(b);
  }

  public BigDecimal subtract(BigDecimal a, BigDecimal b) {
    return a.subtract(b);
  }

  public BigDecimal multiply(BigDecimal a, BigDecimal b) {
    return a.multiply(b);
  }

  public BigDecimal divide(BigDecimal a, BigDecimal b) {
    return a.divide(b);
  }
}
