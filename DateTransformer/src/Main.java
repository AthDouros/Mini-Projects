import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int day=0 , month=0 , year=0;
        boolean check;
        Scanner scanner = new Scanner(System.in);
        Date date = new Date();
        System.out.println("Welcome to the print the date 3000 !");
        do{
            System.out.println("Give me the date (the day, the month, and the year)");
            day=scanner.nextInt();
            month=scanner.nextInt();
            year=scanner.nextInt();
            check = date.setDate(day,month,year);
            if(check == false){
                System.out.println("Invalid Input, probably wrong dates!!!");
            }else{
                date.print();
                date.Fullprint();  
            }
        }while(day!=0 || month!=0 || year!=0);
    }
}
