package id.my.hendisantika.shoppingcartpusher.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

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

/**
 * Pusher Channels settings, bound from the {@code pusher.*} keys in application.properties.
 *
 * @param appId   Pusher App ID
 * @param key     Pusher App Key
 * @param secret  Pusher App Secret
 * @param cluster Pusher cluster (e.g. eu, ap1, mt1)
 * @param channel channel name where the events will be published
 */
@Validated
@ConfigurationProperties(prefix = "pusher")
public record PusherProperties(
        @NotBlank String appId,
        @NotBlank String key,
        @NotBlank String secret,
        @NotBlank String cluster,
        @NotBlank String channel) {
}
