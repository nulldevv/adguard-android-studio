package lowered.u1;

/** u1.a$a */
public final class a$a {
    /** Landroid/content/Context; */
    public Object a;
    /** LZ0/a; */
    public Object b;
    /** Lm3/e; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Lu1/a; */
    public Object e;
    public boolean f;

    /** <init>(Landroid/content/Context;LZ0/a;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o2 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o2);
        o2 = "samsungPayManager";
        api.kotlin.jvm.internal.p.g(arg2, o2);
        o2 = "bus";
        api.kotlin.jvm.internal.p.g(arg3, o2);
        ((api.java.lang.Object) self).$init();
        ((api.u1.a$a) self).a = arg1;
        ((api.u1.a$a) self).b = arg2;
        ((api.u1.a$a) self).c = arg3;
        o5 = api.u1.a$a$a.$allocate();
        ((api.u1.a$a$a) o5).$init(self);
        o0 = api.T0.i.class;
        o1 = api.kotlin.jvm.internal.H.b(o0);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.u1.a$a$b.$allocate();
        ((api.u1.a$a$b) o5).$init(self);
        o0 = api.e4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o0);
        o0 = arg3;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o5 = api.u1.a$a$c.$allocate();
        ((api.u1.a$a$c) o5).$init(self);
        o0 = api.u1.d$b.class;
        o1 = api.kotlin.jvm.internal.H.b(o0);
        o0 = arg3;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.u1.a$a) self).d = o0;
        return;
    }

    /** a(Lu1/a$a;Lu1/d$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.u1.a$a) arg1).d(arg2);
        return;
    }

    /** b(Lu1/a$a;LT0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.u1.a$a) arg1).e(arg2);
        return;
    }

    /** c(Lu1/a$a;Le4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.u1.a$a) arg1).f(arg2);
        return;
    }

    /** d(Lu1/d$b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_ADDED";
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.u1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.Z0.a.a;
                    o0 = ((api.Z0.a$a) o0).a();
                    arg1 = ((api.u1.d$b) arg1).c();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.u1.a$a) self).d;
                    bridge.Runtime.lock(arg1);
                case 6:
                    try {
                        ((api.u1.a$a) self).h();
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(arg1);
                    return;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(LT0/i;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.u1.a$a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.T0.i) arg1).f();
                        o1 = api.u1.a$a$d.a;
                        iA1 = ((api.java.lang.Enum) arg1).ordinal();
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
                        arg1 = api.e7.l.$allocate();
                        ((api.e7.l) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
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
                        ((api.u1.a$a) self).f = i1;
                        ((api.u1.a$a) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Le4/b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e4.b) arg1).a();
                    i0 = (arg1 instanceof api.z1.p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.z1.p.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    o0 = api.z1.p.EnableSamsungPayDetection;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.u1.a$a) self).d;
                    bridge.Runtime.lock(arg1);
                case 6:
                    try {
                        ((api.u1.a$a) self).h();
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(arg1);
                    return;
                case 8:
                    o0 = caughtError;
                    bridge.Runtime.unlock(arg1);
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
                    o0 = ((api.u1.a$a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.u1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been registered earlier";
                    ((api.C3.a) o0).debug(o1);
                    return;
                case 2:
                    o0 = ((api.u1.a$a) self).a;
                    o1 = api.u1.a.$allocate();
                    o2 = ((api.u1.a$a) self).c;
                    ((api.u1.a) o1).$init(o2);
                    ((api.u1.a$a) self).e = o1;
                    o2 = api.android.content.IntentFilter.$allocate();
                    ((api.android.content.IntentFilter) o2).$init();
                    o3 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                    ((api.android.content.IntentFilter) o2).addAction(o3);
                    o3 = api.e7.E.a;
                    i3 = 1;
                    api.y3.i.a(o0, o1, o2, i3);
                    o0 = api.u1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been registered";
                    ((api.C3.a) o0).debug(o1);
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
                    i0 = ((api.u1.a$a) self).f;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.u1.a$a) self).b;
                    i0 = ((api.Z0.a) o0).B0();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.u1.a$a) self).b;
                    i0 = ((api.Z0.a) o0).Y7();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.u1.a$a) self).g();
                    block = 5; continue;
                case 4:
                    ((api.u1.a$a) self).i();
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
                    o0 = ((api.u1.a$a) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.u1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered earlier";
                    ((api.C3.a) o0).debug(o1);
                    return;
                case 2:
                    o1 = ((api.u1.a$a) self).a;
                    ((api.android.content.Context) o1).unregisterReceiver(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.u1.a$a) self).e = o0;
                    o0 = api.u1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered";
                    ((api.C3.a) o0).debug(o1);
                    return;
            }
        }
    }
}
