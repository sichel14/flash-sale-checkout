package io.github.sichel14.ticketing.waitingroom;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class HealthEndpointTests {

    @Autowired
    private RestTestClient client;

    @Test
    void healthReturnsOk() {
        client.get()
                .uri("/actuator/health")
                .exchange()
                .expectStatus().isOk();
    }
}