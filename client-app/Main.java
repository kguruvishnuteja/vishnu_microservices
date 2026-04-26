import java.net.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://localhost:8080/students");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}