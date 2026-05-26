package org.example;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai4 {
    public static void main(String[] args) throws  Exception{
      String uri ="http://36.50.135.242:2230/api/rest/character";
      String studentCode ="B22DCCN558";
      String qCode = "CL3vqIhC";
        HttpClient client= HttpClient.newHttpClient();
        HttpRequest request1 = HttpRequest.newBuilder(new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)).build();
        HttpResponse.BodyHandler<String> bodyHandler= HttpResponse.BodyHandlers.ofString();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        System.out.println(response1.body());
        JSONObject object = new JSONObject(response1.body());
        String requestId = object.getString("requestId");
        System.out.println(requestId);
        String data = object.getString("data");
        System.out.println(data);
        String[] ds = data.split(" ");
        String kq = "";
        for(String i : ds){

            if(i.contains("phone=")){
                System.out.println(i);
                String chuanHoa = "phone=[PHONE]";
                kq += chuanHoa+ " ";
            }
            else if(i.contains("token=")){
                String chuanHoaToken = "token=[TOKEN]";
                kq += chuanHoaToken+" ";
            }
            else if(i.contains("user=")){
                String chuanHoaEmail = "user=[EMAIL]";
                kq+= chuanHoaEmail+" ";
            }
            else{
                kq+= i+" ";

            }
        }
        kq = kq.trim();
        System.out.printf(kq);
        JSONObject result = new JSONObject();
//        "studentCode":"<mã_sv>","qCode":"<qAlias trong đề>","requestId":"<requestId phase 1>","answer":"INFO user=[EMAIL] phone=[PHONE] token=[TOKEN] action=checkout-10||..."}
        result.put("studentCode",studentCode);
        result.put("qCode",qCode);
        result.put("requestId",requestId);
        result.put("answer", kq);

        HttpRequest request2 = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/character/submit"))
                .POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2,bodyHandler);

    }
}
