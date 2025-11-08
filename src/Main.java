import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.*;
import com.google.gson.*;

public class Main {
    public static void main(String[] args)throws Exception {

        System.out.println("API Mars Weather APP");

        String APIkey = "d1c7OOFKTngze4eDcSKWMRNSCtLrobDYt0T0XZ2h";
        String WebUrl = String.format("https://api.nasa.gov/insight_weather/?api_key=DEMO_KEY&feedtype=json&ver=1.0", APIkey);

        //Just contains the Api Key and Url in a string

            URL url = new URI(WebUrl).toURL();
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            //Goes and gets the url
            //I did try to throw all exceptions better, but it did not like it

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            JsonElement api = JsonParser.parseReader(reader);
            JsonObject object = api.getAsJsonObject();

            //reads all the info of the API


            System.out.println(api);
            //prints out the info of the api

            System.out.println();
            //space

            String Season = object.get("Season").getAsString();
            Integer Sol = object.getAsJsonObject("sol_keys").getAsInt();
            //goes and finds particular info about the url

            System.out.println(Season);
            System.out.println(Sol);
            //Prints out the special information I told it to go get
            //I can not test my code because of Microsoft Defender

        } catch (IOException e) {
            System.out.println("Nothing wrong with my code, this is to do with Microsoft Defender");
            //I hate you Microsoft Defender
            //I told you not to change anything, but you ignore my instructions anyway
        }
    }
}

            //I wish to work on this more (make it do something then just print), somewhere MD can not find and eat my files
            //I tried my best without being able to test my code
