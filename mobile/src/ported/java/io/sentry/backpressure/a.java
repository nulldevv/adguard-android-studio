package io.sentry.backpressure;

/** BackpressureMonitor.java */
public final class a implements io.sentry.backpressure.b, Runnable {
    public final io.sentry.q2 e;
    public final io.sentry.O i;
    public int j;

    public a(io.sentry.q2 item, io.sentry.O item2) {
        this.j = 0;
        this.e = item;
        this.i = item2;
    }

    public int a() {
        return this.j;
    }

    public void b() {
        boolean flag = this.c();
        if (!flag) {
            int value = this.j;
            if (value >= 10) {
                return;
            }
            int value2 = (value + 1);
            this.j = value2;
            io.sentry.q2 item = this.e;
            io.sentry.ILogger iLogger = item.getLogger();
            io.sentry.h2 item2 = io.sentry.h2.DEBUG;
            int value3 = this.j;
            Integer integer = Integer.valueOf(value3);
            Object[] array = new Object[] {integer};
            iLogger.c(item2, "Health check negative, downsampling with a factor of %d", array);
            return;
        }
        int value4 = this.j;
        if (value4 <= 0) {
            this.j = 0;
            return;
        }
        io.sentry.q2 item3 = this.e;
        io.sentry.ILogger iLogger2 = item3.getLogger();
        io.sentry.h2 item4 = io.sentry.h2.DEBUG;
        Object[] array2 = new Object[0];
        iLogger2.c(item4, "Health check positive, reverting to normal sampling.", array2);
        this.j = 0;
    }

    public final boolean c() {
        io.sentry.O item = this.i;
        return item.e();
    }

    public final void d(int value) {
        io.sentry.q2 item = this.e;
        io.sentry.Y item2 = item.getExecutorService();
        boolean flag = item2.isClosed();
        if (flag) {
            return;
        }
        long value2 = (long) value;
        item2.b((Runnable) this, value2);
    }

    public void run() {
        this.b();
        this.d(10000);
    }

    public void start() {
        this.d(500);
    }
}
