package com.reactive;

import org.junit.jupiter.api.Test;
import org.reactivestreams.Subscription;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

@SpringBootTest
class ReactiveProgrammingApplicationTests {

	@Test
	void contextLoads() {
        System.out.println("testing");
        //This is publisher who publishing the data
        Mono<String> monoPublisher= Mono.just("Data testing");
        //Now we need to subscribe the publisher by subscriber

        monoPublisher.subscribe(new CoreSubscriber<String>() {
            @Override
            public void onSubscribe(Subscription subscription) {
                System.out.println("onSubscribe");
                subscription.request(1);
            }

            @Override
            public void onNext(String data) {
                System.out.println("onNext "+data);
            }

            @Override
            public void onError(Throwable throwable) {
                System.out.println("onError"+throwable.getMessage());
            }

            @Override
            public void onComplete() {
                System.out.println("onComplete");
            }
        });

        monoPublisher.subscribe(System.out::println);
	}

    @Test
    void workingWithMono(){
        System.out.println("testing");
        Mono<String> monoError= Mono.error(new RuntimeException("error came"));
        Mono<String> monoPublisher= Mono.just("Data testing")
                .log()
                .then(monoError);

        monoPublisher.subscribe(System.out::println);
    }

    @Test
    void workingWithMonoForZip(){

        Mono<String> m1=Mono.just("Data testing");
        Mono<String> m2=Mono.just("Ajeet");

        Mono<Tuple2<String, String>> combineMono = Mono.zip(m1, m2);

        combineMono.subscribe(System.out::println);
        m1.zipWith(m2).subscribe(System.out::println);
        m1.zipWith(m2).subscribe(data->{
            System.out.println(data.getT1());
            System.out.println(data.getT2());
        });

    }

    //Map
    @Test
    void workingWithMap(){
        Mono<String> m1=Mono.just("Data testing");
        Mono<String> map = m1.map(data -> data.toUpperCase());
        map.subscribe(System.out::println);

        //flatMap
        Mono<String[]> flatMap = m1.flatMap(data -> Mono.just(data.split(" ")));
        flatMap.subscribe(data->{
            for(String s: data){
                System.out.println(s);
            }
        });

        //FlatMapMany-- will get flux means more than one element

        Flux<String> stringFlux = m1.flatMapMany(data -> Flux.just(data.split(" ")));
        stringFlux.subscribe(System.out::println);

    }

    @Test
    void workingWithConcat(){
        Mono<String> m1=Mono.just("Data testing");
        Mono<String> m2=Mono.just("Ajeet");
        m1.concatWith(m2).subscribe(System.out::println);
    }
}
