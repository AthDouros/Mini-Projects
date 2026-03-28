import java.util.Scanner;

public class SortUsingList {
    public static void main(String[] args){
        double[] a = {6.2, 5.3, 9.6, 3.4, 8.8, 5.9, 7.8};
        double[] c = a;
        String[] b = {"Hello", "Banana", "Rampage", "Donkey", "Thanasis", "Giorgos", "UOP"};
        String[] d = b;
        System.out.println("Give me the bounds of the area you want to change");
        Scanner scanner = new Scanner(System.in);
        int ch1 = scanner.nextInt();
        int ch2 = scanner.nextInt();
        sort(a, ch1, ch2);
        sort(c);
        System.out.println("\n");
        sort(b);
        System.out.println("Give me the bounds of the area you want to change");
        ch1 = scanner.nextInt();
        ch2 = scanner.nextInt();
        sort(d,ch1,ch2);
        
    }

    public static void sort(double a[],int int1,int int2){

        double temp;

        for(int i=int1; i<int2;i++){
            for(int j=int1;j<int2-1;j++){
            if(a[j]> a[j+1]){
                temp = a[j];
                a[j] = a[j+1];
                a[j+1] = temp;
            }
        }
    }

        System.out.println("The results of the first example is: ");
        printArray(a);
    }

    public static void sort(double a[]){
        double temp;

        for(int i=0; i<a.length;i++){
            for(int j=0;j<a.length-1;j++){
            if(a[j]> a[j+1]){
                temp = a[j];
                a[j] = a[j+1];
                a[j+1] = temp;
            }
        }
    }
         System.out.println("The results of the whole listed sorted is: ");
         printArray(a);
    }


    public static void sort(String b[]){
        String temp;

        for(int i=0; i<b.length;i++){
            for(int j=0;j<b.length-1;j++){
            if(b[j].compareTo(b[j+1])>0){
                temp = b[j];
                b[j] = b[j+1];
                b[j+1] = temp;
            }
        }
    }
         System.out.println("The results of the whole listed sorted as strings is: ");
         printArray(b);
    }

    public static void sort(String b[], int int1, int int2){
        String temp;

        for(int i=int1; i<int2;i++){
            for(int j=int1;j<int2-1;j++){
            if(b[j].compareTo(b[j+1])>0){
                temp = b[j];
                b[j] = b[j+1];
                b[j+1] = temp;
            }
        }
    }
         System.out.println("The results of the whole listed sorted as strings is: ");
        printArray(b);
    }


public static void printArray(String b[]){
    for(int i=0;i<7;i++){
        System.out.println(b[i]);
    }
}

public static void printArray(double b[]){
    for(int i=0;i<7;i++){
        System.out.println(b[i]);
    }
}

}