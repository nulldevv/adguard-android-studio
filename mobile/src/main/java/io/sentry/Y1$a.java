package io.sentry;

import java.util.concurrent.Callable;

/** SentryEnvelopeItem.java */
public class Y1$a {
    public byte[] a;
    public final Callable b;

    public Y1$a(Callable callable) {
        this.b = callable;
    }

    public static byte[] b(byte[] bytes) {
        if (bytes == null) {
            bytes = new byte[0];
        }

        return bytes;
    }

    public byte[] a() throws java.lang.Exception {
        if (this.a == null) {
            Callable callable = this.b;
            if (callable != null) {
                this.a = (byte[])callable.call();
            }
        }

        return b(this.a);
    }
}
