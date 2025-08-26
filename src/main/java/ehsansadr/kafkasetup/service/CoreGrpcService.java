package ehsansadr.kafkasetup.service;

import ehsansadr.kafkasetup.core.BatchReferralRequest;
import ehsansadr.kafkasetup.core.BatchReferralResponse;
import ehsansadr.kafkasetup.core.GreeterGrpc;
import ehsansadr.kafkasetup.core.HelloReply;
import ehsansadr.kafkasetup.core.HelloRequest;
import ehsansadr.kafkasetup.core.UserReferralRequest;
import ehsansadr.kafkasetup.core.UserReferralResponse;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CoreGrpcService extends GreeterGrpc.GreeterImplBase {

  @Override
  public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
//    super.sayHello(request, responseObserver);
    log.info("CoreGrpcService.sayHello() called");
  }

  @Override
  public void logUserReferral(UserReferralRequest request,
      StreamObserver<UserReferralResponse> responseObserver) {
//    super.logUserReferral(request, responseObserver);
    log.info("CoreGrpcService.logUserReferral() called");
  }

  @Override
  public void logBatchReferral(BatchReferralRequest request,
      StreamObserver<BatchReferralResponse> responseObserver) {
//    super.logBatchReferral(request, responseObserver);
    log.info("CoreGrpcService.logBatchReferral() called");
  }
}
