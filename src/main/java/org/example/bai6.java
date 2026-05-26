package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai6 {
    public static void main(String[] args) throws  Exception{
        String uri = "http://36.50.135.242:2230/api/rest/object";
        String studentCode = "B22DCCN558";
        String qCode = "iX6M3CVt";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request1 = HttpRequest.newBuilder(new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)).build();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        System.out.println(response1.body());
        JSONObject object = new JSONObject(response1.body());
        String requestId = object.getString("requestId");
        JSONObject data = object.getJSONObject("data");

        System.out.println(data);
        double price = data.getDouble("price");
        double taxRate = data.getDouble("taxRate");
        double discount= data.getDouble("discount");
        double finalPrice = (double) (price*(1 + taxRate/100)*(1-discount/100));
        System.out.println(finalPrice);
        data.put("finalPrice",Double.toString(finalPrice));
        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode", qCode);
        result.put("requestId",requestId);
        result.put("answer",data);
        HttpRequest request2 = HttpRequest
                .newBuilder(new URI("http://36.50.135.242:2230/api/rest/object/submit"))
                .POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2, bodyHandler);



    }
}
