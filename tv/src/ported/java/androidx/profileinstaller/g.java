package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class g implements Runnable {
    public final android.content.Context e;

    public g(android.content.Context context) {
        this.e = context;
    }

    public final void run() {
        android.content.Context context = this.e;
        androidx.profileinstaller.ProfileInstallerInitializer.b(context);
    }
}
