package androidx.profileinstaller;

/** ProfileInstallReceiver.java */
public class ProfileInstallReceiver extends android.content.BroadcastReceiver {
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";
    private static final String EXTRA_BENCHMARK_OPERATION = "EXTRA_BENCHMARK_OPERATION";
    private static final String EXTRA_BENCHMARK_OPERATION_DROP_SHADER_CACHE = "DROP_SHADER_CACHE";
    private static final String EXTRA_SKIP_FILE_OPERATION = "EXTRA_SKIP_FILE_OPERATION";
    private static final String EXTRA_SKIP_FILE_OPERATION_DELETE = "DELETE_SKIP_FILE";
    private static final String EXTRA_SKIP_FILE_OPERATION_WRITE = "WRITE_SKIP_FILE";

    public ProfileInstallReceiver() {
        super();
    }

    public static void saveProfile(androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback diagnosticsCallback) {
        int value = android.os.Process.myPid();
        android.os.Process.sendSignal(value, 10);
        diagnosticsCallback.onResultReceived(12, (Object) null);
    }

    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (intent != null) {
            String text = intent.getAction();
            boolean flag = "androidx.profileinstaller.action.INSTALL_PROFILE".equals((Object) text);
            if (!flag) {
                boolean flag2 = "androidx.profileinstaller.action.SKIP_FILE".equals((Object) text);
                if (!flag2) {
                    boolean flag3 = "androidx.profileinstaller.action.SAVE_PROFILE".equals((Object) text);
                    if (!flag3) {
                        boolean flag4 = "androidx.profileinstaller.action.BENCHMARK_OPERATION".equals((Object) text);
                        if (!flag4) {
                            return;
                        }
                        android.os.Bundle bundle = intent.getExtras();
                        if (bundle == null) {
                            return;
                        }
                        String text2 = ((android.os.BaseBundle) bundle).getString("EXTRA_BENCHMARK_OPERATION");
                        androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics resultDiagnostics = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics(this);
                        boolean flag5 = "DROP_SHADER_CACHE".equals((Object) text2);
                        if (!flag5) {
                            resultDiagnostics.onResultReceived(16, (Object) null);
                            return;
                        }
                        androidx.profileinstaller.BenchmarkOperation.dropShaderCache(context, resultDiagnostics);
                        return;
                    }
                    androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics resultDiagnostics2 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics(this);
                    androidx.profileinstaller.ProfileInstallReceiver.saveProfile((androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) resultDiagnostics2);
                    return;
                }
                android.os.Bundle bundle2 = intent.getExtras();
                if (bundle2 == null) {
                    return;
                }
                String text3 = ((android.os.BaseBundle) bundle2).getString("EXTRA_SKIP_FILE_OPERATION");
                boolean flag6 = "WRITE_SKIP_FILE".equals((Object) text3);
                if (!flag6) {
                    boolean flag7 = "DELETE_SKIP_FILE".equals((Object) text3);
                    if (!flag7) {
                        return;
                    }
                    androidx.profileinstaller.b item = new androidx.profileinstaller.b();
                    androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics resultDiagnostics3 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics(this);
                    androidx.profileinstaller.ProfileInstaller.deleteSkipFile(context, (java.util.concurrent.Executor) item, (androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) resultDiagnostics3);
                    return;
                }
                androidx.profileinstaller.b item2 = new androidx.profileinstaller.b();
                androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics resultDiagnostics4 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics(this);
                androidx.profileinstaller.ProfileInstaller.writeSkipFile(context, (java.util.concurrent.Executor) item2, (androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) resultDiagnostics4);
                return;
            }
            androidx.profileinstaller.b item3 = new androidx.profileinstaller.b();
            androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics resultDiagnostics5 = new androidx.profileinstaller.ProfileInstallReceiver$ResultDiagnostics(this);
            androidx.profileinstaller.ProfileInstaller.writeProfile(context, (java.util.concurrent.Executor) item3, (androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback) resultDiagnostics5, true);
            return;
        }
    }
}
