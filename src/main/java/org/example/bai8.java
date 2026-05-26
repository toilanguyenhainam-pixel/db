package org.example;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai8 {
    public static void main(String[] args) throws  Exception {
        String uri = "http://36.50.135.242:2230/api/rest/method";
        String studentCode = "B22DCCN558";
        String qCode = "Yw5xeWgZ";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
        ).build();
        HttpResponse<String> response1= client.send(request1, bodyHandler);
        System.out.println(response1.body());
        JSONObject object = new JSONObject(response1.body());
        String requesId = object.getString("requestId");
        JSONObject data = object.getJSONObject("data");
        System.out.println(data);
        int id = data.getInt("id");
        String title = data.getString("title");

        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode", qCode);
        JSONObject answer = new JSONObject();
        answer.put("status", "done");
//        answer.put("id", id);
//        answer.put("tilte", title);
        result.put("answer", answer);
        System.out.println(result.toString());
        HttpRequest request = HttpRequest.newBuilder(
               new URI("http://36.50.135.242:2230/api/rest/method/"+ requesId)
        ).PUT(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request, bodyHandler);


    }
}
