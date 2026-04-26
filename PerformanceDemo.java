import java.time.Duration;
import java.time.Instant;

public class PerformanceDemo {
    public static void main(String[] args) {
        // Get the exact moment the OS started this process
        Instant start = ProcessHandle.current().info().startInstant().orElse(Instant.now());
        long uptime = Duration.between(start, Instant.now()).toMillis();

        System.out.println("========================================");
        System.out.println(" Status: Application Ready");
        System.out.println("⏱️ Total OS-to-App Time: " + uptime + "ms");
        System.out.println("========================================");
        
        System.out.flush();

        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }
}

/* 
// ---  Simulate Heavy Framework Warmup ---
    
        for (int i = 0; i < 50; i++) {
            // 1. Force heavy XML parsing classloads
            javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
            // 2. Force network stack and SSL context initialization
            java.net.http.HttpClient.newHttpClient();
            // 3. Force regex compilation (CPU intensive)
            java.util.regex.Pattern.compile("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")
                                   .matcher("developer" + i + "@java.com").matches();
        }
*/