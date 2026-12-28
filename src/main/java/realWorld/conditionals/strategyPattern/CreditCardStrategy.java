package realWorld.conditionals.strategyPattern;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreditCardStrategy implements PaymentStrategy {
    public static final Logger log = LoggerFactory.getLogger(CreditCardStrategy.class);
    @Override
    public void execute(PaymentContext context, BigDecimal amount) {
        String card = context.getCardNumber();
        String cvv = context.getCvv();
        if(card.isBlank() || cvv == null || cvv.isBlank()){
            throw new IllegalArgumentException("Card security attributes are mandatory");
        }

        log.info("Validating Card: {}", context.getCardNumber());
        log.info("Executed Core Credit Card transaction engine of {}", amount);
    }
}
