package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) throws  Exception{

        String url = "http://36.50.135.242:2230/api/rest/data?studentCode=B22DCCN558&qCode=TpEaNdkN";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest  request = HttpRequest.newBuilder(new URI(url)).build();
        HttpResponse<String> reponses = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(reponses.body());
        JSONObject object = new JSONObject(reponses.body());
        String requestId = object.getString("requestId");
        JSONArray array = object.getJSONArray("data");
        int sum = 0;
        for (int i =0; i< array.length();i++){
            System.out.println(array.getInt(i));
            sum += array.getInt(i);
        }

        JSONObject result = new JSONObject();
        result.put("studentCode", "B22DCCN558");
        result.put("qCode", "TpEaNdkN");
        result.put("requestId", requestId);
        result.put("answer", sum);
        HttpRequest traloi = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/data/submit")).POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(traloi, HttpResponse.BodyHandlers.ofString());
        System.out.println(requestId);
        HttpRequest request2 = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/data/submit")).build();

        }
    }
