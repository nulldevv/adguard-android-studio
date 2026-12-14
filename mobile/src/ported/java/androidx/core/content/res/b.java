package androidx.core.content.res;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final androidx.core.content.res.ResourcesCompat$FontCallback e;
    public final int i;

    public b(androidx.core.content.res.ResourcesCompat$FontCallback fontCallback, int value) {
        this.e = fontCallback;
        this.i = value;
    }

    public final void run() {
        androidx.core.content.res.ResourcesCompat$FontCallback fontCallback = this.e;
        int value = this.i;
        androidx.core.content.res.ResourcesCompat$FontCallback.b(fontCallback, value);
    }
}
