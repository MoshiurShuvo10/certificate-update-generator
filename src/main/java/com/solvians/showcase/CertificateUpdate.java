package com.solvians.showcase;

import java.math.BigDecimal;

public class CertificateUpdate {

    // TODO: implement me.
    private final long timestamp ;
    private final String isin ;
    private final BigDecimal bidPrice ;
    private final int bidSize ;
    private final BigDecimal askPrice ;
    private final int askSize ;

    public CertificateUpdate(long timestamp, String isin, BigDecimal bidPrice, int bidSize, BigDecimal askPrice, int askSize) {
        this.timestamp = timestamp;
        this.isin = isin;
        this.bidPrice = bidPrice;
        this.bidSize = bidSize;
        this.askPrice = askPrice;
        this.askSize = askSize;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getIsin() {
        return isin;
    }

    public BigDecimal getBidPrice() {
        return bidPrice;
    }

    public int getBidSize() {
        return bidSize;
    }

    public BigDecimal getAskPrice() {
        return askPrice;
    }

    public int getAskSize() {
        return askSize;
    }

    @Override
    public String toString() {
        return timestamp+","+isin+","+bidPrice+","+bidSize+","+askPrice+","+askSize ;
    }
}
