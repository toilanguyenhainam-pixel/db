package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class bai15 {
    public static void main(String[] args) throws  Exception{
        String uri = "http://36.50.135.242:2230/api/rest/path";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        String studentCode = "B22DCCN558";
        String qCode = "lhDcV094";
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
        ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
        String requestId = object.getString("requestId");
        JSONArray data = object.getJSONArray("data");

            JSONObject invoice = data.getJSONObject(0);
            int invoiceId = invoice.getInt("id");
//            /api/rest/path/{invoiceId}?studentCode=<mã_sv>&qCode=<qAlias>&requestId=<requestId phase1>&currency=USD
        String newUri = "http://36.50.135.242:2230/api/rest/path/"+ invoiceId
                +"?studentCode="+studentCode
                +"&qCode="+qCode
                +"&requestId="+requestId
                +"&currency=USD";
            HttpRequest request2 = HttpRequest.newBuilder(
                    new URI(newUri)
            ).build();
            client.send(request2, bodyHandler);



    }
}
