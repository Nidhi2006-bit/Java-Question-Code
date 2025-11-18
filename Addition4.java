import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Addition4{
    public static void main(String[] s) throws IOException{
        InputStreamReader ir = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(ir);
        System.out.println("Ente your first number");
        int a =  Integer.parseInt(br.readLine());
        System.out.println("Enter your Second number");
        int b =Integer.parseInt(br.readLine());
        int res = a+b;
        System.out.println("Result:"+res);



    }

}
