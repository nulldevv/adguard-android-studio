package io.sentry;

import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;

/** DefaultTransactionPerformanceCollector.java */
public class m$b extends TimerTask {
    public final m e;

    public m$b(m value) {
        this.e = value;
    }

    public void run() {
        long number = System.currentTimeMillis();
        if (number - m.g(this.e) >= 10L) {
            m.h(this.e, number);
            S0 value = new S0();
            Iterator iterator = m.f(this.e).iterator();

            while (iterator.hasNext()) {
                ((U)iterator.next()).c(value);
            }

            iterator = m.i(this.e).values().iterator();

            while (iterator.hasNext()) {
                ((List)iterator.next()).add(value);
            }
        }
    }
}
