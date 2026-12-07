package com.moviemux.gateway.config

import org.springframework.cloud.gateway.config.HttpClientCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.time.Duration

@Configuration
class GatewayHttpClientConfig {
    @Bean
    fun dnsRefreshHttpClientCustomizer(): HttpClientCustomizer =
        HttpClientCustomizer { client ->
            client.resolver { spec ->
                spec.cacheMaxTimeToLive(Duration.ofSeconds(5))
                    .cacheMinTimeToLive(Duration.ZERO)
                    .cacheNegativeTimeToLive(Duration.ofSeconds(3))
            }
        }
}
