package androidx.profileinstaller;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback e;
    public final int i;
    public final Object j;

    public d(androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback, int value, Object object) {
        this.e = diagnosticsCallback;
        this.i = value;
        this.j = object;
    }

    public final void run() {
        androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback = this.e;
        int value = this.i;
        Object object = this.j;
        androidx.profileinstaller.ProfileInstaller.b(diagnosticsCallback, value, object);
    }
}
