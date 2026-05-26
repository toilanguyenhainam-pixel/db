package org.example;



import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BaiHeader {
    public static void main(String[] args) throws Exception {

        String host = "http://36.50.135.242:2230";
        String studentCode = "B22DCCN558";
        String qCode = "hCYSN8gD";

        HttpClient client = HttpClient.newHttpClient();

        // ================== PHASE 1 ==================
        String url1 = host +
                "/api/rest/header" +
                "?studentCode=" + studentCode +
                "&qCode=" + qCode;

        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(new URI(url1))
                .GET()
                .build();

        HttpResponse<String> response1 = client.send(
                request1,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("PHASE 1:");
        System.out.println(response1.body());

        // đọc header X-Checksum
        String checksum = response1.headers()
                .firstValue("X-Checksum")
                .orElse("");

        System.out.println("Checksum: " + checksum);

        // lấy requestId từ body
        JSONObject object = new JSONObject(response1.body());
        String requestId = object.getString("requestId");

        // ================== PHASE 2 ==================
        String url2 = host + "/api/rest/header/submit";

        JSONObject body = new JSONObject();
        body.put("studentCode", studentCode);
        body.put("qCode", qCode);
        body.put("requestId", requestId);

        HttpRequest request2 = HttpRequest.newBuilder()
                .uri(new URI(url2))
                .header("Content-Type", "application/json")
                .header("X-Checksum", checksum)
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();

        HttpResponse<String> response2 = client.send(
                request2,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("\nPHASE 2:");
        System.out.println(response2.body());
    }
}