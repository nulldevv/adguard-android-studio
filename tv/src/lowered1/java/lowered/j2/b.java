package lowered.j2;

/** j2.b */
public abstract class b {
    /** Lj2/b$b; */
    public static Object l;
    /** LF2/n; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object c;
    /** Lp2/e; */
    public Object d;
    public String e;
    public String f;
    public String g;
    /** LB6/a; */
    public Object h;
    /** Lp2/M; */
    public Object i;
    /** Lp2/K; */
    public Object j;
    /** Lcom/adguard/kit/integration/b; */
    public Object k;

    /** b2()V */
    public abstract void b2();

    /** c2(BLandroid/os/Bundle;)V */
    public abstract void c2(byte arg1, Object arg2);

    /** e2(B)V */
    public abstract void e2(byte arg1);

    /** f2(B)Landroid/os/Bundle; */
    public abstract Object f2(byte arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j2.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j2.b$b) o0).$init(o1);
        api.j2.b.l = o0;
        o0 = api.F2.q.a;
        o1 = api.j2.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.j2.b.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lp2/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LB6/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "anotherAppPackage";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "prefixForSingleThread";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "nameOfObjectToLog";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "getCachedIntegrationState";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j2.b) self).c = arg1;
        ((api.j2.b) self).d = arg2;
        ((api.j2.b) self).e = arg3;
        ((api.j2.b) self).f = arg4;
        ((api.j2.b) self).g = arg5;
        ((api.j2.b) self).h = arg6;
        ((api.j2.b) self).i = arg7;
        arg3 = ((api.p2.M) arg7).b(arg4);
        ((api.j2.b) self).j = arg3;
        arg4 = api.com.adguard.kit.integration.b.$allocate();
        arg6 = api.j2.b$c.$allocate();
        ((api.j2.b$c) arg6).$init(self);
        ((api.com.adguard.kit.integration.b) arg4).$init(arg1, arg2, arg6, arg7);
        ((api.j2.b) self).k = arg4;
        arg1 = api.j2.b.m;
        arg2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg2).$init();
        ((api.java.lang.StringBuilder) arg2).append(arg5);
        arg4 = " is preparing to initialize...";
        ((api.java.lang.StringBuilder) arg2).append(arg4);
        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
        ((api.F2.n) arg1).info(arg2);
        arg1 = api.j2.b$a.$allocate();
        ((api.j2.b$a) arg1).$init(self);
        ((api.p2.O) arg3).a(arg1);
        return;
    }

    /** O0()LF2/n; */
    public static Object O0() throws Throwable {
        Object o0 = null;
        o0 = api.j2.b.m;
        return o0;
    }

    /** R1(Lj2/b;)Ljava/lang/String; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.j2.b) arg1).g;
        return arg1;
    }

    /** Z1()LF2/n; */
    public static Object Z1() throws Throwable {
        Object o0 = null;
        o0 = api.j2.b.l;
        o0 = ((api.j2.b$b) o0).a();
        return o0;
    }

    /** z0(Lj2/b;)Ljava/lang/String; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.j2.b) arg1).e;
        return arg1;
    }

    /** D0()Lj2/d; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.j2.b.m;
        o1 = "Request \'synchronize integration state\' received";
        ((api.F2.n) o0).info(o1);
        o0 = ((api.j2.b) self).j;
        o1 = api.j2.b$h.$allocate();
        ((api.j2.b$h) o1).$init(self);
        o0 = api.p2.u.a(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.j2.d.class);
        return o0;
    }

    /** S1(Lcom/adguard/kit/integration/Megazord;)Lj2/g; */
    public static Object S1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.j2.g.$allocate();
        ((api.j2.g) o0).$init(arg1);
        return o0;
    }

    /** T1()Lcom/adguard/kit/integration/a; */
    public static Object T1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.adguard.kit.integration.a.$allocate();
        o1 = ((api.j2.b) self).f;
        o2 = api.j2.b$d.$allocate();
        ((api.j2.b$d) o2).$init(self);
        o3 = api.j2.b$e.$allocate();
        ((api.j2.b$e) o3).$init(self);
        o4 = api.j2.b$f.$allocate();
        ((api.j2.b$f) o4).$init(self);
        o5 = ((api.j2.b) self).i;
        o0 = o6;
        ((api.com.adguard.kit.integration.a) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** U1()Z */
    public static int U1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.b.m;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = "IntegrationReceiver";
                        o3 = ((api.j2.b) self).c;
                        o3 = ((api.android.content.Context) o3).getPackageManager();
                        o4 = ((api.j2.b) self).e;
                        i5 = 2;
                        o3 = ((api.android.content.pm.PackageManager) o3).getPackageInfo(o4, i5);
                        if (o3 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.android.content.pm.PackageInfo) o3).receivers;
                        if (o3 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        i4 = java.lang.reflect.Array.getLength(o3);
                        i5 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        i6 = 1;
                        if (i5 >= i4) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o7 = ((Object[]) o3)[i5];
                        o7 = ((api.android.content.pm.ActivityInfo) o7).name;
                        o8 = "name";
                        api.kotlin.jvm.internal.p.e(o7, o8);
                        i6 = api.V7.o.v(o7, o2, i6);
                        if (i6 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o3 = api.j2.b.m;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " not found in AdGuard, it can\'t support integration";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.n) o3).info(o2);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        i5 = i5 + 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        o3 = api.j2.b.m;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = " found in AdGuard, so it supports integration";
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.n) o3).info(o2);
                        return i6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o2 = "No receivers in the AdGuard application";
                        ((api.F2.n) o0).info(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    return i1;
                case 11:
                    o2 = "The error occurred while checking AdGuard supports integration or not";
                    ((api.F2.n) o0).error(o2);
                    return i1;
            }
        }
    }

    /** V1()Lp2/e; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j2.b) self).d;
        return o0;
    }

    /** W1()Lcom/adguard/kit/integration/b; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j2.b) self).k;
        return o0;
    }

    /** X1()Lj2/c; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W2.c.a;
                    o1 = ((api.j2.b) self).c;
                    o2 = ((api.j2.b) self).e;
                    i0 = ((api.W2.c) o0).j(o1, o2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.j2.c$a.b;
                    return o0;
                case 2:
                    o0 = ((api.j2.b) self).e;
                    o0 = ((api.j2.b) self).Y1(o0);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    i0 = ((api.j2.b) self).U1();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.j2.c$e.b;
                    return o0;
                case 5:
                    o0 = api.j2.c$b.b;
                    return o0;
                case 6:
                    o1 = ((api.j2.b) self).c;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    o2 = "getPackageName(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o1 = ((api.j2.b) self).Y1(o1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o0 = api.j2.b.m;
                    o1 = api.j2.c$c.b;
                    o2 = ((api.j2.c) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Integration version for our app is not found, very strange, let\'s answer \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o0).error(o2);
                    return o1;
                case 8:
                    i2 = api.kotlin.jvm.internal.p.a(o1, o0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.j2.c$d.b;
                    block = 13; continue;
                case 10:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i1 <= i0) { block = 12; continue; }
                case 11:
                    o0 = api.j2.c$e.b;
                    block = 13; continue;
                case 12:
                    o0 = api.j2.c$f.b;
                case 13:
                    return o0;
            }
        }
    }

    /** Y1(Ljava/lang/String;)Ljava/lang/Integer; */
    public static Object Y1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.j2.b.m;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.j2.b) self).c;
                        o2 = ((api.android.content.Context) o2).getPackageManager();
                        i3 = 128;
                        o2 = ((api.android.content.pm.PackageManager) o2).getApplicationInfo(arg1, i3);
                        o2 = ((api.android.content.pm.ApplicationInfo) o2).metaData;
                        o3 = "com.adguard.integration.version";
                        i4 = -1;
                        i2 = ((api.android.os.BaseBundle) o2).getInt(o3, i4);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        iA1 = ((api.java.lang.Number) o2).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (iA1 != i4) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting the integration version for \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).error(arg1);
                case 6:
                    return o1;
            }
        }
    }

    /** a2()Lp2/K; */
    public static Object a2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.j2.b) self).j;
        return o0;
    }

    /** d2(Ljava/lang/String;ZLjava/lang/String;)V */
    public static void d2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "action";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = api.j2.b.m;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Request \'react to package event\' received, packageName: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        o2 = "; appReplaced: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$3(arg2);
        o2 = "; action: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg3);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.n) o0).info(o1);
        o0 = ((api.j2.b) self).j;
        o1 = api.j2.b$g.$allocate();
        ((api.j2.b$g) o1).$init(arg1, self, arg2, arg3);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** g2()Lj2/d; */
    public static Object g2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.j2.b.m;
                    o1 = "Request \'synchronize integration state internal\' received, let\'s do it";
                    ((api.F2.n) o0).info(o1);
                    o1 = ((api.j2.b) self).X1();
                    i2 = (o1 instanceof api.j2.c$d ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    block = 12; continue;
                case 2:
                    i2 = (o1 instanceof api.j2.c$f ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.j2.d$i.b;
                    block = 12; continue;
                case 4:
                    i2 = (o1 instanceof api.j2.c$e ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.j2.d$h.b;
                    block = 12; continue;
                case 6:
                    i2 = (o1 instanceof api.j2.c$c ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.j2.d$f.b;
                    block = 12; continue;
                case 8:
                    i2 = (o1 instanceof api.j2.c$b ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.j2.d$e.b;
                    block = 12; continue;
                case 10:
                    i2 = (o1 instanceof api.j2.c$a ? 1 : 0);
                    if (i2 == 0) { block = 30; continue; }
                case 11:
                    o2 = api.j2.d$a.b;
                case 12:
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.j2.c) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "\'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\', do nothing";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o0).info(o1);
                    return o2;
                case 14:
                    o1 = ((api.j2.b) self).k;
                    o1 = ((api.com.adguard.kit.integration.b) o1).m();
                    if (o1 == null) { block = 29; continue; }
                case 15:
                    o1 = ((api.j2.b) self).S1(o1);
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    block = 29; continue;
                case 17:
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.j2.g) o1).a(i2);
                    o2 = api.j2.a.IntegrationEnabled;
                    o2 = ((api.j2.a) o2).getKey();
                    o1 = api.A2.c.b(o1, o2);
                    if (o1 != null) { block = 23; continue; }
                case 18:
                    o1 = ((api.j2.b) self).h;
                    o1 = ((api.B6.a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o1 = api.j2.d$d.b;
                    block = 27; continue;
                case 20:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = api.j2.d$c.b;
                    block = 27; continue;
                case 22:
                    o1 = api.j2.d$g.b;
                    o2 = "Cached state doesn\'t contain info about the integration state";
                    ((api.F2.n) o0).warn(o2);
                    block = 27; continue;
                case 23:
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.j2.d$d.b;
                    block = 27; continue;
                case 25:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    if (i1 == 0) { block = 28; continue; }
                case 26:
                    o1 = api.j2.d$c.b;
                case 27:
                    o2 = "Integration state synchronization is finished";
                    ((api.F2.n) o0).info(o2);
                    return o1;
                case 28:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
                case 29:
                    o1 = api.j2.d$b.$allocate();
                    o2 = "Megazord not found, do nothing";
                    ((api.j2.d$b) o1).$init(o2);
                    o2 = ((api.j2.d) o1).a();
                    ((api.F2.n) o0).warn(o2);
                    return o1;
                case 30:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
