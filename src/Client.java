public class Client {
  public static void main(String[]args) {
      IceCream ic = new ChocoChips(
              new StrawberryScoop(
                      new ChocoChips(
                              new OrangeCone()
                      )
              )
      );
      System.out.println(ic.getCost());
      System.out.println(ic.getDescription());
  }
}
