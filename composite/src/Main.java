import java.util.ArrayList;
import java.util.List;

interface FileSystemComponent{
    void ls();
}
class Folder implements FileSystemComponent{
    String name;
    List<FileSystemComponent> db=new ArrayList<>();

    Folder(String name){
        this.name=name;
    }

    public void addComponent(FileSystemComponent component){
        db.add(component);
    }

    @Override
    public void ls() {
        System.out.println("Folder: "+name);
        for(FileSystemComponent component:db){
            component.ls();
        }
    }
}

class File implements FileSystemComponent{

    String name;

    File(String name){
        this.name=name;
    }

    @Override
    public void ls() {
        System.out.println("file: "+name);
    }
}



public class Main {
    public static void main(String[] args) {
        FileSystemComponent file1 = new File("File1.txt");
        FileSystemComponent file2 = new File("File2.txt");
        Folder folder = new Folder("Documents");
        folder.addComponent(file1);
        folder.addComponent(file2);

        //Subfolder
        Folder subfolder = new Folder("Subfolder");
        FileSystemComponent file3 = new File("File3.txt");

        subfolder.addComponent(file3);
        folder.addComponent(subfolder);

        folder.ls();
    }
}