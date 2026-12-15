package lowered.T0;

/** PauseAutoResumeTrigger.kt (T0.c) */
public final class PauseAutoResumeTrigger {
    /** LT0/c$b; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** LG3/a; */
    public Object deviceScreenStateAssistant;
    /** Lm3/N; */
    public Object threading;
    /** Ljava/lang/Object; */
    public Object sync;
    /** LT0/e; */
    public Object wakeAlarm;
    /** Lm3/H; */
    public Object timerTaskId;
    public long deadlineMillis;
    /** Lt7/a; */
    public Object onExpired;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.T0.PauseAutoResumeTrigger$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T0.PauseAutoResumeTrigger$b) o0).$init(o1);
        api.T0.PauseAutoResumeTrigger.h = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.T0.PauseAutoResumeTrigger.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.T0.PauseAutoResumeTrigger.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LG3/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object deviceScreenStateAssistant, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "deviceScreenStateAssistant";
        api.kotlin.jvm.internal.Intrinsics.g(deviceScreenStateAssistant, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T0.PauseAutoResumeTrigger) self).deviceScreenStateAssistant = deviceScreenStateAssistant;
        ((api.T0.PauseAutoResumeTrigger) self).threading = threading;
        deviceScreenStateAssistant = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) deviceScreenStateAssistant).$init();
        ((api.T0.PauseAutoResumeTrigger) self).sync = deviceScreenStateAssistant;
        deviceScreenStateAssistant = api.T0.PauseAutoResumeWakeAlarm.$allocate();
        ((api.T0.PauseAutoResumeWakeAlarm) deviceScreenStateAssistant).$init(context);
        ((api.T0.PauseAutoResumeTrigger) self).wakeAlarm = deviceScreenStateAssistant;
        context = api.T0.PauseAutoResumeTrigger$d.e;
        ((api.T0.PauseAutoResumeTrigger) self).onExpired = context;
        o5 = api.T0.PauseAutoResumeTrigger$a.$allocate();
        ((api.T0.PauseAutoResumeTrigger$a) o5).$init(self);
        context = api.V3.ScreenStateReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        return;
    }

    /** a(LT0/c;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.T0.PauseAutoResumeTrigger) arg1).f();
        return;
    }

    /** b(LT0/c;LV3/a$b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.T0.PauseAutoResumeTrigger) arg1).g(arg2);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        long l1 = 0L;
        o0 = ((api.T0.PauseAutoResumeTrigger) self).wakeAlarm;
        l1 = ((api.T0.PauseAutoResumeTrigger) self).deadlineMillis;
        o3 = api.T0.PauseAutoResumeTrigger$c.$allocate();
        ((api.T0.PauseAutoResumeTrigger$c) o3).$init(self);
        ((api.T0.PauseAutoResumeWakeAlarm) o0).d(l1, o3);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.T0.PauseAutoResumeTrigger) self).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).timerTaskId;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.T0.PauseAutoResumeTrigger) self).timerTaskId = o0;
                    o0 = api.T0.PauseAutoResumeTrigger.i;
                    o4 = "Cancelled pause auto-resume timer";
                    ((api.C3.Logger) o0).debug(o4);
                case 7:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).wakeAlarm;
                    i0 = ((api.T0.PauseAutoResumeWakeAlarm) o0).c();
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.T0.PauseAutoResumeTrigger) self).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.T0.PauseAutoResumeTrigger.i;
                    o1 = "Pause auto-resume triggers are not armed anymore, skipping";
                    ((api.C3.Logger) o0).info(o1);
                    return;
                case 4:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).onExpired;
                    ((api.t7.Functions$a) o0).invoke();
                    return;
                case 5:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** g(LV3/a$b;)V */
    public static void g(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.T0.PauseAutoResumeTrigger) self).timerTaskId;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.V3.ScreenStateReceiver$b) event).a();
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        event = ((api.T0.PauseAutoResumeTrigger) self).wakeAlarm;
                        ((api.T0.PauseAutoResumeWakeAlarm) event).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        event = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        ((api.T0.PauseAutoResumeTrigger) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        event = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }

    /** h(JLt7/a;)V */
    public static void h(Object self, long deadlineMillis, Object onExpired) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onExpired";
                    api.kotlin.jvm.internal.Intrinsics.g(onExpired, o0);
                    o0 = ((api.T0.PauseAutoResumeTrigger) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.T0.PauseAutoResumeTrigger) self).e();
                        ((api.T0.PauseAutoResumeTrigger) self).deadlineMillis = deadlineMillis;
                        ((api.T0.PauseAutoResumeTrigger) self).onExpired = onExpired;
                        onExpired = ((api.T0.PauseAutoResumeTrigger) self).threading;
                        onExpired = ((api.m3.Threading) onExpired).getBackground();
                        l1 = api.android.os.SystemClock.elapsedRealtime();
                        deadlineMillis = deadlineMillis - l1;
                        o1 = api.T0.PauseAutoResumeTrigger$e.$allocate();
                        ((api.T0.PauseAutoResumeTrigger$e) o1).$init(self);
                        oA1 = ((api.m3.WorkExecutor$P) onExpired).a(deadlineMillis, o1);
                        ((api.T0.PauseAutoResumeTrigger) self).timerTaskId = oA1;
                        oA1 = ((api.T0.PauseAutoResumeTrigger) self).deviceScreenStateAssistant;
                        iA1 = ((api.G3.DeviceScreenStateAssistant) oA1).getScreenTurnedOn();
                        if (iA1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.T0.PauseAutoResumeTrigger) self).c();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
