import java.io.File;

public class Delete{
    public static void main(String[] args){
        File obj = new File("file.txt");
        if(obj.delete()){
            System.out.println("deleted tehe file:"+ obj.getName());
        }else{
            System.out.println("failed to delete the file.");
        }
    }
}