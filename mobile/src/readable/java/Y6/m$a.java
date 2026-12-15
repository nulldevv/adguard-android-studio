package Y6;

import Y6.m$c;
import b7.a;
import java.util.concurrent.TimeUnit;

/** TrampolineScheduler.java */
public final class m$a implements Runnable {
    public final Runnable e;
    public final m$c i;
    public final long j;

    public m$a(Runnable runnable, m$c value, long number) {
        this.e = runnable;
        this.i = value;
        this.j = number;
    }

    public void run() {
        if (!this.i.k) {
            long number = this.i.a(TimeUnit.MILLISECONDS);
            long number2 = this.j;
            if (number2 > number) {
                try {
                    Thread.sleep(number2 - number);
                } catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    a.k(interruptedException);
                    return;
                }
            }

            if (!this.i.k) {
                this.e.run();
            }
        }
    }
}
