package androidx.emoji2.text;

/** R8$$SyntheticClass */
public final class b implements java.util.concurrent.ThreadFactory {
    public final String e;

    public b(String text) {
        this.e = text;
    }

    public final Thread newThread(Runnable runnable) {
        String text = this.e;
        return androidx.emoji2.text.ConcurrencyHelpers.a(text, runnable);
    }
}
