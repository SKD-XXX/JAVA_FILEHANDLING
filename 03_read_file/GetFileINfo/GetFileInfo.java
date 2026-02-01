import java.io.File;

public class GetFileInfo{
    public static void main(String[] args){
        File obj=new File("file.txt");
        if(obj.exists()){
            System.out.println("filename: "+obj.getName());
            System.out.println("Absolute path: "+obj.getAbsolutePath());
            System.out.println("writeable: "+obj.canWrite());
            System.out.println("readable: "+obj.canRead());
            System.out.println("File size in Bytes"+obj.length());
        }else{
            System.out.println("file does not exist");
        }
    }
}