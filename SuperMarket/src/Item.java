public abstract class Item {
    private double price;
    private String description;
    
public Item(double price , String description){
    this.price = price;
    this.description = description;
};

public abstract double value();

@Override
public abstract String toString();

public double GetPrice(){
    return this.price;
}

public String GetDescription(){
    return this.description;
}

}
