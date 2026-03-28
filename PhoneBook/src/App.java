import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome to the Phonebook simulator 3000 !");
        Phonebook ph1 = new Phonebook();
        System.out.println("Lets add the first contact in your phonebook");
        ph1.add(s.nextLine() , s.nextLine());
        System.out.println("And the second...");
        ph1.add(s.nextLine() , s.nextLine());
        System.out.println("And the third...");
        ph1.add(s.nextLine() , s.nextLine());
        System.out.println("And the fourth...");
        ph1.add(s.nextLine() , s.nextLine());
        System.out.println("The list as of now is : ");
        ph1.printRecords();
        System.out.println("Lets sort it !");
        ph1.SortRecords();
        System.out.println("The list as of now is : ");
        ph1.printRecords();
        System.out.println("Lets find all the contacts of the name you are going to give me!");
        System.out.println(ph1.findAllPhones(s.nextLine()));
        System.out.println("Lets find the first contact of the name you are going to give me!");
        System.out.println(ph1.findOnePhone(s.nextLine()));
        s.close();
    }
}
