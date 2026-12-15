package lowered.l1;

/** CloseSystemDialogsReceiver.kt (l1.a$a) */
public final class CloseSystemDialogsReceiver$a {
    /** Landroid/content/Context; */
    public Object context;
    /** LT0/a; */
    public Object samsungPayManager;
    /** Lp2/e; */
    public Object bus;
    /** Ljava/lang/Object; */
    public Object receiverSync;
    /** Ll1/a; */
    public Object closeSystemDialogsReceiver;
    public boolean protectionStarted;

    /** <init>(Landroid/content/Context;LT0/a;Lp2/e;)V */
    public static void initialize(Object self, Object context, Object samsungPayManager, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o2 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o2);
        o2 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.f(samsungPayManager, o2);
        o2 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o2);
        ((api.java.lang.Object) self).$init();
        ((api.l1.CloseSystemDialogsReceiver$a) self).context = context;
        ((api.l1.CloseSystemDialogsReceiver$a) self).samsungPayManager = samsungPayManager;
        ((api.l1.CloseSystemDialogsReceiver$a) self).bus = bus;
        o5 = api.l1.CloseSystemDialogsReceiver$a$a.$allocate();
        ((api.l1.CloseSystemDialogsReceiver$a$a) o5).$init(self);
        o0 = api.N0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        o5 = api.l1.CloseSystemDialogsReceiver$a$b.$allocate();
        ((api.l1.CloseSystemDialogsReceiver$a$b) o5).$init(self);
        o0 = api.h3.StorageChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        o5 = api.l1.CloseSystemDialogsReceiver$a$c.$allocate();
        ((api.l1.CloseSystemDialogsReceiver$a$c) o5).$init(self);
        o0 = api.l1.PackageReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.l1.CloseSystemDialogsReceiver$a) self).receiverSync = o0;
        return;
    }

    /** a(Ll1/a$a;Ll1/d$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.l1.CloseSystemDialogsReceiver$a) arg1).d(arg2);
        return;
    }

    /** b(Ll1/a$a;LN0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.l1.CloseSystemDialogsReceiver$a) arg1).e(arg2);
        return;
    }

    /** c(Ll1/a$a;Lh3/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.l1.CloseSystemDialogsReceiver$a) arg1).f(arg2);
        return;
    }

    /** d(Ll1/d$b;)V */
    public static void d(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_ADDED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.l1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.T0.SamsungPayManager.a;
                    o0 = ((api.T0.SamsungPayManager$a) o0).getSAMSUNG_PAY_PACKAGE_NAMES();
                    event = ((api.l1.PackageReceiver$b) event).c();
                    iA1 = ((api.java.util.Set) o0).contains(event);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    event = ((api.l1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(event);
                case 6:
                    try {
                        ((api.l1.CloseSystemDialogsReceiver$a) self).h();
                        o0 = api.m6.Unit.a;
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

    /** e(LN0/i;)V */
    public static void e(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        info = ((api.N0.StateInfo) info).f();
                        o1 = api.l1.CloseSystemDialogsReceiver$a$d.a;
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
                        info = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) info).$init();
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
                        ((api.l1.CloseSystemDialogsReceiver$a) self).protectionStarted = i1;
                        ((api.l1.CloseSystemDialogsReceiver$a) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        info = api.m6.Unit.a;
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

    /** f(Lh3/b;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.h3.StorageChanged) event).a();
                    i0 = (event instanceof api.o1.StorageKey ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.o1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    event = null;
                case 3:
                    o0 = api.o1.StorageKey.EnableSamsungPayDetection;
                    if (event == o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    event = ((api.l1.CloseSystemDialogsReceiver$a) self).receiverSync;
                    bridge.Runtime.lock(event);
                case 6:
                    try {
                        ((api.l1.CloseSystemDialogsReceiver$a) self).h();
                        o0 = api.m6.Unit.a;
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
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.l1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been registered earlier";
                    ((api.F2.AsyncLoggerDecorator) o0).debug(o1);
                    return;
                case 2:
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).context;
                    o1 = api.l1.CloseSystemDialogsReceiver.$allocate();
                    o2 = ((api.l1.CloseSystemDialogsReceiver$a) self).bus;
                    ((api.l1.CloseSystemDialogsReceiver) o1).$init(o2);
                    ((api.l1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver = o1;
                    o2 = api.android.content.IntentFilter.$allocate();
                    ((api.android.content.IntentFilter) o2).$init();
                    o3 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                    ((api.android.content.IntentFilter) o2).addAction(o3);
                    o3 = api.m6.Unit.a;
                    i3 = 1;
                    api.B2.ReceiverExtensions.a(o0, o1, o2, i3);
                    o0 = api.l1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been registered";
                    ((api.F2.AsyncLoggerDecorator) o0).debug(o1);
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
                    i0 = ((api.l1.CloseSystemDialogsReceiver$a) self).protectionStarted;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).samsungPayManager;
                    i0 = ((api.T0.SamsungPayManager) o0).getEnableSamsungPayDetection();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).samsungPayManager;
                    i0 = ((api.T0.SamsungPayManager) o0).n1();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.l1.CloseSystemDialogsReceiver$a) self).g();
                    block = 5; continue;
                case 4:
                    ((api.l1.CloseSystemDialogsReceiver$a) self).i();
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
                    o0 = ((api.l1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.l1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered earlier";
                    ((api.F2.AsyncLoggerDecorator) o0).debug(o1);
                    return;
                case 2:
                    o1 = ((api.l1.CloseSystemDialogsReceiver$a) self).context;
                    ((api.android.content.Context) o1).unregisterReceiver(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.l1.CloseSystemDialogsReceiver$a) self).closeSystemDialogsReceiver = o0;
                    o0 = api.l1.CloseSystemDialogsReceiver.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered";
                    ((api.F2.AsyncLoggerDecorator) o0).debug(o1);
                    return;
            }
        }
    }
}
