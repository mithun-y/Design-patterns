
class Logging{
    private static Logging instance=null;
    private Logging(){
        System.out.println("contructor called");
    }

    public static Logging getInstance(){
        if(instance==null){
            synchronized (Logging.class){
                if(instance==null){
                    instance= new Logging();
                }
            }
        }
        return instance;
    }

    private int cnt=0;
    public void logInfo(String msg){
        System.out.println("Logging message: "+msg);
        cnt++;
    }
    public void logError(String msg){
        System.out.println("Error: "+msg);
        cnt++;
    }
    public void getLogCount(){
        System.out.println("Log count: "+cnt);
    }
}

public class Main {
    public static void main(String[] args) {
        Logging log=Logging.getInstance();
        log.logError("Database Failed");
        log.logInfo("User successfully created");

        log.getLogCount();

        Logging log1=Logging.getInstance();
        if(log1==log) System.out.println("hip hip hureeeeeeee");
    }
}