package lowered.G0;

/** G0.e */
public final class e {
    /** LG0/e$c; */
    public static Object i;
    /** LC3/n; */
    public static Object j;
    /** La1/a; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Ll1/a; */
    public Object c;
    /** LG0/c; */
    public Object d;
    /** LT0/g; */
    public Object e;
    /** Lh/g; */
    public Object f;
    /** Ljava/lang/Object; */
    public Object g;
    /** LS4/e; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G0.e$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G0.e$c) o0).$init(o1);
        api.G0.e.i = o0;
        o0 = api.C3.q.a;
        o1 = api.G0.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.G0.e.j = o0;
        return;
    }

    /** <init>(La1/a;Lcom/adguard/android/management/filtering/a;Ll1/a;LG0/c;LT0/g;Lh/g;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "vpnSettingsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "protectionManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "logLevelManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G0.e) self).a = arg1;
        ((api.G0.e) self).b = arg2;
        ((api.G0.e) self).c = arg3;
        ((api.G0.e) self).d = arg4;
        ((api.G0.e) self).e = arg5;
        ((api.G0.e) self).f = arg6;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.G0.e) self).g = arg1;
        o5 = api.G0.e$a.$allocate();
        ((api.G0.e$a) o5).$init(self);
        arg1 = api.e4.b.class;
        o1 = api.kotlin.jvm.internal.H.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg7;
        ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        arg6 = api.G0.e$b.$allocate();
        ((api.G0.e$b) arg6).$init(self);
        arg1 = api.T0.i.class;
        arg2 = api.kotlin.jvm.internal.H.b(arg1);
        iA3 = 0;
        arg3 = null;
        iA4 = 0;
        arg4 = null;
        iA5 = 1;
        arg1 = arg7;
        ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        arg1 = api.G0.e.j;
        arg2 = "SlowDownNotificationManager has been initialized";
        ((api.C3.n) arg1).debug(arg2);
        return;
    }

    /** a(LG0/e;LT0/i;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.G0.e) arg1).e(arg2);
        return;
    }

    /** b(LG0/e;Le4/b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.G0.e) arg1).f(arg2);
        return;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G0.e$d.DebugLogLevel;
                    o1 = ((api.G0.e) self).a;
                    o1 = ((api.a1.a) o1).l1();
                    o2 = api.com.adguard.android.storage.LogLevel.Debug;
                    i3 = 0;
                    o3 = null;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o3;
                case 3:
                    o1 = api.G0.e$d.PcapCapturing;
                    o2 = ((api.G0.e) self).c;
                    i2 = ((api.l1.a) o2).u2();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o3;
                case 6:
                    o2 = api.G0.e$d.HarCapturing;
                    o4 = ((api.G0.e) self).b;
                    i4 = ((api.com.adguard.android.management.filtering.a) o4).k1();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = o2;
                case 8:
                    o0 = new api.G0.e$d[] {(api.G0.e$d) o0, (api.G0.e$d) o1, (api.G0.e$d) o3};
                    o0 = api.f7.q.r(o0);
                    return o0;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.G0.e) self).c;
        i1 = 0;
        o1 = null;
        ((api.l1.a) o0).z7(i1);
        o0 = ((api.G0.e) self).b;
        ((api.com.adguard.android.management.filtering.a) o0).P8(i1);
        o0 = ((api.G0.e) self).f;
        o1 = api.com.adguard.android.storage.LogLevel.Default;
        ((api.h.g) o0).a(o1);
        return;
    }

    /** e(LT0/i;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.G0.e) self).g;
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        o0 = ((api.G0.e) self).c();
                        o1 = ((api.G0.e) self).e;
                        i1 = ((api.T0.g) o1).y0();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Collection) o0).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.G0.e) self).g(o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.G0.e) self).e;
                        i0 = ((api.T0.g) o0).y0();
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.G0.e) self).h;
                        if (o0 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.G0.e) self).d;
                        ((api.S4.b) o1).k(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.G0.e) self).h = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(arg1);
                    return;
                case 11:
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Le4/b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G0.e) self).g;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.e4.b) arg1).a();
                        o1 = api.z1.p.LogLevel;
                        if (arg1 == o1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.z1.p.WriteHAR;
                        if (arg1 == o1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.z1.p.WritePcap;
                        if (arg1 != o1) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.G0.e) self).c();
                        o1 = ((api.G0.e) self).e;
                        i1 = ((api.T0.g) o1).y0();
                        if (i1 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.java.util.Collection) arg1).isEmpty();
                        i1 = i1 ^ 1;
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.G0.e) self).g(arg1);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.G0.e) self).h;
                        if (arg1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.G0.e) self).d;
                        ((api.S4.b) o1).k(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.G0.e) self).h = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(Ljava/util/List;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = api.G0.e$e.$allocate();
                    ((api.G0.e$e) o3).$init(arg1);
                    o2 = ((api.G0.e) self).h;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G0.e) self).d;
                    o1 = api.G0.a.Protection;
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.S4.f$a.c(o0, o1, o2, o3, o4, i5, o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.G0.e) self).d;
                    o1 = api.G0.a.Protection;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    iA1 = 0;
                    arg1 = null;
                    o2 = o3;
                    o3 = arg1;
                    arg1 = api.S4.f$a.b(o0, o1, o2, o3, i4, o5);
                    ((api.G0.e) self).h = arg1;
                case 3:
                    return;
            }
        }
    }
}
