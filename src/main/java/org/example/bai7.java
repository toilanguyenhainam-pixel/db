package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class bai7 {
    public static void main(String[] args)throws Exception {
        String uri ="http://36.50.135.242:2230/api/rest/object";
        String studentCode = "B22DCCN558";
        String qCode = "xgDWDfFz";
        HttpClient client= HttpClient.newHttpClient();
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode
                        +"&qCode="+qCode
                )
        ).build();
        HttpResponse.BodyHandler<String> bodyHandler= HttpResponse.BodyHandlers.ofString();
        HttpResponse<String> response1 = client.send(request1,bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
        String requestId = object.getString("requestId");
        JSONObject data = object.getJSONObject("data");
        System.out.println(data);
        double maxEtaDays = data.getDouble("maxEtaDays");
        String orderId = data.getString("orderId");
        double weightKg = data.getDouble("weightKg");
        JSONArray quotes = data.getJSONArray("quotes");
        System.out.println(quotes);
        ArrayList<JSONObject> ds = new ArrayList<>();
        for (int i = 0;i< quotes.length();i++){
           JSONObject quote=  quotes.getJSONObject(i);
           if(quote.getInt("etaDays")<= maxEtaDays){
             double  totalFee = quote.getDouble("baseFee") + weightKg * quote.getDouble("perKgFee");
             quote.put("totalFee", Double.toString(totalFee));
             ds.add(quote);
           }
            System.out.println(quote);


        }
        ds.sort((a,b)->{
            if (a.getDouble("totalFee") != b.getDouble("totalFee")) {

                return  Double.compare(a.getDouble("totalFee"), b.getDouble("totalFee"));
            }
            else{
                return Double.compare(b.getDouble("reliability"), a.getDouble("reliability"));
            }
        });
        System.out.println("............................");
     JSONObject result = new JSONObject();
     JSONObject kq = ds.get(0);
        String carrier = kq.getString("carrier");
        double etaDays = kq.getDouble("etaDays");
        double totalFee = kq.getDouble("totalFee");
     result.put("carrier",carrier);
     result.put("etaDays",Double.toString(etaDays));
     result.put("totalFee",Double.toString(totalFee));
     JSONObject finalResult = new JSONObject();
     finalResult.put("studentCode", studentCode);
     finalResult.put("qCode", qCode);
     finalResult.put("requestId", requestId);
     finalResult.put("answer", result);
     HttpRequest request2 = HttpRequest.newBuilder(
             new URI("http://36.50.135.242:2230/api/rest/object/submit")
     ).POST(HttpRequest.BodyPublishers.ofString(finalResult.toString()))
             .build();
     client.send(request2,bodyHandler);
    }
}
