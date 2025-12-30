import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {

    public static void main(String[] args) {
        
        // Getting the current date and time in New York 
        
        ZonedDateTime newYorkTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        
        // Getting the current date and time in California 
         ZonedDateTime californiaTime = ZonedDateTime.now(ZoneId.of("America/Los_Angeles"));
        
  System.out.println("Current date and time in New York: " + newYorkTime);
    System.out.println("Current date and time in california: " + californiaTime);
    }
}
