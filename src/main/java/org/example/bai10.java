package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai10 {
    public static void main(String[] args) throws  Exception{
        String uri = "http://36.50.135.242:2230/api/rest/path";
        String studentCode = "B22DCCN558";
        String qCode = "jZ5JzxWO";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
        ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        JSONArray ds = object.getJSONArray("data");
        System.out.println(ds);
        JSONObject product = ds.getJSONObject(0);
        int productId = product.getInt("id");
        System.out.println(productId);

        System.out.println(object);
        String requestId = object.getString("requestId");
//        /api/rest/path/{productId}?studentCode=<mã_sv>&qCode=<qAlias>&requestId=ghi01234&currency=USD
        String uri2 = "http://36.50.135.242:2230/api/rest/path/"+productId+
                "?studentCode=" + studentCode+ "&qCode="+ qCode+"&requestId="+requestId+"&currency=USD";
         HttpRequest request2 = HttpRequest.newBuilder(
                 new URI(uri2)
         ).build();
         HttpResponse<String> response2 = client.send(request2, bodyHandler);
    }
}
