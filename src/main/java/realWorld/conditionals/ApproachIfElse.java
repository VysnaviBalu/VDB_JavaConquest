package realWorld.conditionals;

import java.util.Map;
public class ApproachIfElse {
    public void paymentService(String paymentMethod, Map<String, String> paymentData, double amount){
        // Enforce basic validation constraints sequantially
        if(paymentMethod == null){
            throw new IllegalArgumentException("Payment must not be null");
        }

        // Sequential branching forces CPU to evaluate conditions one by one witn O(N) time complexity
        if(paymentMethod.equalsIgnoreCase("Credit Card")){
            String cardNumber = paymentData.get("cardNumber");
            String cvv = paymentData.get("cvv");

            System.out.println("Validating Card "+cardNumber);
            System.out.println("Charging card via Bank Gateway "+amount);
        } else if (paymentMethod.equalsIgnoreCase("UPI")){
            String upiId = paymentData.get("upiId");

            System.out.println("Pinging UPI private Virtual Address "+upiId);
            System.out.println("Processing UPI Transfer "+amount);

        } else if (paymentMethod.equalsIgnoreCase("PayPal")){
            String email = paymentData.get("email");

            System.out.println("Redirecting User to Paypal : "+email);
            System.out.println("Capturing Paypal token authorization for "+amount);

        } else {
            throw new UnsupportedOperationException("Payment Method not supported "+paymentMethod);
        }
    }
}
