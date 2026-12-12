package br.com.mses;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/*
HOW KAFKA PARTITION WORKS ? 
At its core, a Kafka partition is the fundamental unit of scalability, 
parallelism, and storage in Kafka. 

While a topic is a logical abstraction, 
partitions are physical, append-only immutable logs of messages distributed across a cluster 
where every incoming message gets assigned a unique sequential ID called an offset.

They are the exact reason Kafka can scale horizontally where traditional message
brokers (like RabbitMQ) hit a ceiling.

Step-by-step explanation
Append → add something to the end.
Only → no other operation is allowed besides adding.
Result → existing data remains unchanged and intact.

Append-only means you can only add new data to the end; existing data cannot be modified or deleted.
"

*/
@SpringBootApplication(scanBasePackages = "br.com.mses")
//@SpringBootApplication
public class App {
    public static void main( String[] args ) {
        SpringApplication.run(App.class);
    }
}
