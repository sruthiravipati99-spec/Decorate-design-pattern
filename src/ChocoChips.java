public class ChocoChips implements IceCream{

    IceCream iceCream;

    ChocoChips(IceCream iceCream){
        this.iceCream = iceCream;
    }

    @Override
    public int getCost() {
        return iceCream.getCost()+14;
    }

    @Override
    public String getDescription() {
        return iceCream.getDescription()+"  Chocochips";
    }
}
// this is act like only addon so no need default constructer