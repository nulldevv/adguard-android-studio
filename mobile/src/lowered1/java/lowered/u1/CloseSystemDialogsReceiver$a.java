package lowered.u1;

/** CloseSystemDialogsReceiver.kt (u1.a$a) */
public final class CloseSystemDialogsReceiver$a {
    /** Landroid/content/Context; */
    public Object context;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** Lm3/e; */
    public Object bus;
    /** Ljava/lang/Object; */
    public Object receiverSync;
    /** Lu1/a; */
    public Object closeSystemDialogsReceiver;
    public boolean protectionStarted;

    /** <init>(Landroid/content/Context;LZ0/a;Lm3/e;)V */
    public static void initialize(Object self, Object context, Object samsungPayManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o2 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o2);
        o2 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(samsungPayManager, o2);
        o2 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o2);
        ((api.java.lang.Object) self).$init();
        ((api.u1.CloseSystemDialogsReceiver$a) self).context = context;
        ((api.u1.CloseSystemDialogsReceiver$a) self).samsungPayManager = samsungPayManager;
        ((api.u1.CloseSystemDialogsReceiver$a) self).bus = bus;
        o5 = api.u1.CloseSystemDialogsReceiver$a$a.$allocate();
        ((api.u1.CloseSystemDialogsReceiver$a$a) o5).$init(self);
        o0 = api.T0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.u1.CloseSystemDialogsReceiver$a$b.$allocate();
        ((api.u1.CloseSystemDialogsReceiver$a$b) o5).$init(self);
        o0 = api.e4.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.u1.CloseSystemDialogsReceiver$a$c.$allocate();
        ((api.u1.CloseSystemDialogsReceiver$a$c) o5).$init(self);
        o0 = api.u1.PackageReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.u1.CloseSystemDialogsReceiver$a) self).receiverSync = o0;
        return;
    }

    /** a(Lu1/a$a;Lu1/d$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.u1.CloseSystemDialogsReceiver$a) arg1).d(arg2);
        return;
    }

    /** b(Lu1/a$a;LT0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.u1.CloseSystemDialogsReceiver$a) arg1).e(arg2);
        return;
    }

    /** c(Lu1/a$a;Le4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.u1.CloseSystemDialogsReceiver$a) arg1).f(arg2);
        return;
    }

    /** d(Lu1/d$b;)V */
    public static void d(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_ADDED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.u1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.Z0.SamsungPayManager.a;
                    o0 = ((api.Z0.SamsungPayManager$a) o0).getSAMSUNG_PAY_PACKAGE_NAMES();
                    event = ((api.u1.PackageReceiver$b) event).c();
                    iA1 = ((api.java.util.Set) o0).contains(event);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    event = ((api.u1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(event);
                case 6:
                    try {
                        ((api.u1.CloseSystemDialogsReceiver$a) self).h();
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(event);
                    return;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(event);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(LT0/i;)V */
    public static void e(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        info = ((api.T0.StateInfo) info).f();
                        o1 = api.u1.CloseSystemDialogsReceiver$a$d.a;
                        iA1 = ((api.java.lang.Enum) info).ordinal();
                        iA1 = ((int[]) o1)[iA1];
                        i1 = 1;
                        if (iA1 == i1) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i2 = 2;
                        if (iA1 == i2) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        i1 = 3;
                        if (iA1 == i1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        i1 = 4;
                        if (iA1 == i1) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i1 = 5;
                        if (iA1 != i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        info = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) info).$init();
                        throw (Throwable) info;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        info = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.u1.CloseSystemDialogsReceiver$a) self).protectionStarted = i1;
                        ((api.u1.CloseSystemDialogsReceiver$a) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        info = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) info;
            }
        }
    }

    /** f(Le4/b;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.e4.StorageChanged) event).a();
                    i0 = (event instanceof api.z1.StorageKey ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.z1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    o0 = api.z1.StorageKey.EnableSamsungPayDetection;
                    if (event == o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    event = ((api.u1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(event);
                case 6:
                    try {
                        ((api.u1.CloseSystemDialogsReceiver$a) self).h();
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(event);
                    return;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(event);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.u1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been registered earlier";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
                case 2:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).context;
                    o1 = api.u1.CloseSystemDialogsReceiver.$allocate();
                    o2 = ((api.u1.CloseSystemDialogsReceiver$a) self).bus;
                    ((api.u1.CloseSystemDialogsReceiver) o1).$init(o2);
                    ((api.u1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver = o1;
                    o2 = api.android.content.IntentFilter.$allocate();
                    ((api.android.content.IntentFilter) o2).$init();
                    o3 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                    ((api.android.content.IntentFilter) o2).addAction(o3);
                    o3 = api.e7.Unit.a;
                    i3 = 1;
                    api.y3.ReceiverExtensions.a(o0, o1, o2, i3);
                    o0 = api.u1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been registered";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u1.CloseSystemDialogsReceiver$a) self).protectionStarted;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).samsungPayManager;
                    i0 = ((api.Z0.SamsungPayManager) o0).getEnableSamsungPayDetection();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).samsungPayManager;
                    i0 = ((api.Z0.SamsungPayManager) o0).Y7();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.u1.CloseSystemDialogsReceiver$a) self).g();
                    block = 5; continue;
                case 4:
                    ((api.u1.CloseSystemDialogsReceiver$a) self).i();
                case 5:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.u1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered earlier";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
                case 2:
                    o1 = ((api.u1.CloseSystemDialogsReceiver$a) self).context;
                    ((api.android.content.Context) o1).unregisterReceiver(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.u1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver = o0;
                    o0 = api.u1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered";
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o1);
                    return;
            }
        }
    }
}
