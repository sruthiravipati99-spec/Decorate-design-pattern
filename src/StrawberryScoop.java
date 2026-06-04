public class StrawberryScoop implements  IceCream{

 IceCream iceCream;

  StrawberryScoop(IceCream iceCream){
        this.iceCream = iceCream;
    }

    @Override
    public int getCost() {
        return iceCream.getCost()+12;
    }

    @Override
    public String getDescription() {
        return iceCream.getDescription()+" StrawberryScoop";
    }
}
 // this is act like only addon so no need default constructer