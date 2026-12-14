package androidx.browser.trusted;

/** R8$$SyntheticClass */
public final class a implements androidx.concurrent.futures.CallbackToFutureAdapter$Resolver {
    public final androidx.browser.trusted.ConnectionHolder a;

    public a(androidx.browser.trusted.ConnectionHolder connectionHolder) {
        this.a = connectionHolder;
    }

    public final Object attachCompleter(androidx.concurrent.futures.CallbackToFutureAdapter$Completer completer) {
        androidx.browser.trusted.ConnectionHolder connectionHolder = this.a;
        return androidx.browser.trusted.ConnectionHolder.a(connectionHolder, completer);
    }
}
