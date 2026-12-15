package lowered.T0;

/** PauseAutoResumeWakeAlarm.kt (T0.e) */
public final class PauseAutoResumeWakeAlarm {
    /** LT0/e$a; */
    public static Object e;
    /** LC3/a; */
    public static Object f;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroid/app/AlarmManager; */
    public Object alarmManager;
    /** Landroid/os/Handler; */
    public Object handler;
    /** Landroid/app/AlarmManager$OnAlarmListener; */
    public Object listener;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.T0.PauseAutoResumeWakeAlarm$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T0.PauseAutoResumeWakeAlarm$a) o0).$init(o1);
        api.T0.PauseAutoResumeWakeAlarm.e = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.T0.PauseAutoResumeWakeAlarm.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.T0.PauseAutoResumeWakeAlarm.f = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T0.PauseAutoResumeWakeAlarm) self).context = context;
        return;
    }

    /** a(Lt7/a;)V */
    public static void a(Object arg1) throws Throwable {
        api.T0.PauseAutoResumeWakeAlarm.e(arg1);
        return;
    }

    /** e(Lt7/a;)V */
    public static void e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$onAlarm";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** b(Landroid/app/AlarmManager;)Z */
    public static int b(Object self, Object alarmManager) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o0).isAndroidUOrNewer();
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i2 = api.o.b.a(alarmManager);
                case 4:
                    return i2;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.T0.PauseAutoResumeWakeAlarm) self).listener;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    try {
                        ((api.T0.PauseAutoResumeWakeAlarm) self).listener = o1;
                        o1 = ((api.T0.PauseAutoResumeWakeAlarm) self).alarmManager;
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        ((api.android.app.AlarmManager) o1).cancel(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = api.T0.PauseAutoResumeWakeAlarm.f;
                        o1 = "Cancelled pause auto-resume alarm";
                        ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(JLt7/a;)V */
    public static void d(Object self, long deadlineMillis, Object onAlarm) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null, oA2 = null;
        int i1 = 0, iA3 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "onAlarm";
                        api.kotlin.jvm.internal.Intrinsics.g(onAlarm, o0);
                        o0 = ((api.T0.PauseAutoResumeWakeAlarm) self).alarmManager;
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.T0.PauseAutoResumeWakeAlarm) self).context;
                        o1 = api.android.app.AlarmManager.class;
                        o0 = ((api.android.content.Context) o0).getSystemService$2(o1);
                        o1 = o0;
                        o1 = bridge.Runtime.cast(o1, api.android.app.AlarmManager.class);
                        ((api.T0.PauseAutoResumeWakeAlarm) self).alarmManager = o1;
                        o0 = bridge.Runtime.cast(o0, api.android.app.AlarmManager.class);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (o0 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        oA1 = api.T0.PauseAutoResumeWakeAlarm.f;
                        oA2 = "Cannot get AlarmManager, the pause auto-resume alarm is not scheduled";
                        ((api.C3.AsyncLoggerDecorator) oA1).warn(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o1 = ((api.T0.PauseAutoResumeWakeAlarm) self).handler;
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o1 = api.android.os.HandlerThread.$allocate();
                        o2 = "pause-auto-resume-alarm";
                        ((api.android.os.HandlerThread) o1).$init(o2);
                        ((api.java.lang.Thread) o1).start();
                        o1 = ((api.android.os.HandlerThread) o1).getLooper();
                        o2 = api.android.os.Handler.$allocate();
                        ((api.android.os.Handler) o2).$init(o1);
                        ((api.T0.PauseAutoResumeWakeAlarm) self).handler = o2;
                        o6 = o2;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o6 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        ((api.T0.PauseAutoResumeWakeAlarm) self).c();
                        o5 = api.T0.d.$allocate();
                        ((api.T0.d) o5).$init(onAlarm);
                        ((api.T0.PauseAutoResumeWakeAlarm) self).listener = o5;
                        iA3 = ((api.T0.PauseAutoResumeWakeAlarm) self).b(o0);
                        if (iA3 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o4 = "pause-auto-resume";
                        i1 = 2;
                        l2 = deadlineMillis;
                        ((api.android.app.AlarmManager) o0).setExact(i1, l2, o4, o5, o6);
                        oA1 = api.T0.PauseAutoResumeWakeAlarm.f;
                        oA2 = "Scheduled exact pause auto-resume alarm";
                        ((api.C3.AsyncLoggerDecorator) oA1).debug(oA2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o4 = "pause-auto-resume";
                        i1 = 2;
                        l2 = deadlineMillis;
                        ((api.android.app.AlarmManager) o0).set(i1, l2, o4, o5, o6);
                        oA1 = api.T0.PauseAutoResumeWakeAlarm.f;
                        oA2 = "Scheduled inexact pause auto-resume alarm";
                        ((api.C3.AsyncLoggerDecorator) oA1).debug(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(self);
                    return;
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }
}
