package io.sentry.instrumentation.file;

/** FileOutputStreamInitData.java */
public final class c {
    public final java.io.File a;
    public final io.sentry.a0 b;
    public final boolean c;
    public final java.io.FileOutputStream d;
    public final io.sentry.q2 e;

    public c(java.io.File file, boolean flag, io.sentry.a0 item, java.io.FileOutputStream fileOutputStream, io.sentry.q2 item2) {
        this.a = file;
        this.c = flag;
        this.b = item;
        this.d = fileOutputStream;
        this.e = item2;
    }
}
