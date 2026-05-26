package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.kerberos.EncryptionKey;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class bai14 {
    public  static  String maHoa(String key, String data) throws  Exception{
        Mac maHoa = Mac.getInstance("HmacSHA256");
        SecretKey secretKey = new SecretKeySpec(
                key.getBytes(), "HmacSHA256"
        );
        maHoa.init(secretKey);
        byte[] hash = maHoa.doFinal(data.getBytes());
        StringBuilder hex = new StringBuilder();
        for (byte x : hash){
            hex.append(String.format("%02x",x));
        }
        return hex.toString();
    }
    public static void main(String[] args) throws  Exception{
        String uri = "http://36.50.135.242:2230/api/rest/header";
        String studentCode = "B22DCCN558";
        String qCode = "2ZcdKbFm";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest
                .newBuilder(
                        new URI(uri+"?studentCode="+studentCode+"&qCode="+qCode)
                ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        String requestId = object.getString("requestId");
        System.out.println(object);
        JSONObject data = object.getJSONObject("data");
        System.out.println(data);
        String signingKey = data.getString("signingKey");
        String nonce = data.getString("nonce");
        JSONArray events = data.getJSONArray("events");
        String tmp = "";
        for (int i = 0; i< events.length();i++){
            String event = events.getString(i);
            tmp += event+"|";

        }
        tmp = tmp.substring(0, tmp.length()-1);
        System.out.println(tmp);
        String noiDungKi = nonce+":"+ tmp+":"+studentCode;
        String hmac_hex = maHoa(signingKey, noiDungKi);
        System.out.println(noiDungKi);
        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode",qCode);
        result.put("requestId",requestId);
        HttpRequest request2 = HttpRequest
                .newBuilder(
                        new URI(
                                "http://36.50.135.242:2230/api/rest/header/submit"
                        )
                ).header("X-Signature",hmac_hex )
                .POST(HttpRequest.BodyPublishers
                        .ofString(result.toString())).build();
        client.send(request2, bodyHandler);

    }
}
