package com.solvians.showcase;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class CertificateUpdateTaskTest {

    @Test
    void shouldGenerateValidCertificateUpdate() throws Exception {

        IsinGenerator isinGenerator = new IsinGenerator();

        CertificateUpdateTask task = new CertificateUpdateTask(isinGenerator);

        CertificateUpdate update = task.call();

        assertNotNull(update);

        assertTrue(update.getTimestamp() > 0);

        assertNotNull(update.getIsin());
        assertEquals(12, update.getIsin().length());

        assertTrue(update.getBidPrice().compareTo(new BigDecimal("100.00")) >= 0);

        assertTrue(update.getBidPrice().compareTo(new BigDecimal("200.00")) <= 0);

        assertTrue(update.getBidSize() >= 1000);
        assertTrue(update.getBidSize() <= 5000);

        assertTrue(update.getAskPrice().compareTo(new BigDecimal("100.00")) >= 0);

        assertTrue(update.getAskPrice().compareTo(new BigDecimal("200.00")) <= 0);

        assertTrue(update.getAskSize() >= 1000);
        assertTrue(update.getAskSize() <= 10000);
    }

    @Test
    void shouldGenerateCorrectOutputFormat() throws Exception {

        CertificateUpdateTask task = new CertificateUpdateTask(new IsinGenerator());

        CertificateUpdate update = task.call();

        String result = update.toString();

        String[] fields = result.split(",");

        assertEquals(6, fields.length);
    }
}
