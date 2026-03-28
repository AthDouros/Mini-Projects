import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        int choice , ch;
        boolean chk , chke;
         Scanner scanner = new Scanner(System.in); 
         TV tv = new TV();
         System.out.println("Welcome to the TV simulator 3000!!!");
         System.out.println("For your own information, every status is set to 0 and the Tv is closed");
         while(true){
            System.out.println("Press 1 to open / close the TV");
            System.out.println("Press 2 to change to a particular channel");
            System.out.println("Press 3 to change one channel up");
            System.out.println("Press 4 to change one channel down");
            System.out.println("Press 5 to change one volume up");
            System.out.println("Press 6 to change one volume down");
            System.out.println("Press any other number to exit the program");
            choice = scanner.nextInt();
            if(choice == 1){
                chk = tv.isOn();
                    if (chk == true){
                        System.out.println("The TV is currently on. Switching it off...");
                        tv.ChangeStatus();
                    }else{
                        System.out.println("The TV is currently off. Switching it on...");
                        tv.ChangeStatus();
                    }
            }else if(choice == 2){
                System.out.println("Whats the channel you want to change ?");
                ch = scanner.nextInt();
                chke = tv.ChannelChange(ch);
                    if (chke == true){
                        System.out.println("Action Completed. Your new channel is "  + tv.getChannel());
                    }else{
                        System.out.println("ERROR! Make sure this channel exist or that the tv is on");
                    }
            }else if(choice == 3){
                chke = tv.ChannelChangeUp();
                    if (chke == true){
                        System.out.println("Action Completed. Your new channel is "  + tv.getChannel());
                    }else{
                        System.out.println("ERROR! Make sure that the tv is on");
                    }
            }else if(choice == 4){
                chke = tv.ChangeChannelDown();
                    if (chke == true){
                        System.out.println("Action Completed. Your new channel is " + tv.getChannel());
                    }else{
                        System.out.println("ERROR! Make sure that the tv is on");
                    }
         }else if(choice == 5){
            chke = tv.ChangeVolumeUp();
                if (chke == true){
                    System.out.println("Action Completed. Volume is " + tv.getVolume());
                }else{
                    System.out.println("ERROR! Make sure that the tv is on or that you are not at Max Volume");
                }
        }else if(choice == 6){
            chke = tv.ChangeVolumeDown();
            if (chke == true){
                System.out.println("Action Completed. Volume is " + tv.getVolume());
            }else{
                System.out.println("ERROR! Make sure that the tv is on or that you are not at Max Volume");
            }
        }else{
            break;
        }
}
}
}
