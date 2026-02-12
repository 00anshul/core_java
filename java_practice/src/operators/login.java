package operators;
public class login {
    public static void main(String[] args) {
       String uname="Admin";
       String pss="12345";
       String status=(uname=="Admin" && pss=="12345" )?"sucess":"Failed";
       System.out.println(status);
       
    }
}


