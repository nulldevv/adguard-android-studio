package androidx.core.content.res;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.core.content.res.ResourcesCompat$FontCallback e;
    public final android.graphics.Typeface i;

    public a(androidx.core.content.res.ResourcesCompat$FontCallback fontCallback, android.graphics.Typeface typeface) {
        this.e = fontCallback;
        this.i = typeface;
    }

    public final void run() {
        androidx.core.content.res.ResourcesCompat$FontCallback fontCallback = this.e;
        android.graphics.Typeface typeface = this.i;
        androidx.core.content.res.ResourcesCompat$FontCallback.a(fontCallback, typeface);
    }
}
