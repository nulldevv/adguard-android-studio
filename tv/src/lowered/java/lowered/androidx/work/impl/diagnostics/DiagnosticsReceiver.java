package lowered.androidx.work.impl.diagnostics;

/** androidx.work.impl.diagnostics.DiagnosticsReceiver */
public final class DiagnosticsReceiver {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "DiagnosticsRcvr";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.diagnostics.DiagnosticsReceiver.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.diagnostics.DiagnosticsReceiver.TAG;
                    o1 = "Requesting diagnostics";
                    ((api.androidx.work.Logger) arg2).debug(o0, o1);
                case 3:
                    try {
                        arg1 = api.androidx.work.WorkManager.getInstance(arg1);
                        arg2 = api.androidx.work.impl.workers.DiagnosticsWorker.class;
                        arg2 = api.androidx.work.OneTimeWorkRequest.from(arg2);
                        ((api.androidx.work.WorkManager) arg1).enqueue(arg2);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.diagnostics.DiagnosticsReceiver.TAG;
                    o1 = "WorkManager is not initialized";
                    ((api.androidx.work.Logger) arg2).error(o0, o1, arg1);
                case 6:
                    return;
            }
        }
    }
}
