import java.util.Scanner;

public class Bin2Dec {

    public static void main(String[] args) {

        System.out.println("Please give me a number in binary");
        Scanner scanner = new Scanner(System.in);
        String num = scanner.nextLine();
        int res = bin2dec(num);

        if(res<0){
            System.out.println("The number was not a binary");
        }else{
            System.out.println("The results are " + res);
        }
        
        scanner.close();
    }

    public static int bin2dec(String binary){
        int temp , sum = 0 , tempsum = 1;
        String temp2;

        for(int i = 0;i<binary.length();i++){
            temp2 = binary.substring(i,i+1);
            temp = Integer.parseInt(temp2);
                if(temp==0 || temp==1){
                 for(int j=1;j<binary.length() - i;j++){
                    tempsum = tempsum * 2;
                 }
                    sum =sum + tempsum * temp;
                }else{
                    return -i;
        }
        tempsum = 1;
    }

    return sum;   

    
    }

} 
