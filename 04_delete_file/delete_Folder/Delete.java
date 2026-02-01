import java.io.File;

public class Delete{
    public static void main(String[] args){
        File obj= new File("folder");
        if(obj.delete()){
            System.out.println("Deletd the folde"+obj.getName());
        }else{
            System.out.println("failed to delete the folder.");
        }
    }
}