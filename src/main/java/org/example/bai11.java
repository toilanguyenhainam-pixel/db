package org.example;

import org.json.JSONObject;

import javax.print.DocFlavor;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai11 {
    public static void main(String[] args) throws  Exception{
    String uri = "http://36.50.135.242:2230/api/rest/method";
    String studentCode = "B22DCCN558";
    String qCode = "N9io4jNX";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest
                .newBuilder(
                        new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
                ).build();
        HttpResponse<String> response1 = client.send(request1,bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
//        {
//            "studentCode": "B22DCCN001",
//                "qCode": "a7Lm2Pq9",
//                "answer": {
//            "status": "ACTIVE",
//                    "activatedBy": "B22DCCN001",
//                    "auditNote": "manual-review-ok"
//        }
//        }
        String requestId = object.getString("requestId");
        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode", qCode);
        JSONObject answer = new JSONObject();
        answer.put("status", "ACTIVE");
        answer.put("activatedBy", studentCode);
        answer.put("auditNote", "manual-review-ok");
        result.put("answer", answer);
        HttpRequest request2 = HttpRequest
                .newBuilder(
                        new URI("http://36.50.135.242:2230/api/rest/method/"+ requestId)
                ).PUT(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2, bodyHandler);

    }
}
