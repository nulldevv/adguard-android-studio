package Y6;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/** TrampolineScheduler.java */
public final class m$c extends P6.g$b implements Q6.b {
    public final PriorityBlockingQueue e = new PriorityBlockingQueue();
    public final AtomicInteger i = new AtomicInteger();
    public final AtomicInteger j = new AtomicInteger();
    public volatile boolean k;

    public Q6.b b(Runnable runnable) {
        return this.f(runnable, this.a(TimeUnit.MILLISECONDS));
    }

    public Q6.b c(Runnable runnable, long number, TimeUnit timeUnit) {
        number = this.a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(number);
        return this.f(new Y6.m$a(runnable, this, number), number);
    }

    public void dispose() {
        this.k = true;
    }

    public Q6.b f(Runnable runnable, long number) {
        if (this.k) {
            return T6.b.INSTANCE;
        } else {
            Y6.m$b value = new Y6.m$b(runnable, number, this.j.incrementAndGet());
            this.e.add(value);
            if (this.i.getAndIncrement() == 0) {
                int number2 = 1;

                while (!this.k) {
                    Y6.m$b value2 = (Y6.m$b)this.e.poll();
                    if (value2 == null) {
                        int number3 = this.i.addAndGet(-number2);
                        number2 = number3;
                        if (number3 == 0) {
                            return T6.b.INSTANCE;
                        }
                    } else if (!value2.k) {
                        value2.e.run();
                    }
                }

                this.e.clear();
                return T6.b.INSTANCE;
            } else {
                return Q6.b.d(new Y6.m$c$a(this, value));
            }
        }
    }
}
