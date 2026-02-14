import javax.security.auth.Subject;
import java.util.*;

interface Subject1{
    void update(String title);
}

interface Observable{
    void subscribe(String channel,Subject1 obs);
    void unsubscribe(String channel,Subject1 obs);
    void notifySubscriber(String channel,String title);
}

class Uploader implements Observable{

    HashMap<String, List<Subject1>> db;
    HashMap<String, List<String>> videoDb;
    private String channel;

    public Uploader() {
        db = new HashMap<>();
        videoDb=new HashMap<>();
    }


    @Override
    public void subscribe(String channel,Subject1 obs) {
        db.computeIfAbsent(channel,k->new ArrayList<>()).add(obs);
    }

    @Override
    public void unsubscribe(String channel,Subject1 obs) {
        if(!db.get(channel).isEmpty()){
            db.get(channel).remove(obs);
            if(db.get(channel).isEmpty()){
                db.remove(channel);
            }
        }
    }

    @Override
    public void notifySubscriber(String channel,String title) {
        System.out.println("Channel:"+channel);
        for(Subject1 observers:db.get(channel)){
            observers.update(title);
        }
    }

    public void upload(String channel,String title){
//        if(!videoDb.isEmpty()){
            videoDb.computeIfAbsent(channel,k->new ArrayList<>()).add(title);
//        } else{
//            videoDb.put(channel,new ArrayList<>()).add(title);
//        }
        notifySubscriber(channel,title);
    }
}

class User implements Subject1{
    private String name;
    User(String name){
        this.name=name;
    }
    public void update(String title){
        System.out.println(name +" notified" + ": new video uploaded"+" "+title);
    }

}



public class Main {
    public static void main(String[] args) {
        User mithun = new User("Mithun");
        User rahul = new User("Rahul");
        User gandhi = new User("Gandhi");

        Uploader uploader=new Uploader();
        uploader.subscribe("coder",mithun);
        uploader.subscribe("coder",rahul);
        uploader.subscribe("coder",gandhi);

        uploader.upload("coder","Java Full Stack L1");

        uploader.unsubscribe("coder",rahul);
        System.out.println();

        uploader.upload("coder","The new Beginning");

        uploader.subscribe("Army",rahul);
        uploader.subscribe("Army",mithun);
        uploader.upload("Army","DAY 1 Training");


    }
}