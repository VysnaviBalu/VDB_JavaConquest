package realWorld.conditionals.strategyPattern;

import java.math.BigDecimal;

/**
 * Standard Structural blueprint that all execution strategies must fulfill
 */
public interface PaymentStrategy {

    // Executes isolated payment flows using data provided via unified context
    void execute(PaymentContext context, BigDecimal amount);
}
