package com.solvians.showcase;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;

public class CertificateUpdateTask implements Callable<CertificateUpdate> {

    private final IsinGenerator isinGenerator ;

    public CertificateUpdateTask(IsinGenerator isinGenerator) {
        this.isinGenerator = isinGenerator ;
    }

    @Override
    public CertificateUpdate call() throws Exception {
        ThreadLocalRandom random = ThreadLocalRandom.current() ;

        // construct CertificateUpdate
        long timeStamp = System.currentTimeMillis() ;
        String isin = isinGenerator.generateIsin() ;
        BigDecimal bidPrice = generatePrice(random) ;
        int bidSize = random.nextInt(1000, 5001) ;
        BigDecimal askPrice = generatePrice(random) ;
        int askSize = random.nextInt(1000,10001) ;

        return new CertificateUpdate(timeStamp, isin, bidPrice, bidSize, askPrice, askSize) ;
    }

    private BigDecimal generatePrice(ThreadLocalRandom random) {
        return BigDecimal.valueOf(random.nextDouble(100.00, 200.01)).setScale(2, RoundingMode.HALF_UP) ;
    }
}
