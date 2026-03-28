public class UnitItem extends Item{

    public UnitItem(double price ,String description){
        super(price , description);
    }

    @Override
    public double value(){
        return super.GetPrice();
    }

    @Override
    public String toString(){
        return super.GetDescription() + "       Price = " + value();
    }
}
