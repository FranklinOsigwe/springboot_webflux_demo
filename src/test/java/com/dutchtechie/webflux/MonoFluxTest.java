package com.dutchtechie.webflux;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

public class MonoFluxTest {
    @Test
    public void testMono() {
        Mono<String> monoString = Mono.just("I am awesome");
        monoString.subscribe(System.out::println);
    }
}
