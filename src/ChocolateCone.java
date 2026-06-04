public class ChocolateCone implements  IceCream {
    IceCream icecream;

    ChocolateCone() {
    }

    ChocolateCone(IceCream icecream) {
        this.icecream = icecream;
    }

    @Override
    public int getCost() {
        if (icecream != null) {
            return icecream.getCost() + 6;
        } else {
            return 6;
        }
    }

    @Override
    public String getDescription() {

        if (icecream != null) {
            return icecream.getDescription() + "ChocolateCone";
        } else {
            return "ChocolateCone";
        }
    }
}// this will ack like addon and base also so both constructers r there