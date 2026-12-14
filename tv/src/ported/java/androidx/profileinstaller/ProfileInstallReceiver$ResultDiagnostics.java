package androidx.profileinstaller;

/** ProfileInstallReceiver.java */
class ProfileInstallReceiver$ResultDiagnostics implements androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback {
    final androidx.profileinstaller.ProfileInstallReceiver this$0;

    public ProfileInstallReceiver$ResultDiagnostics(androidx.profileinstaller.ProfileInstallReceiver profileInstallReceiver) {
        this.this$0 = profileInstallReceiver;
    }

    public void onDiagnosticReceived(int value, Object object) {
        androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback = androidx.profileinstaller.ProfileInstaller.LOG_DIAGNOSTICS;
        diagnosticsCallback.onDiagnosticReceived(value, object);
    }

    public void onResultReceived(int value, Object object) {
        androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback = androidx.profileinstaller.ProfileInstaller.LOG_DIAGNOSTICS;
        diagnosticsCallback.onResultReceived(value, object);
        androidx.profileinstaller.ProfileInstallReceiver profileInstallReceiver = this.this$0;
        ((android.content.BroadcastReceiver) profileInstallReceiver).setResultCode(value);
    }
}
