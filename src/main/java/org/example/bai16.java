package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class bai16 {
    public static void main(String[] args) throws Exception {
     String uri = "http://36.50.135.242:2230/api/rest/path";
     String studentCode = "B22DCCN558";
     String qCode = "k0vwJeTu";
        HttpClient client = HttpClient.newHttpClient();
        HttpResponse.BodyHandler<String> bodyHandler = HttpResponse.BodyHandlers.ofString();
        HttpRequest request1 = HttpRequest.newBuilder(
                new URI(uri+"?studentCode="+studentCode
                        +"&qCode="+qCode
                        )
        ).build();
        HttpResponse<String> response1 = client.send(request1, bodyHandler);
        JSONObject object = new JSONObject(response1.body());
        System.out.println(object);
        String requestId = object.getString("requestId");
        JSONArray data = object.getJSONArray("data");
//        Yêu cầu xử lý
//        Chỉ xét khách hàng có status=OVERDUE.
//                Chọn khách hàng có overdueAmount lớn nhất.
//        Dùng customerId của khách hàng đó làm path parameter.
//                Gửi đúng status=OVERDUE và page của khách hàng đó qua query string.
//        Phase 2 - Nộp bằng GET path/query
//        GET /api/rest/path/{customerId}?studentCode=<mã_sv>&qCode=<qAlias>&requestId=<requestId>&status=OVERDUE&page=<page>
        int maxOverdueAmount = 0;
        JSONObject maxCustomer = new JSONObject();
        for (int i = 0; i< data.length();i++){
            JSONObject customer = data.getJSONObject(i);
            System.out.println(customer);
            if(customer.getString("status").equals("OVERDUE")){
                int overdueAmount = customer.getInt("overdueAmount");
                if (overdueAmount> maxOverdueAmount){
                    maxCustomer = customer;
                }
            }
        }
        System.out.println(maxCustomer);
        String newUri = "http://36.50.135.242:2230/api/rest/path/"+
                maxCustomer.getString("customerId")
                +"?studentCode="+studentCode
                +"&qCode="+qCode
                +"&requestId="+ requestId
                +"&status=OVERDUE"
                +"&page="+maxCustomer.getInt("page");

                HttpRequest request2 = HttpRequest.newBuilder(
                        new URI(newUri)
                ).build();
                client.send(request2, bodyHandler);
    }
}
