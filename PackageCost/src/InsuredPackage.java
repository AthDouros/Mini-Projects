public class InsuredPackage extends Package {
    
    public InsuredPackage(String id , double weight){
        super(id,weight);
        ComputeCost();
    }

    @Override
    public double ComputeCost(){
        if (super.getCost() <= 5){
            return super.ComputeCost() + 2;
        }else if(super.getCost() <= 10){
            return super.ComputeCost() + 3;
        }else{
            return super.ComputeCost() + 5;
        }
    }
    
    @Override
    public String toString(){
        return super.getId() + " " + super.getWeight() + " " + ComputeCost();
    }

}
