//import BillingUtility;

public class BillingApp {
  public static void main(String[] args) {
    System.out.println("Main: Hello Biller");
    BillingUtility.begin(args); 
    BillingUtility.printBill(args);
    BillingUtility.end(args);
  }

}

