import java.util.Scanner;

public class BuyingFlowers {
    public static void main(String[] args){
        double price = 0;
        Scanner scanner = new Scanner(System.in);

        String[] flowers = {"Petunia", "Pansy", "Rose", "Violet", "Carnation"};
        double[] prices = {0.50, 0.75, 1.50, 0.50, 0.80};

        System.out.println("What kind of flower do you want ?");
        String select = scanner.nextLine();
            for(int i=0;i<5;i++){
                if(select.equals(flowers[i])){
                    System.out.println("Please enter the amount you want to buy");
                    int amount = scanner.nextInt();
                    scanner.nextLine();
                    price = amount * prices[i];
                    System.out.println("The price for the customer is " + price);
                    break;
                }
            }

            if(price==0){
                System.out.println("The flower you were looking for is not available");
                scanner.close();
            }

    }
}
