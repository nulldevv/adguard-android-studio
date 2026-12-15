package lowered.P3;

/** BaseNotificationManager.kt (P3.b$k) */
public final class BaseNotificationManager$k {
    /** Ljava/util/List; */
    public Object e;
    /** LP3/b; */
    public Object i;

    /** <init>(Ljava/util/List;LP3/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.P3.BaseNotificationManager$k) self).e = arg1;
        ((api.P3.BaseNotificationManager$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.P3.BaseNotificationManager$k) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.BaseNotificationManager$k) self).e;
                    o1 = ((api.P3.BaseNotificationManager$k) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    o3 = api.P3.BaseNotificationManager.d(o1);
                    bridge.Runtime.lock(o3);
                case 3:
                    try {
                        o4 = api.P3.BaseNotificationManager.d(o1);
                        o4 = ((api.java.util.HashMap) o4).get(o2);
                        o4 = bridge.Runtime.cast(o4, api.kotlin.jvm.functions.Function1.class);
                        if (o4 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.P3.BaseNotificationManager) o1).getNotificationManager();
                        api.kotlin.jvm.internal.Intrinsics.c(o2);
                        i2 = ((api.java.lang.Integer) o2).intValue();
                        o6 = ((api.P3.BaseNotificationManager) o1).getLocalContext();
                        o4 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o6);
                        o4 = bridge.Runtime.cast(o4, api.androidx.core.app.NotificationCompat$Builder.class);
                        o4 = ((api.androidx.core.app.NotificationCompat$Builder) o4).build();
                        ((api.androidx.core.app.NotificationManagerCompat) o5).$notify(i2, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(o3);
                    o2 = api.P3.BaseNotificationManager.f(o1);
                    l3 = 250L;
                    ((api.t4.Threader) o2).b(l3);
                    block = 1; continue;
                case 8:
                    bridge.Runtime.unlock(o3);
                    throw (Throwable) o0;
                case 9:
                    return;
            }
        }
    }
}
