import java.io.FileWriter;
import java.io.IOException;

public class Append{
    public static void main(String[] args){
        try(FileWriter object=new FileWriter("file.txt",true)){
            object.write("\nAppended text!");
            System.out.println("Successfully apended to the file.");
        }catch(IOException e){
            System.out.println("an error occured.");
            e.printStackTrace();
        }
    }
}