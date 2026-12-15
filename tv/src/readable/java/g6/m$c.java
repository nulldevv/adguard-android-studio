package g6;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** TrampolineScheduler.java */
public final class m$c extends X5.g$b implements Y5.b {
    public final PriorityBlockingQueue e = new PriorityBlockingQueue();
    public final AtomicInteger i = new AtomicInteger();
    public final AtomicInteger j = new AtomicInteger();
    public volatile boolean k;

    public Y5.b b(Runnable runnable) {
        return this.f(runnable, this.a(TimeUnit.MILLISECONDS));
    }

    public Y5.b c(Runnable runnable, long number, TimeUnit timeUnit) {
        number = this.a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(number);
        return this.f(new g6.m$a(runnable, this, number), number);
    }

    public void dispose() {
        this.k = true;
    }

    public Y5.b f(Runnable runnable, long number) {
        if (this.k) {
            return b6.b.INSTANCE;
        } else {
            g6.m$b value = new g6.m$b(runnable, number, this.j.incrementAndGet());
            this.e.add(value);
            if (this.i.getAndIncrement() == 0) {
                int number2 = 1;

                while (!this.k) {
                    g6.m$b value2 = (g6.m$b)this.e.poll();
                    if (value2 == null) {
                        int number3 = this.i.addAndGet(-number2);
                        number2 = number3;
                        if (number3 == 0) {
                            return b6.b.INSTANCE;
                        }
                    } else if (!value2.k) {
                        value2.e.run();
                    }
                }

                this.e.clear();
                return b6.b.INSTANCE;
            } else {
                return Y5.b.d(new g6.m$c$a(this, value));
            }
        }
    }
}
