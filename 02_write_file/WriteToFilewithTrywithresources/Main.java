import java.io.FileWriter;
import java.io.IOException;

public class Main{
    public static void main(String[] args){
        try(FileWriter object=new FileWriter("file.txt")){
            object.write("Files in java might be tricky,but it is fun enough");
            System.out.println("Successfullt created file");
        }catch( IOException e){
            System.out.println("An aerror ocurred.");
            e.printStackTrace();
        }
    }
}