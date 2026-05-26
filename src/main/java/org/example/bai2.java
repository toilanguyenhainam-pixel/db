package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai2 {
    public static void main(String[] args) throws   Exception{
        String uri = "http://36.50.135.242:2230/api/rest/data?studentCode";
        String studentCode = "B22DCCN558";
        String qCode = "c4ZxRZtm";
//        /api/rest/data?studentCode=<mã_sv>&qCode=<qAlias trong đề>
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();

        HttpRequest request1 = HttpRequest.newBuilder(new URI( uri+"="+studentCode+"&qCode="+qCode)).GET().build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
        String requestId= object.getString("requestId");
        System.out.println(requestId);


//        capturedTotal: tổng amount của giao dịch CAPTURED.
//        refundedTotal: tổng amount của giao dịch REFUNDED.
//        netTotal: capturedTotal - refundedTotal.
//                failedCount: số giao dịch FAILED.

        JSONArray list = object.getJSONArray("data");
        System.out.println(">>>>"+list);
        double capturedTotal =0;
        double refundedTotal = 0;
        int failedCount = 0;


        for (int i = 0; i< list.length();i++){
            JSONObject bill =list.getJSONObject(i);
            if (bill.getString("status").equals("CAPTURED")){
                capturedTotal += bill.getDouble("amount");
            }
            else if(bill.getString("status").equals("REFUNDED")){
                refundedTotal += bill.getDouble("amount");
            }
            else if(bill.getString("status").equals("FAILED")){
                failedCount += 1;
            }
        }
        System.out.println(capturedTotal);
        System.out.println(refundedTotal);
        System.out.println(failedCount);
//        {
//            "studentCode": "<mã_sv>",
//                "qCode": "<qAlias trong đề>",
//                "requestId": "<requestId phase 1>",
//                "answer": {"capturedTotal": 123.45, "refundedTotal": 20.00, "netTotal": 103.45, "failedCount": 2}
//        }
        JSONObject result = new JSONObject();
        result.put("studentCode",studentCode);
        result.put("qCode",qCode);
        result.put("requestId", requestId);
        JSONObject answer = new JSONObject();
        answer.put("capturedTotal", capturedTotal);
        answer.put("refundedTotal",refundedTotal);
        answer.put("netTotal", capturedTotal- refundedTotal);
        answer.put("failedCount",failedCount);

        result.put("answer",answer);
        System.out.println(result);
        HttpRequest request2 = HttpRequest.newBuilder(new URI("http://36.50.135.242:2230/api/rest/data/submit")).POST(HttpRequest.BodyPublishers.ofString(result.toString())).build();
        client.send(request2,bodyHandler);







    }
}
