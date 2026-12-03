package br.com.zenon.fraud;

import java.math.BigDecimal;

public class Main {
    static void main() {
        Transaction t1 = new Transaction(1, Type.PAYMENT, new BigDecimal("9839.64"),
        "C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36"),
                "M1979787155",BigDecimal.ZERO, BigDecimal.ZERO, 0, 0);

        Transaction t2 = new Transaction(743, Type.CASH_OUT, new BigDecimal("850002.52"),
                "C1280323807", new BigDecimal("850002.52"), BigDecimal.ZERO,
                "C873221189",new BigDecimal("6510099.11"), new BigDecimal("7360101.63"), 1,
                0);

        System.out.println(t1);
        System.out.println(t2);
    }
    
}
