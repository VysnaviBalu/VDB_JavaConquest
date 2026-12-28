package realWorld.conditionals.strategyPattern;

import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UPIStrategy implements PaymentStrategy {
    public static final Logger log = LoggerFactory.getLogger(UPIStrategy.class);
    @Override
    public void execute(PaymentContext context, BigDecimal amount){
        String upi = context.getUpiId();
        if(upi == null || upi.isBlank()){
            throw new IllegalArgumentException("UPI VPA cannot be null");
        }

        log.info("Pinging UPI private Virtual Address: {}", context.getUpiId());
        log.info("Executed Core UPI Instant Transfer engine of: {}", amount);
    }
}
