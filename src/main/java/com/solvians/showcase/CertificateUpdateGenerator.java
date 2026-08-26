package com.solvians.showcase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class CertificateUpdateGenerator {
    private final int threads;
    private final int quotes;

    public CertificateUpdateGenerator(int threads, int quotes) {
        this.threads = threads;
        this.quotes = quotes;
    }

//    public Stream<CertificateUpdate> generateQuotes() {
//        ThreadLocalRandom random = ThreadLocalRandom.current();
//        // TODO: Implement me.
//        List<CertificateUpdate> updateList = new ArrayList<CertificateUpdate>();
//        for (int i = 0; i < threads * quotes; i++) {
//            updateList.add(new CertificateUpdate());
//        }
//        return Stream.generate(CertificateUpdate::new).parallel().limit(quotes);
//    }

    public Stream<CertificateUpdate> generateQuotes() {
        ExecutorService executorService = Executors.newFixedThreadPool(threads) ;
        List<Future<CertificateUpdate>> certificateUpdateFutures = new ArrayList<>() ;
        List<CertificateUpdate> updateList = new ArrayList<>() ;
        IsinGenerator isinGenerator = new IsinGenerator() ;

        try {

            // submit callable task to executorservice
            for(int i = 0 ; i < threads * quotes ; i++) {
                CertificateUpdateTask certificateUpdateTask = new CertificateUpdateTask(isinGenerator) ;
                Future<CertificateUpdate> certificateUpdateFuture =
                        executorService.submit(certificateUpdateTask) ;
                certificateUpdateFutures.add(certificateUpdateFuture) ;
            }

            // receive the futures
            for(Future<CertificateUpdate> certificateUpdateFuture : certificateUpdateFutures) {
                updateList.add(certificateUpdateFuture.get()) ;
            }

            return updateList.stream() ;
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } finally {
            executorService.shutdown();
        }
    }
}
