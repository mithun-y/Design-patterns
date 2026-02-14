
interface Iimage{
    void display();
}

class RealImage implements Iimage{
    String fileName;

    RealImage(String fileName){
        this.fileName=fileName;
    }

    @Override
    public void display() {
        System.out.println("Displaying the real Image file:"+fileName);
    }
}

class ProxyImage implements Iimage{

    private final String fileName;
    RealImage realImage;

    ProxyImage(String fileName){
        this.fileName=fileName;
        this.realImage=null;
    }
    @Override
    public void display() {
        realImage=new RealImage(fileName);
        realImage.display();
    }
}


//Protection Proxy
interface IDocumentReader{
    void unLock(String filePath,String password);
}

class DocumentReader implements IDocumentReader{

    @Override
    public void unLock(String filePath, String password) {
        System.out.println("Unlocking the file at path:"+filePath);
        System.out.println("Content Ready to read");
    }
}

class User {
    boolean isPremium;
    String name;

    User(String name,boolean isPremium){
        this.name=name;
        this.isPremium=isPremium;
    }

}
class ProxyReader implements IDocumentReader{

    User user;
    DocumentReader documentReader;
    ProxyReader(User user){
        this.user=user;
        documentReader=new DocumentReader();
    }

    @Override
    public void unLock(String filePath, String password) {
        if(!user.isPremium){
            System.out.println("User Need to Subscribe");
            return;
        }
        documentReader.unLock(filePath,password);
    }
}

public class Main {
    public static void main(String[] args) {


//        Iimage load=new ProxyImage("Sample.png");
//        load.display();


        User user1=new User("Mithun",false);
        IDocumentReader reader=new ProxyReader(user1);
        reader.unLock("/desktop/folder1/file.txt","User@123");

    }
}