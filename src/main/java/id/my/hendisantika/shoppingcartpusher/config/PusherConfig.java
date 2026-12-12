package id.my.hendisantika.shoppingcartpusher.config;

import com.pusher.rest.Pusher;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Created by IntelliJ IDEA.
 * Project : shopping-cart-pusher
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 13/12/26
 * Time: 05.47
 */
@Configuration
@EnableConfigurationProperties(PusherProperties.class)
public class PusherConfig {

    @Bean
    public Pusher pusher(PusherProperties properties) {
        Pusher pusher = new Pusher(properties.appId(), properties.key(), properties.secret());
        pusher.setCluster(properties.cluster());
        pusher.setEncrypted(true);
        return pusher;
    }
}
