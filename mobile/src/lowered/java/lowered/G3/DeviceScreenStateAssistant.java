package lowered.G3;

/** DeviceScreenStateAssistant.kt (G3.a) */
public final class DeviceScreenStateAssistant {
    /** LG3/a$c; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    public volatile boolean a;
    public long screenStateChangeTime;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G3.DeviceScreenStateAssistant$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G3.DeviceScreenStateAssistant$c) o0).$init(o1);
        api.G3.DeviceScreenStateAssistant.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.G3.DeviceScreenStateAssistant.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.G3.DeviceScreenStateAssistant.d = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;)V */
    public static void initialize(Object self, Object context, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.G3.DeviceScreenStateAssistant.d;
                    o1 = "Device screen manager is initializing\u2026";
                    ((api.C3.Logger) o0).debug(o1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "power";
                        context = ((api.android.content.Context) context).getSystemService(o1);
                        i1 = (context instanceof api.android.os.PowerManager ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        context = bridge.Runtime.cast(context, api.android.os.PowerManager.class);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    context = caughtError;
                    o1 = api.G3.DeviceScreenStateAssistant.d;
                    o2 = "Error getting PowerManager";
                    ((api.C3.Logger) o1).warn(o2, context);
                case 5:
                    context = o0;
                case 6:
                    if (context == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.android.os.PowerManager) context).isInteractive();
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 8:
                    context = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, context);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    block = 14; continue;
                case 10:
                    context = api.java.lang.Boolean.FALSE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, context);
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    iA1 = i1;
                    block = 14; continue;
                case 12:
                    if (o0 != null) { block = 15; continue; }
                case 13:
                    context = api.G3.DeviceScreenStateAssistant.d;
                    o0 = api.G3.DeviceScreenStateAssistant$a.e;
                    ((api.C3.Logger) context).d(o0);
                    block = 11; continue;
                case 14:
                    ((api.G3.DeviceScreenStateAssistant) self).screenTurnedOn = iA1;
                    o5 = api.G3.DeviceScreenStateAssistant$b.$allocate();
                    ((api.G3.DeviceScreenStateAssistant$b) o5).$init(self);
                    context = api.V3.ScreenStateReceiver$b.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(context);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o0 = bus;
                    ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    context = api.G3.DeviceScreenStateAssistant.d;
                    bus = "Device Screen manager is initialized";
                    ((api.C3.Logger) context).info(bus);
                    return;
                case 15:
                    context = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) context).$init();
                    throw (Throwable) context;
            }
        }
    }

    /** a(LG3/a;LV3/a$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.G3.DeviceScreenStateAssistant) arg1).e(arg2);
        return;
    }

    /** b()Z */
    public static int getScreenTurnedOn(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G3.DeviceScreenStateAssistant) self).screenTurnedOn;
        return i0;
    }

    /** c()Z */
    public static int isIdle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.G3.DeviceScreenStateAssistant) self).screenTurnedOn;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.G3.DeviceScreenStateAssistant) self).d();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.G3.DeviceScreenStateAssistant) self).screenStateChangeTime;
                    l0 = l0 - l2;
                    l2 = 60000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** e(LV3/a$b;)V */
    public static void e(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.V3.ScreenStateReceiver$b) event).a();
                    i0 = ((api.G3.DeviceScreenStateAssistant) self).screenTurnedOn;
                    if (i0 != iA1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G3.DeviceScreenStateAssistant.d;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Device screen state changed to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    ((api.G3.DeviceScreenStateAssistant) self).screenTurnedOn = iA1;
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.G3.DeviceScreenStateAssistant) self).screenStateChangeTime = l0;
                    return;
            }
        }
    }
}
