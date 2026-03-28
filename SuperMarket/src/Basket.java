import java.util.ArrayList;

public class Basket {
    ArrayList <Item> list = new ArrayList<>();
    private double total;

    public void addItem(Item item){
        list.add(item);
    }

    public double totalValue(){
        for(Item element: list){
            total += element.value();
        }
        return total;
    }

    public void print(){
        for(Item element: list){
            System.out.println(element);
        }
    }
}
