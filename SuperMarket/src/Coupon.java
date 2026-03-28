public class Coupon extends Item {
    
    public Coupon(double price , String description){
        super(price , description);
    }

    @Override
    public double value(){
        return -(super.GetPrice());
    }

    @Override
    public String toString(){
        return super.GetDescription() + "       Price = " + value();
    }
}
