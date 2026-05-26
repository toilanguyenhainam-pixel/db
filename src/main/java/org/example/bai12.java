package org.example;

import org.json.JSONObject;

import javax.print.DocFlavor;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai12 {
    public static void main(String[] args) throws  Exception{
        String uri ="http://36.50.135.242:2230/api/rest/method";
        String studentCode = "B22DCCN558";
        String qCode = "89bdlZ8w";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest
                .newBuilder(
                        new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
                ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        String requestId = object.getString("requestId");
        JSONObject data = object.getJSONObject("data");
        System.out.println(data);
        String etag = data.getString("etag");
        System.out.println(etag);
        System.out.println(object);
//        PATCH /api/rest/method/{requestId}
//        Header bắt buộc:
//
//        If-Match: <etag nhận được ở phase 1>
//                {"studentCode":"<mã_sv>","qCode":"<qAlias trong đề>","answer":{"status":"RESOLVED"}}
//        Yêu cầu
        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode", qCode);
        JSONObject answer = new JSONObject();
        answer.put("status", "RESOLVED");
        result.put("answer",answer);
        HttpRequest request2 = HttpRequest.newBuilder(
                new URI("http://36.50.135.242:2230/api/rest/method/"+requestId)
        ).header("If-Match", etag)
                .method("PATCH", HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2, bodyHandler);

    }
}
