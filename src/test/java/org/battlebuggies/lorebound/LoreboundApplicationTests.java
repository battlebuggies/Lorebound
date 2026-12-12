package org.battlebuggies.lorebound;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "admin.username=admin",
        "admin.password=123"
})
class LoreboundApplicationTests {

    @Test
    void contextLoads() {
    }

}
