package io.sentry.android.core;

/** AndroidMemoryCollector.java */
public class v implements io.sentry.U {
    public v() {}

    public void c(io.sentry.S0 item) {
        long value = System.currentTimeMillis();
        Runtime runtime = Runtime.getRuntime();
        long value2 = runtime.totalMemory();
        Runtime runtime2 = Runtime.getRuntime();
        long value3 = runtime2.freeMemory();
        long value4 = (value2 - value3);
        long value5 = android.os.Debug.getNativeHeapSize();
        long value6 = android.os.Debug.getNativeHeapFreeSize();
        long value7 = (value5 - value6);
        io.sentry.v0 item2 = new io.sentry.v0(value, value4, value7);
        item.b(item2);
    }

    public void e() {

    }
}
