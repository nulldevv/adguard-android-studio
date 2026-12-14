package ch.qos.logback.classic.android;

final class SystemClock implements ch.qos.logback.classic.android.Clock {
    public SystemClock() {}

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
