import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        int choice = 0 , i = 0;
        String ID;
        double w;
        boolean check = false;
        ArrayList<Package> pack = new ArrayList<>();
        Scanner s = new Scanner(System.in);
        do{
            check = false;
            System.out.println("1 Simple Package");
            System.out.println("2 Insured Package");
            System.out.println("3 Exit");
            choice = s.nextInt();
            s.nextLine();
                if(choice==1){
                    System.out.println("Give the id of the package and its weight");
                    ID = s.nextLine();
                    if(pack.size() != 0){
                     for(int j=0;j<=pack.size();j++){
                        if(ID.equals(pack.get(i).getId())){
                            System.out.println("The ID already exist.");
                            check = true;
                            break;
                        }
                     }
                     }
                     if(check == true){
                        continue;
                     }
                     System.out.println("Hi");
                     w = s.nextDouble();
                     s.nextLine();
                     Package packet = new Package(ID, w);
                     System.out.println(packet.toString());
                     pack.add(packet);
                }else if(choice == 2){
                    System.out.println("Give the id of the package and its weight");
                    ID = s.nextLine();
                    if(pack.size() != 0){
                     for(int j=0;j<=pack.size();j++){
                        if(ID.equals(pack.get(i).getId())){
                            System.out.println("The ID already exist.");
                            check = true;
                            break;
                        }
                      }
                     }
                     if(check == true){
                        continue;
                     }
                     System.out.println("Hi");
                     w = s.nextDouble();
                     s.nextLine();
                     InsuredPackage packet = new InsuredPackage(ID, w);
                     System.out.println(packet.toString());
                     pack.add(packet);
                }else{
                    for(Package element : pack){
                        System.out.println(element);
                    }
                }
        }while (choice != 3);
        s.close();
    }
}
