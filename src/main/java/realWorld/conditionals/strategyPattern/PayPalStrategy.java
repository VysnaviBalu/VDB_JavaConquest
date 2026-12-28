package realWorld.conditionals.strategyPattern;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PayPalStrategy implements PaymentStrategy{

    public static final Logger log = LoggerFactory.getLogger(PayPalStrategy.class);
    @Override
    public void execute(PaymentContext context, BigDecimal amount){
        String email = context.getEmail();
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Invalid PayPal email address");
        }

        log.info("Redirecting User to Paypal : {}", context.getEmail());
        log.info("Executed Core Paypal token authorization of : {}", amount);
    }
}
