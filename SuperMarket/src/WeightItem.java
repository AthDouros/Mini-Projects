public class WeightItem extends Item {
    public double weight;

    public WeightItem(double weight , double price, String description){
        super(price , description);
        this.weight = weight;
    }

    @Override
    public double value(){
        return super.GetPrice()*this.weight;
    }

    @Override
    public String toString(){
        return super.GetDescription() + "       Price = " + value();
    }
}
