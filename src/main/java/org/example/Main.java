package org.example;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class Main{
    static void main(String[] args) throws Exception{
        //Get apikey from environment
        String apiKey = System.getenv("DEEPSEEK_API_KEY");
        if (apiKey == null || apiKey.isBlank()){
            System.err.println("DEEPSEEK_API_KEY not found");
            return;
        }
        //A short request
        String body = """
                {
                  "model": "deepseek-chat",
                  "messages": [
                    {"role": "user", "content": "用一句话说明什么是 API"}
                  ]
                }
                """;
        //Construct request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.deepseek.com/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .timeout(Duration.ofSeconds(60))
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                .build();
        //Send request
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        //Print result
        System.out.println("HTTP" + response.statusCode());
        System.out.println(response.body());
    }
}
