package id.my.hendisantika.shoppingcartpusher;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "pusher.app-id=test-app-id",
        "pusher.key=test-key",
        "pusher.secret=test-secret"
})
class ShoppingCartPusherApplicationTests {

    @Test
    void contextLoads() {
    }

}
