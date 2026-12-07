package com.moviemux.gateway.config

import org.junit.jupiter.api.Test
import org.springframework.cloud.gateway.config.HttpClientCustomizer
import org.springframework.context.annotation.AnnotationConfigApplicationContext
import reactor.netty.http.client.HttpClient
import java.time.Duration
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class GatewayHttpClientConfigTest {
    @Test
    fun `registered customizer bounds positive and negative DNS caching`() {
        AnnotationConfigApplicationContext(GatewayHttpClientConfig::class.java).use { context ->
            val bean = context.getBean("dnsRefreshHttpClientCustomizer", HttpClientCustomizer::class.java)
            val provider = assertNotNull(bean.customize(HttpClient.create()).configuration().nameResolverProvider)
            assertEquals(Duration.ofSeconds(5), provider.cacheMaxTimeToLive())
            assertEquals(Duration.ZERO, provider.cacheMinTimeToLive())
            assertEquals(Duration.ofSeconds(3), provider.cacheNegativeTimeToLive())
        }
    }
}
