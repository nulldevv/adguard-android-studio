package lowered.l1;

/** l1.a$a */
public final class a$a {
    /** Landroid/content/Context; */
    public Object a;
    /** LT0/a; */
    public Object b;
    /** Lp2/e; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Ll1/a; */
    public Object e;
    public boolean f;

    /** <init>(Landroid/content/Context;LT0/a;Lp2/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o2 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o2);
        o2 = "samsungPayManager";
        api.kotlin.jvm.internal.p.f(arg2, o2);
        o2 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o2);
        ((api.java.lang.Object) self).$init();
        ((api.l1.a$a) self).a = arg1;
        ((api.l1.a$a) self).b = arg2;
        ((api.l1.a$a) self).c = arg3;
        o5 = api.l1.a$a$a.$allocate();
        ((api.l1.a$a$a) o5).$init(self);
        o0 = api.N0.i.class;
        o1 = api.kotlin.jvm.internal.G.b(o0);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        o5 = api.l1.a$a$b.$allocate();
        ((api.l1.a$a$b) o5).$init(self);
        o0 = api.h3.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o0);
        o0 = arg3;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        o5 = api.l1.a$a$c.$allocate();
        ((api.l1.a$a$c) o5).$init(self);
        o0 = api.l1.d$b.class;
        o1 = api.kotlin.jvm.internal.G.b(o0);
        o0 = arg3;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.l1.a$a) self).d = o0;
        return;
    }

    /** a(Ll1/a$a;Ll1/d$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.l1.a$a) arg1).d(arg2);
        return;
    }

    /** b(Ll1/a$a;LN0/i;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.l1.a$a) arg1).e(arg2);
        return;
    }

    /** c(Ll1/a$a;Lh3/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.l1.a$a) arg1).f(arg2);
        return;
    }

    /** d(Ll1/d$b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_ADDED";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.l1.d$b) arg1).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.T0.a.a;
                    o0 = ((api.T0.a$a) o0).a();
                    arg1 = ((api.l1.d$b) arg1).c();
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.l1.a$a) self).d;
                    bridge.Runtime.lock(arg1);
                case 6:
                    try {
                        ((api.l1.a$a) self).h();
                        o0 = api.m6.E.a;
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

    /** e(LN0/i;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l1.a$a) self).d;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.N0.i) arg1).f();
                        o1 = api.l1.a$a$d.a;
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
                        arg1 = api.m6.l.$allocate();
                        ((api.m6.l) arg1).$init();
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
                        ((api.l1.a$a) self).f = i1;
                        ((api.l1.a$a) self).h();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        arg1 = api.m6.E.a;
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

    /** f(Lh3/b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.h3.b) arg1).a();
                    i0 = (arg1 instanceof api.o1.p ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o1.p.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    o0 = api.o1.p.EnableSamsungPayDetection;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = ((api.l1.a$a) self).d;
                    bridge.Runtime.lock(arg1);
                case 6:
                    try {
                        ((api.l1.a$a) self).h();
                        o0 = api.m6.E.a;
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
                    o0 = ((api.l1.a$a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.l1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been registered earlier";
                    ((api.F2.a) o0).debug(o1);
                    return;
                case 2:
                    o0 = ((api.l1.a$a) self).a;
                    o1 = api.l1.a.$allocate();
                    o2 = ((api.l1.a$a) self).c;
                    ((api.l1.a) o1).$init(o2);
                    ((api.l1.a$a) self).e = o1;
                    o2 = api.android.content.IntentFilter.$allocate();
                    ((api.android.content.IntentFilter) o2).$init();
                    o3 = "android.intent.action.CLOSE_SYSTEM_DIALOGS";
                    ((api.android.content.IntentFilter) o2).addAction(o3);
                    o3 = api.m6.E.a;
                    i3 = 1;
                    api.B2.i.a(o0, o1, o2, i3);
                    o0 = api.l1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been registered";
                    ((api.F2.a) o0).debug(o1);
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
                    i0 = ((api.l1.a$a) self).f;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.l1.a$a) self).b;
                    i0 = ((api.T0.a) o0).w();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.l1.a$a) self).b;
                    i0 = ((api.T0.a) o0).n1();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.l1.a$a) self).g();
                    block = 5; continue;
                case 4:
                    ((api.l1.a$a) self).i();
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
                    o0 = ((api.l1.a$a) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.l1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered earlier";
                    ((api.F2.a) o0).debug(o1);
                    return;
                case 2:
                    o1 = ((api.l1.a$a) self).a;
                    ((api.android.content.Context) o1).unregisterReceiver(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.l1.a$a) self).e = o0;
                    o0 = api.l1.a.a();
                    o1 = "CloseSystemDialogsReceiver has been unregistered";
                    ((api.F2.a) o0).debug(o1);
                    return;
            }
        }
    }
}
