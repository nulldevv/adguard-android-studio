package io.sentry;

/** JavaMemoryCollector.java */
public final class g0 implements io.sentry.U {
    public final Runtime a;

    public g0() {
        Runtime runtime = Runtime.getRuntime();
        this.a = runtime;
    }

    public void c(io.sentry.S0 item) {
        long value = System.currentTimeMillis();
        Runtime runtime = this.a;
        long value2 = runtime.totalMemory();
        Runtime runtime2 = this.a;
        long value3 = runtime2.freeMemory();
        long value4 = (value2 - value3);
        io.sentry.v0 item2 = new io.sentry.v0(value, value4);
        item.b(item2);
    }

    public void e() {

    }
}
