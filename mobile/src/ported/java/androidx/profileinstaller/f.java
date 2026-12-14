package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final androidx.profileinstaller.ProfileInstallerInitializer e;
    public final android.content.Context i;

    public f(androidx.profileinstaller.ProfileInstallerInitializer profileInstallerInitializer, android.content.Context context) {
        this.e = profileInstallerInitializer;
        this.i = context;
    }

    public final void run() {
        androidx.profileinstaller.ProfileInstallerInitializer profileInstallerInitializer = this.e;
        android.content.Context context = this.i;
        androidx.profileinstaller.ProfileInstallerInitializer.a(profileInstallerInitializer, context);
    }
}
