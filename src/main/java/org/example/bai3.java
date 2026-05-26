package org.example;

import org.json.JSONObject;

import javax.print.attribute.standard.JobName;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class bai3 {
    public static void main(String[] args) throws  Exception{
        String uri = "http://36.50.135.242:2230/api/rest/character";
        String studentCode = "B22DCCN558";
        String qCode = "WShLOqCo";
        HttpClient client= HttpClient.newHttpClient();
        HttpRequest request1 = HttpRequest.newBuilder(new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)).build();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpResponse<String> response1 = client.send(request1,bodyHandler);
        System.out.println(response1.body());
        JSONObject object = new JSONObject(response1.body());

        String requestId = object.getString("requestId");
        System.out.println(requestId);
        String data = object.getString("data");
        System.out.println(data);
        ArrayList<String> list = new ArrayList<>();
        String[] ds = data.split(" ");
        for (String x : ds){
            list.add(x);
        }
        list.sort((a,b)->{
            return a.compareTo(b);
        });
        String result = "";
        for(String x: list){
            result+= x+ " ";

        }
        result = result.trim();
        JSONObject kq = new JSONObject();
//        {
//            "studentCode": "B21DCCN001",
//                "qCode": "<qCode trong đề bài>",
//                "requestId": "x1y2z3w4",
//                "answer": "apple banana cherry date elderberry"
//        }

        kq.put("studentCode", studentCode);
        kq.put("qCode", qCode);
        kq.put("requestId",requestId);
        kq.put("answer", result);
        HttpRequest request2 = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/character/submit")).
                POST(HttpRequest.BodyPublishers.ofString(kq.toString())).build();
        client.send(request2, bodyHandler);


    }
}
