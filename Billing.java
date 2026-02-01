public class Billing {
  public static void main(String[] args) {
    System.out.println("Main: Hello Biller");
    begin(args);
    printBill(args);
    end(args);
  }

  public static void begin(String[] args) {
    System.out.println("Begin: Hello Biller");
  }

  

public static void printBill(String[] args) {
    System.out.println("Print Bill");
  }

  public static void end(String[] args) {
    System.out.println("End: Bye Biller");
  }

}

