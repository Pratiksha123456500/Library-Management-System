


public class Main {
    public static void main(String args[]){

        new LoginFrame();
        if(DBConnection.getConnection() != null){
            System.out.println(("Database is connected."));

        }else{
            System.out.println(("Database is not connected!."));
        }
        
        }
}
