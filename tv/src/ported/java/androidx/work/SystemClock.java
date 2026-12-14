package androidx.work;

/** SystemClock.java */
public class SystemClock implements androidx.work.Clock {
    public SystemClock() {}

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
