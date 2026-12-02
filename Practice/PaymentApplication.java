//cutomer can eslect payment method any upi,credit card ,paypal etc.
package Practice;

public class PaymentApplication {
    interface IpaymentSystem{
        public void PayUsing();
    }
    public static class Upi implements IpaymentSystem{
        @Override 
        public void PayUsing(){
            System.out.println("Thank you for making payment using UPI..");
        }
    }
    public static class payPal implements IpaymentSystem{
        @Override 
        public void PayUsing(){
            System.out.println("Thank you for making payment using Paypal..");
        }
    }
    public static class CreditCard implements IpaymentSystem{
        @Override 
        public void PayUsing(){
            System.out.println("Thank you for making payment using Credit Card..");
        }
    }
    //added  extension new feature
    public static class PayLater implements IpaymentSystem{
        @Override 
        public void PayUsing(){
            System.out.println("Thank you for making payment using PayLater..");
        }
    }
    public static void main(String[] args) {
        IpaymentSystem ips=new Upi();
        ips.PayUsing();
        System.out.println("--new extension--");
        ips=new PayLater();
         ips.PayUsing();
    }
}
