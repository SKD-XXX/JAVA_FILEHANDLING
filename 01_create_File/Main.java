import java.io.File;
import java.io.IOException;

public class Main{
    public static void main(String[] args){
        try{
            File obj=new File("Skd.txt");
            if(obj.createNewFile()){
                System.out.println("filecreated" +obj.getName());
            }else{
                System.out.println("File already existed");
            }
        }catch(IOException e){
            System.out.println("an aerror occured");
            e.printStackTrace();
        }
    }
}
