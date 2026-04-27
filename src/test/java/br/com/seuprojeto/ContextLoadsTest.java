package br.com.seuprojeto;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost/realms/demo"
})
class ContextLoadsTest {
    @Test
    void contextLoads() {}
}
