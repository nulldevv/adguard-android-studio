package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback e;
    public final int i;
    public final Object j;

    public c(androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback, int value, Object object) {
        this.e = diagnosticsCallback;
        this.i = value;
        this.j = object;
    }

    public final void run() {
        androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback = this.e;
        int value = this.i;
        Object object = this.j;
        androidx.profileinstaller.ProfileInstaller.a(diagnosticsCallback, value, object);
    }
}
