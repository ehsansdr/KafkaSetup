package ehsansadr.kafkasetup.utils;

import ehsansadr.kafkasetup.core.BatchReferralRequest;
import ehsansadr.kafkasetup.core.BatchReferralResponse;
import ehsansadr.kafkasetup.core.GreeterGrpc;
import ehsansadr.kafkasetup.core.HelloReply;
import ehsansadr.kafkasetup.core.HelloRequest;
import ehsansadr.kafkasetup.core.ReferralType;
import ehsansadr.kafkasetup.core.User;
import ehsansadr.kafkasetup.core.UserReferralRequest;
import ehsansadr.kafkasetup.core.UserReferralResponse;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class GrpcClient {

  private final GreeterGrpc.GreeterBlockingStub blockingStub;

  public GrpcClient() {
    ManagedChannel channel = ManagedChannelBuilder.forAddress("192.168.110.229", 9092)
        .usePlaintext()
        .build();
    blockingStub = GreeterGrpc.newBlockingStub(channel);
    log.info("GrpcClient initialized for 192.168.110.229:50051");
  }

  public String sayHello(String name) {
    log.info("Sending sayHello request: name = {}", name);
    HelloRequest request = HelloRequest.newBuilder()
        .setName(name)
        .build();
    HelloReply response = blockingStub.sayHello(request);
    log.debug("Received sayHello response: {}", response.getMessage());
    return response.getMessage();
  }

  public UserReferralResponse logUserReferral(int userId, String username,
      ReferralType referralType) {
    log.info("Sending logUserReferral request: userId = {}, referralType = {}", userId,
        referralType);
    User user = User.newBuilder().setUserId(userId).setUsername(username).build();
    UserReferralRequest request = UserReferralRequest.newBuilder()
        .setUser(user)
        .setReferralType(referralType)
        .addTags("test-tag")
        .build();
    UserReferralResponse response = blockingStub.logUserReferral(request);
    log.debug("Received logUserReferral response: partnerCompanyName = {}",
        response.getPartnerCompanyName());
    return response;
  }

  public BatchReferralResponse logBatchReferral() {
    log.info("Sending logBatchReferral request");
    UserReferralRequest req1 = UserReferralRequest.newBuilder()
        .setUser(User.newBuilder().setUserId(123).setUsername("test1").build())
        .setReferralType(ReferralType.DISTRIBUTOR_VISITOR)
        .addTags("batch-tag1")
        .build();
    UserReferralRequest req2 = UserReferralRequest.newBuilder()
        .setUser(User.newBuilder().setUserId(124).setUsername("test2").build())
        .setReferralType(ReferralType.CUSTOMER)
        .addTags("batch-tag2")
        .build();
    BatchReferralRequest batchRequest = BatchReferralRequest.newBuilder()
        .addReferrals(req1)
        .addReferrals(req2)
        .build();
    BatchReferralResponse response = blockingStub.logBatchReferral(batchRequest);
    log.debug("Received logBatchReferral response: count = {}", response.getResponsesCount());
    return response;
  }
}