import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Book[] b = new Book[3];


        for(int i=0; i<3 ; i++){
            b[i] = new Book(0,"");
            b[i].setTitle(s.nextLine());
            b[i].setYear(s.nextInt());
            s.nextLine();
            b[i].toString();
        }
        String res ;
         sortByYear(b);

        System.out.println("The books sorted by year");
        for(Book book : b){
            res = book.toString();
            System.out.println(res);
        }

        sortByTitle(b);
        
        System.out.println("The books sorted by name");
        for(Book book : b){
            res = book.toString();
            System.out.println(res);

        }

        s.close();

    }


    public static void sortByYear(Book[] b){
        for(int i=0;i<b.length-1;i++){
            for(int j=0;j<b.length-i-1;j++){
                if (b[j].getYear() > b[j+1].getYear()){
                    Book temp = b[j];
                   b[j] = b[j + 1];
                    b[j + 1] = temp;
                }
            }
        }
    }

    public static void sortByTitle(Book[] b){
        for(int i=0;i<b.length-1;i++){
            for(int j=0;j<b.length-i-1;j++){
                if (b[j].getTitle().compareTo(b[j+1].getTitle()) > 0){
                    Book temp = b[j];
                   b[j] = b[j + 1];
                    b[j + 1] = temp;
                }
            }
        }
    }
}
