package lab4_2.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class GetgreetingsApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(GetgreetingsApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        makeCalls(); // This starts the process when the app runs
    }

    // This method prints the responses to the console
    public void makeCalls() {
        System.out.println("--- Fetching Greeting 1 ---");
        Greeting g1 = getGreeting();
        System.out.println("Response: " + g1.content());

        System.out.println("--- Fetching Greeting 2 (Named) ---");
        Greeting g2 = getGreetingByName("Harindu");
        System.out.println("Response: " + g2.content());
    }

    // Calls the default endpoint
    public Greeting getGreeting() {
        return getHttpClient().getForObject("http://localhost:8080/greeting", Greeting.class);
    }

    // Calls the endpoint with a name parameter
    public Greeting getGreetingByName(String name) {
        String url = "http://localhost:8080/greeting?name=" + name;
        return getHttpClient().getForObject(url, Greeting.class);
    }

    // Helper method to provide the RestTemplate object
    public RestTemplate getHttpClient() {
        return new RestTemplate();
    }
}