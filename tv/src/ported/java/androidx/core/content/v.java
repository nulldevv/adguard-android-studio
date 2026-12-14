package androidx.core.content;

/** R8$$SyntheticClass */
public final class v implements Runnable {
    public final androidx.core.content.UnusedAppRestrictionsBackportServiceConnection e;

    public v(androidx.core.content.UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection) {
        this.e = unusedAppRestrictionsBackportServiceConnection;
    }

    public final void run() {
        androidx.core.content.UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection = this.e;
        unusedAppRestrictionsBackportServiceConnection.disconnectFromService();
    }
}
