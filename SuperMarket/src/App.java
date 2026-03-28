import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String ch;
        System.out.println("Hello to the Douros Market");
        Basket basket = new Basket();
        Scanner s = new Scanner(System.in);
        do{
           try{
                System.out.println("For each item, give me the type of item (U,W,C,T)");
                ch = s.nextLine();
                if (ch.equalsIgnoreCase("U")){
                    System.out.println("Give the description");
                    String des = s.nextLine();
                    System.out.println("Give the price");
                    double pr = s.nextDouble();
                    s.nextLine();
                    basket.addItem(new UnitItem(pr,des));
                }else if(ch.equalsIgnoreCase("W")){
                    System.out.println("Give the description");
                    String des = s.nextLine();
                    System.out.println("Give the price");
                    double pr = s.nextDouble();
                    System.out.print("Give weight");
                    double weight = s.nextDouble();
                    s.nextLine(); 
                    basket.addItem(new WeightItem(weight,pr,des));
                }else if(ch.equalsIgnoreCase("C")){
                    System.out.print("Give the description");
                    String des = s.nextLine();
                    System.out.print("Give the price");
                    double pr = s.nextDouble();
                    s.nextLine();
                    basket.addItem(new Coupon(pr,des));
                }else if(ch.equalsIgnoreCase("T")){
                    break;
                }else{
                    System.out.println("You gave me a type i cant recognize. TRY AGAIN!!!!");
                }
           }catch (InputMismatchException e){System.out.println("Not correct input. TRY AGAIN!!!!!!");
           s.nextLine();}
        }while(true);
        basket.print();
        System.out.println("Total Cost : " + basket.totalValue());
        s.close();
    }


}
