import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile{
    public static void main(String[] args){
        File obj=new File("file.txt");
        
        try(Scanner sc=new Scanner(obj)){
            while(sc.hasNextLine()){
                String data=sc.nextLine();
                System.out.println(data);
            }
        }catch(FileNotFoundException e){
            System.out.println("AN error occured.");
            e.printStackTrace();
        }
    }
}