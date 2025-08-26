package ehsansadr.kafkasetup;

import ehsansadr.kafkasetup.core.ReferralType;
import ehsansadr.kafkasetup.core.User;
import ehsansadr.kafkasetup.core.UserReferralRequest;
import java.util.Properties;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaSetupApplication {

  public static void main(String[] args) {
    SpringApplication.run(KafkaSetupApplication.class, args);
  }

  // @Bean
  public CommandLineRunner generateGrpcMessage() {
    return args -> {
      Properties props = new Properties();
      props.put("bootstrap.servers", "192.168.110.229:9092");
      props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
      props.put("value.serializer",
          "io.confluent.kafka.serializers.protobuf.KafkaProtobufSerializer");
      props.put("schema.registry.url", "http://192.168.110.229:8081");

      KafkaProducer<String, UserReferralRequest> producer = new KafkaProducer<>(props);

      User user = User.newBuilder()
          .setUserId(101)
          .setUsername("ehsan")
          .setEmail("ehsan@example.com")
          .build();

      UserReferralRequest request = UserReferralRequest.newBuilder()
          .setUser(user)
          .setReferralType(ReferralType.DISTRIBUTOR_VISITOR)
          .addTags("tech")
          .addTags("springboot")
          .build();

      ProducerRecord<String, UserReferralRequest> record =
          new ProducerRecord<>("ehsan_RPC_setup", request);

      producer.send(record, (metadata, exception) -> {
        if (exception == null) {
          System.out.println("Message sent successfully to " + metadata.topic());
        } else {
          exception.printStackTrace();
        }
      });

      producer.flush();
      producer.close();
    };
  }
}
