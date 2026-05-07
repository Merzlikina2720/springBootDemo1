package ru.netology.springBootDemo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class IntegrationTest {

    @Container
    private static final GenericContainer<?> devContainer = new GenericContainer<>("devapp")
            .withExposedPorts(8080);

    @Container
    private static final GenericContainer<?> prodContainer = new GenericContainer<>("prodapp")
            .withExposedPorts(8081);

    @Test
    void testDevProfile() {
        String response = getResponse(devContainer, 8080);
        assertTrue(response.contains("Current profile is dev"));
    }

    @Test
    void testProductionProfile() {
        String response = getResponse(prodContainer, 8081);
        assertTrue(response.contains("Current profile is production"));
    }

    private String getResponse(GenericContainer<?> container, int port) {
        try {
            java.net.URL url = new java.net.URL("http://" + container.getHost() + ":" + container.getMappedPort(port) + "/profile");
            java.net.HttpURLConnection con = (java.net.HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            java.util.Scanner scanner = new java.util.Scanner(con.getInputStream());
            String response = scanner.useDelimiter("\\A").next();
            scanner.close();
            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}