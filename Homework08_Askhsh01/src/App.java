import java.util.NoSuchElementException;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.IOException;

public class App {
    public static void main(String[] args){
        boolean flag = true;
        Scanner s = new Scanner(System.in);
        do{
            try (Scanner f = new Scanner(new FileInputStream("data.csv"))) {
                RandomAccessFile raf = new RandomAccessFile("data.obj", "rw");
                f.nextLine();
                while(f.hasNextLine()){
                    Student st = parseStudent(f.nextLine());
                    System.out.println(st);
                    writeStudent(st, raf);
                }
                flag = false;
            } catch (FileNotFoundException e) {
                System.out.println("File not found");
                e.printStackTrace();
            } catch (NoSuchElementException e) {
                System.out.println("No such element");
                e.printStackTrace();
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid line format");
                e.printStackTrace();
            }
        } while (flag);
        s.close();
    }
    
    public static void writeStudent (Student st, RandomAccessFile raf) {
        try{
            raf.writeChars(st.getAM());
            raf.writeChars(st.getSurname());
            raf.writeChars(st.getName());
            raf.writeDouble(st.getGrade());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Student parseStudent(String line) {
        String[] parts = line.split(";");
        if (parts.length < 3) {
            throw new IllegalArgumentException("Invalid line format: " + line);
        }
        String[] name = parts[1].split(" ");
        if (name.length < 2) {
            throw new IllegalArgumentException("Invalid name format: " + parts[1]);
        }
        return new Student(parts[0], name[0], name[1], Double.parseDouble(parts[2]));
    }
}

