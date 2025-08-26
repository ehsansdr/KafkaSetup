package ehsansadr.kafkasetup.listeners;

import ehsansadr.kafkasetup.core.UserReferralRequest;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GrpcKafkaListener {

  @SneakyThrows
  @KafkaListener(topics = "ehsan_RPC_setup")
  public void listen(UserReferralRequest request) {
    log.info(
        "Consumed from request-topic: referralType={}, partnerCompanyId={}, partnerCompanyName={}",
        request.getReferralType(), request.getTagsCount(), request.getReferralTypeValue());
    log.debug("Full message: {}", request);
  }

}
