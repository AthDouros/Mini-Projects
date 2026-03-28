import java.util.Scanner;

public class App {
    public static void main(String[] args){
        int c;
        boolean check;
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome to the elevator simulator 3000 !");
        System.out.println("For our first elevator, we are going to give the min level as well as the max level");
        Elevator el1 = new Elevator(s.nextInt(),s.nextInt());
        System.out.println("We are starting the elevator from the floor " + el1.getCurrentLevel());
        do{
            System.out.println("Press 1 to call the elevator from another floor");
            System.out.println("Press 2 to exit");
            c = s.nextInt();
                if(c == 1){
                    System.out.println("Where are you calling the elevator from ?");
                    check = el1.CallFrom(s.nextInt());
                        if(check){
                            do{
                                System.out.println("Where are you going ?");
                                check = el1.GoTo(s.nextInt());
                            }while(!check);
                        }
                }else{
                    break;
                }
        }while(true);

        System.out.println("For our second elevator, we are going to give the max level");
        Elevator el2 = new Elevator(s.nextInt());
        System.out.println("We are starting the elevator from the floor " + el2.getCurrentLevel());
        do{
            System.out.println("Press 1 to call the elevator from another floor");
            System.out.println("Press 2 to exit");
            c = s.nextInt();
                if(c == 1){
                    System.out.println("Where are you calling the elevator from ?");
                    check = el2.CallFrom(s.nextInt());
                        if(check){
                            do{
                                System.out.println("Where are you going ?");
                                check = el2.GoTo(s.nextInt());
                            }while(!check);
                        }
                }else{
                    break;
                }
        }while(true);

        s.close();
    }
}
