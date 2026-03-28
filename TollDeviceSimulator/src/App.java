import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        int ch;
        boolean check;
        System.out.println("Welcome to the TollDevice Simulator 3000!!!");
        System.out.println("Please insert the name for your device and starting budget for it");
        Scanner s = new Scanner(System.in);
        TollDevice tl = new TollDevice(s.nextLine() , s.nextInt());
        s.nextLine();
        do{
            System.out.println("Press 1 to add money to your device");
            System.out.println("Press 2 to go through a Toll (it costs 2.5 euros)");
            System.out.println("Press 3 to exit the TollDevice Simulator 3000");
            ch = s.nextInt();
                if(ch==1){
                    System.out.println("Please enter the amount you want to add");
                    tl.addMoney(s.nextInt());
                    System.out.println("TRANSACTION COMPLETED! The remaining balance is " + tl.getBalance());
                }else if(ch == 2){
                    check = tl.TollPass(2.5);
                        if(check == false){
                            System.out.println("It looks like you don't have enough money! Please try adding a higher sum to your device. The current balance is " + tl.getBalance());
                        }else{
                            System.out.println("TRANSACTION COMPLETED! You can continue your journey! The remaining balance is " + tl.getBalance());
                        }
                }else{
                    System.out.println(" :( ");
                    break;
                }
        }while(ch != 3);
        s.close();
    }
}
