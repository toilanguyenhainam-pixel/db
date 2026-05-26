package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai5 {
    public static void main(String[] args) throws Exception {
        String uri = "http://36.50.135.242:2230/api/rest/data";
        String studentCode ="B22DCCN558";
        String qCode ="TpEaNdkN";
        String url = uri+"?studentCode="+studentCode+"&qCode="+qCode;
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest.newBuilder(new URI(url)).build();
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request1, bodyHandler);
        System.out.println(response.body());
        JSONObject object = new JSONObject(response.body());

        String requestId = object.getString("requestId");
        JSONArray data = object.getJSONArray("data");
        System.out.println(data);
        System.out.println(requestId);
        int sum =0;
        for (int i = 0; i< data.length();i++){

            sum += data.getInt(i);
        }
        System.out.println(sum);
//        {
//            "studentCode": "B21DCCN001",
//                "qCode": "<qCode trong đề bài>",
//                "requestId": "a1b2c3d4",
//                "answer": 35268
//        }
    JSONObject result = new JSONObject();
    result.put("studentCode", studentCode);
    result.put("qCode",qCode);
    result.put("requestId", requestId);
    result.put("answer", Integer.toString(sum));
    HttpRequest request2 = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/data/submit"))
            .POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
    client.send(request2, bodyHandler);

    }
}
