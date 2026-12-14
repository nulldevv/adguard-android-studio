package lowered.androidx.work.impl.background.systemalarm;

/** androidx.work.impl.background.systemalarm.ConstraintProxy */
public final class ConstraintProxy {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "ConstraintProxy";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        api.androidx.work.impl.background.systemalarm.ConstraintProxy.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** updateAll(Landroid/content/Context;Ljava/util/List;)V */
    public static void updateAll(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.List) arg2).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i5 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) arg2).next();
                    o5 = bridge.Runtime.cast(o5, api.androidx.work.impl.model.WorkSpec.class);
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o5).constraints;
                    i6 = ((api.androidx.work.Constraints) o5).requiresBatteryNotLow();
                    i1 = i1 | i6;
                    i6 = ((api.androidx.work.Constraints) o5).requiresCharging();
                    i2 = i2 | i6;
                    i6 = ((api.androidx.work.Constraints) o5).requiresStorageNotLow();
                    i3 = i3 | i6;
                    o5 = ((api.androidx.work.Constraints) o5).getRequiredNetworkType();
                    o6 = api.androidx.work.NetworkType.NOT_REQUIRED;
                    if (o5 == o6) { block = 4; continue; }
                case 3:
                    i5 = 1;
                    block = 5; continue;
                case 4:
                    i5 = i0;
                case 5:
                    i4 = i4 | i5;
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    if (i4 == 0) { block = 1; continue; }
                case 9:
                    arg2 = api.androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.newConstraintProxyUpdateIntent(arg1, i1, i2, i3, i4);
                    ((api.android.content.Context) arg1).sendBroadcast(arg2);
                    return;
            }
        }
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.work.Logger.get();
        o1 = api.androidx.work.impl.background.systemalarm.ConstraintProxy.TAG;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "onReceive : ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(arg2);
        arg2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.androidx.work.Logger) o0).debug(o1, arg2);
        arg2 = api.androidx.work.impl.background.systemalarm.CommandHandler.createConstraintsChangedIntent(arg1);
        ((api.android.content.Context) arg1).startService(arg2);
        return;
    }
}
