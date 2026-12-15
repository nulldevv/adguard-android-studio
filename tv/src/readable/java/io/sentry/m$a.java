package io.sentry;

import java.util.Iterator;
import java.util.TimerTask;

/** DefaultTransactionPerformanceCollector.java */
public class m$a extends TimerTask {
    public final m e;

    public m$a(m value) {
        this.e = value;
    }

    public void run() {
        Iterator iterator = m.f(this.e).iterator();

        while (iterator.hasNext()) {
            ((U)iterator.next()).e();
        }
    }
}
