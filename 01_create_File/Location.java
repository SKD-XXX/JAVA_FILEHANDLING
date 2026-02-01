import java.io.File;
import java.io.IOException;

public class Location {
    public static void main(String[] args) {
        try {
            File obj=new File("C:\\Users\\SKD\\Desktop\\Skd.txt");
            if(obj.createNewFile()){
                System.out.println("file created: "+obj.getName());
                System.out.println("absolute path: "+obj.getAbsolutePath());
            }else{
                System.out.println("file already existed");
            }

        } catch (IOException e) {
            System.out.println("an error occured");
            e.printStackTrace();
        }
    }    
}
