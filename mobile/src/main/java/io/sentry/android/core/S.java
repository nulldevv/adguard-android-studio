package io.sentry.android.core;

/** AppState.java */
public final class S {
    public static S b = new S();
    public Boolean a = null;

    public static S a() {
        return b;
    }

    public Boolean b() {
        return this.a;
    }

    public void c(boolean flag) {
        synchronized (this) {
            this.a = flag;
        }
    }
}
