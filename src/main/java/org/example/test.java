package org.example;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.json.*;
import GRPC.*;
public class test {
    public static void main(String[] args) throws  Exception{
        ManagedChannel channel = ManagedChannelBuilder.forAddress("36.50.135.242", 2240)
                .usePlaintext().build();
        String studentCode = "B22DCCN558";
        String qCode = "MbPPkrqE";
        JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);

        JudgeRequest request = JudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .build();
        JudgeResponse response = stub.request(request);
        String requestId = response.getRequestId();
        String data = response.getData();
        System.out.println(data);
        String arr[] = data.split(",");
        int sum = 0;
        for (String x: arr){
            sum += Integer.parseInt(x);

        }
        SubmitRequest submitRequest =
                SubmitRequest
                        .newBuilder()
                        .setRequestId(requestId)
                        .setAnswer(Integer.toString(sum))
                        .setRequestId(requestId)
                        .setQuestionAlias(qCode)
                        .setStudentCode(studentCode)
                        .build();
        stub.submit(submitRequest);


    }
}
