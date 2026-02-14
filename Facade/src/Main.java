class UserService{
    public void userService(){
        System.out.println("Servicing user");
    }
}
class RecordService{
    public void recordService(){
        System.out.println("Serving record");
    }
}

class ApiGateWay{
    UserService userService;
    RecordService recordService;

    ApiGateWay(){
        userService=new UserService();
        recordService=new RecordService();
    }

    void run(){
        userService.userService();
        recordService.recordService();
    }

}

public class Main {
    public static void main(String[] args) {
        ApiGateWay apiGateWay=new ApiGateWay();
        apiGateWay.run();

    }
}