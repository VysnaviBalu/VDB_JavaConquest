package realWorld.conditionals.strategyPattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.util.Map;
import java.util.HashMap;

/**
 * Core polymorphic routing service. Open for extension but completely closed for modification
 */
public class ModernPaymentProcessor {

    public static final Logger log = LoggerFactory.getLogger(ModernPaymentProcessor.class);
    private final Map<String, PaymentStrategy> routingMap = new HashMap<>();
    public ModernPaymentProcessor(){
        routingMap.put("CREDIT CARD", new CreditCardStrategy());
        routingMap.put("UPI", new UPIStrategy());
        routingMap.put("PAYPAL", new PayPalStrategy());
    }

    public void processPayment(String method, PaymentContext context, BigDecimal amount){
        if(method == null){
           throw new IllegalArgumentException("Payment routing strategy cannot be null");
        }

        PaymentStrategy strategy = routingMap.get(method.toUpperCase());
        if(strategy == null){
            throw new IllegalArgumentException("No registered process for "+method);
        }

        strategy.execute(context, amount);
    }

    public static void main(String[] args){
        ModernPaymentProcessor paymentProcessor = new ModernPaymentProcessor();
        PaymentContext upiContext = new PaymentContext.Builder().upiId("text@axl.com").build();
        paymentProcessor.processPayment("UPI",upiContext, BigDecimal.valueOf(1500.00));

        PaymentContext creditContext = new PaymentContext.Builder()
                .cardNumber("1234567890","111").build();
        paymentProcessor.processPayment("Credit Card",creditContext,BigDecimal.valueOf(3000.00));


        PaymentContext creditContext1 = new PaymentContext.Builder()
                .cardNumber("1234567890","111").build();
        try{
            paymentProcessor.processPayment("Credit Card",creditContext1,BigDecimal.valueOf(-3000.00));
        } catch (IllegalArgumentException e){
           log.warn("Payment rejected {}", e.getMessage());
        }
    }
}
