abstract class ConvertData{
    public final void execute(){
        open();
        close();
        parse();
    }
    protected void open(){
        System.out.println("Opeing the file");
    }
    protected void close(){
        System.out.println("Closing the file");
    }
    protected abstract void parse();
}

class JsonParser extends ConvertData{
    public void parse(){
        System.out.println("Parsing JSON data");
    }
}

class XmlParser extends ConvertData{


    @Override
    protected void parse() {
        System.out.println("Parsing XML data");
    }

    public void close(){
        System.out.println("Closing XML");
    }

}


public class Main {
    public static void main(String[] args) {
        ConvertData data=new XmlParser();
        data.open();
        data.parse();
        data.close();


    }
}