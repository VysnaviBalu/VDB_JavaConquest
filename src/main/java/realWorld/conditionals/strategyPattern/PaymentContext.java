package realWorld.conditionals.strategyPattern;

public final class PaymentContext {
    private final String cardNumber;
    private final String cvv;
    private final String upiId;
    private final String email;

    // Private constructor with builders
    private PaymentContext(Builder builder){
        this.cardNumber = builder.cardNumber;
        this.cvv = builder.cvv;
        this.upiId = builder.upiId;
        this.email = builder.email;
    }

    // Getters
    public String getCardNumber(){return cardNumber.substring(Math.max(0,cardNumber.length() -4));}
    public String getCvv() {return cvv;}
    public String getUpiId() {return upiId;}
    public String getEmail() {return email;}

    public static class Builder{
        private  String cardNumber;
        private  String cvv;
        private  String upiId;
        private  String email;

        public Builder cardNumber(String card, String cvv){
            this.cardNumber = card;
            this.cvv = cvv;
            return this;
        }

        public Builder upiId(String upi){
            this.upiId = upi;
            return this;
        }

        public Builder email(String email){
            this.email = email;
            return this;
        }

        public PaymentContext build(){
            return new PaymentContext(this);
        }
    }
}
