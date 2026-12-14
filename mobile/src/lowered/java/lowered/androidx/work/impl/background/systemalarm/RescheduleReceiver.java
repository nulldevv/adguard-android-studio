package lowered.androidx.work.impl.background.systemalarm;

/** androidx.work.impl.background.systemalarm.RescheduleReceiver */
public final class RescheduleReceiver {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "RescheduleReceiver";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.RescheduleReceiver.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.background.systemalarm.RescheduleReceiver.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Received intent ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).debug(o1, arg2);
                case 1:
                    try {
                        arg1 = api.androidx.work.impl.WorkManagerImpl.getInstance(arg1);
                        arg2 = ((api.android.content.BroadcastReceiver) self).goAsync();
                        ((api.androidx.work.impl.WorkManagerImpl) arg1).setReschedulePendingResult(arg2);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.androidx.work.Logger.get();
                    o0 = api.androidx.work.impl.background.systemalarm.RescheduleReceiver.TAG;
                    o1 = "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().";
                    ((api.androidx.work.Logger) arg2).error(o0, o1, arg1);
                case 4:
                    return;
            }
        }
    }
}
