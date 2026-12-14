package androidx.browser.trusted;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.browser.trusted.TrustedWebActivityServiceConnectionPool e;
    public final android.net.Uri i;

    public c(androidx.browser.trusted.TrustedWebActivityServiceConnectionPool trustedWebActivityServiceConnectionPool, android.net.Uri uri) {
        this.e = trustedWebActivityServiceConnectionPool;
        this.i = uri;
    }

    public final void run() {
        androidx.browser.trusted.TrustedWebActivityServiceConnectionPool trustedWebActivityServiceConnectionPool = this.e;
        android.net.Uri uri = this.i;
        androidx.browser.trusted.TrustedWebActivityServiceConnectionPool.a(trustedWebActivityServiceConnectionPool, uri);
    }
}
