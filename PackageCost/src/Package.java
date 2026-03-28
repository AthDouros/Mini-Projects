public class Package {
private String id;
private double weight ,cost;

public Package(String id , double weight){
    this.id = id;
    this.weight = weight;
    ComputeCost();
}

public String getId(){
    return this.id;
}

public double getWeight(){
    return this.weight;
}

public double getCost(){
    return cost;
}

public double ComputeCost(){
    if (weight <= 3){
        this.cost = 3;
        return cost;
    }else{
        cost = 3 + (0.7 * (weight - 3));
        return cost;
    }
}

@Override
public String toString(){
    return this.id + " " + this.weight + " " + this.cost;
}

}
