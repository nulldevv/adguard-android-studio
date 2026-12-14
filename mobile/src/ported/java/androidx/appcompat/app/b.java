package androidx.appcompat.app;

/** R8$$SyntheticClass */
public final class b implements Runnable {
    public final android.content.Context e;

    public b(android.content.Context context) {
        this.e = context;
    }

    public final void run() {
        android.content.Context context = this.e;
        androidx.appcompat.app.AppCompatDelegate.b(context);
    }
}
