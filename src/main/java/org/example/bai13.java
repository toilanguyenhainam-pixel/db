package org.example;

import org.json.JSONObject;

import javax.print.DocFlavor;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai13 {
    public static void main(String[] args) throws Exception{
        String uri = "http://36.50.135.242:2230/api/rest/header";
        String studentCode = "B22DCCN558";
        String qCode ="hCYSN8gD";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
        ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
      String checkSum = response1.headers().firstValue("X-Checksum").orElse("");

        System.out.println(checkSum);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
        String requestId = object.getString("requestId");
//        {
//            "studentCode": "B22DCCN001",
//                "qCode": "k9T2uV5m",
//                "requestId": "x2Q8p4Lm"
//        }
        JSONObject result = new JSONObject();
        result.put("studentCode", studentCode);
        result.put("qCode", qCode);
        result.put("requestId", requestId);
        HttpRequest request2 = HttpRequest
                .newBuilder(
                        new URI("http://36.50.135.242:2230/api/rest/header/submit")
                ).header("X-Checksum", checkSum)
                .POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2, bodyHandler);



    }
}
