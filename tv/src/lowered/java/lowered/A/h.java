package lowered.A;

/** A.h */
public final class h {
    /** LA/h$c; */
    public static Object s;
    /** LF2/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object g;
    /** Lt1/n; */
    public Object h;
    /** LI2/e; */
    public Object i;
    /** Lt3/a; */
    public Object j;
    /** Lp2/e; */
    public Object k;
    /** LM/b; */
    public Object l;
    /** LT2/a; */
    public Object m;
    /** La3/c; */
    public Object n;
    /** Lp2/M; */
    public Object o;
    /** Lm6/g; */
    public Object p;
    /** Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser; */
    public Object q;
    /** Ljava/util/HashMap; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A.h$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A.h$c) o0).$init(o1);
        api.A.h.s = o0;
        o0 = api.F2.q.a;
        o1 = api.A.f.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.A.h.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/n;LI2/e;Lt3/a;Lp2/e;LM/b;LT2/a;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        o0 = "userscripts";
        ((api.P2.a) self).$init(o0, arg9);
        ((api.A.h) self).g = arg1;
        ((api.A.h) self).h = arg2;
        ((api.A.h) self).i = arg3;
        ((api.A.h) self).j = arg4;
        ((api.A.h) self).k = arg5;
        ((api.A.h) self).l = arg6;
        ((api.A.h) self).m = arg7;
        ((api.A.h) self).n = arg8;
        ((api.A.h) self).o = arg9;
        arg1 = api.A.h$e.e;
        arg1 = api.m6.h.a(arg1);
        ((api.A.h) self).p = arg1;
        arg1 = api.com.adguard.corelibs.proxy.userscripts.UserscriptParser.$allocate();
        arg2 = api.A.g.$allocate();
        ((api.A.g) arg2).$init(self);
        ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) arg1).$init(arg2);
        ((api.A.h) self).q = arg1;
        arg1 = ((api.p2.M) arg9).getBackground();
        arg2 = api.A.h$a.e;
        ((api.p2.O) arg1).a(arg2);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.A.h) self).r = arg1;
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.A.h.t;
        return o0;
    }

    /** V1(LA/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void V1(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.A.h.g2(arg1, arg2, arg3);
        return;
    }

    /** W1(LA/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LA/b$c; */
    public static Object W1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.A.h) arg1).Y1(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** a2(LA/h;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lp2/r; */
    public static Object a2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.A.h) arg1).Z1(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** g2(LA/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void g2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.t4.x.a;
                    api.kotlin.jvm.internal.p.c(arg2);
                    i0 = ((api.t4.x) o0).h(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = api.android.net.Uri.parse(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    arg1 = ((api.A.h) arg1).j;
                    arg1 = ((api.o3.a) arg1).d(o0);
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    try {
                        api.kotlin.jvm.internal.p.c(arg3);
                        iA1 = 0;
                        arg2 = null;
                        i0 = 2;
                        api.y6.b.b(arg1, arg3, iA1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.y6.c.a(arg1, o1);
                    block = 14; continue;
                case 5:
                    arg2 = caughtError;
                case 6:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    arg3 = caughtError;
                    api.y6.c.a(arg1, arg2);
                    throw (Throwable) arg3;
                case 8:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to open local url ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to parse local url ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    o2 = ((api.A.h) arg1).m;
                    o4 = api.T2.s.$allocate();
                    api.kotlin.jvm.internal.p.c(arg3);
                    ((api.T2.s) o4).$init(arg3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg2;
                    arg1 = api.T2.a$a.d(o2, o3, o4, o5, i6, o7);
                    iA2 = ((api.T2.l) arg1).c();
                    i0 = 200;
                    if (iA2 != i0) { block = 12; continue; }
                case 11:
                    o1 = arg1;
                case 12:
                    if (o1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.T2.l) o1).b();
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = ((api.T2.l) o1).b();
                    ((api.java.io.IOException) arg1).$init$2(arg2);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.io.IOException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Failed to download extension content from ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.h) self).h;
                    o0 = ((api.t1.n) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.A.h) self).d2();
                    i0 = ((api.A.h$b) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.h) self).e2();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.A.a.class);
                    i3 = ((api.A.a) o3).b();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.A.h) self).e2();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.A.a.class);
                    i5 = ((api.A.a) o4).b();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o4 = ((api.A.a) o4).d();
                    o4 = ((api.A.c) o4).e();
                    if (o4 == null) { block = 1; continue; }
                case 4:
                    i4 = api.V7.o.y(o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 20; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A.a.class);
                    o4 = ((api.A.a) o3).d();
                    o4 = ((api.A.c) o4).d();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    o6 = ((api.A.a) o3).d();
                    o6 = ((api.A.c) o6).f();
                    if (o6 != null) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o7 = ((api.A.a) o3).d();
                    o7 = ((api.A.c) o7).c();
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    o3 = ((api.A.a) o3).d();
                    o3 = ((api.A.c) o3).e();
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = api.A.h$d.$allocate();
                    ((api.A.h$d) o5).$init(o4, o6, o7, o3);
                case 18:
                    if (o5 == null) { block = 8; continue; }
                case 19:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 8; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A.h$d.class);
                    o4 = api.A.h$g.$allocate();
                    ((api.A.h$g) o4).$init(self, o3, o0);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 21; continue;
                case 23:
                    o1 = api.A.h$h.$allocate();
                    ((api.A.h$h) o1).$init(o0);
                    o0 = api.n6.q.I0(o2, o1);
                    return o0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.h) self).X1();
        return o0;
    }

    /** X1()LQ/c; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A.h) self).A();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = ((api.A.h) self).e2();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A.a.class);
                    i4 = 0;
                    o4 = null;
                case 3:
                    try {
                        o5 = ((api.A.a) o3).d();
                        o5 = ((api.A.c) o5).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o5 = o4;
                case 6:
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o4 = api.m6.t.a(o3, o5);
                case 9:
                    if (o4 == null) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 11:
                    o1 = ((api.A.h) self).l;
                    o1 = ((api.M.b) o1).c(o2);
                    o2 = api.Q.c.$allocate();
                    ((api.Q.c) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** Y1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LA/b$c; */
    public static Object Y1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.h.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg4);
                    o2 = " downloading";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).debug(o1);
                    o1 = ((api.A.h) self).q;
                    arg1 = api.g.j.a(o1, arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.A.b$c.$allocate();
                    arg3 = api.A.b$b.FileNotDownloaded;
                    ((api.A.b$c) arg1).$init(o1, arg3, arg2);
                    return arg1;
                case 2:
                    arg2 = api.java.lang.Boolean.FALSE;
                    iA2 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "No updates available for extension ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.F2.n) o0).debug(arg1);
                    return o1;
                case 4:
                    arg2 = api.java.lang.Boolean.TRUE;
                    api.kotlin.jvm.internal.p.a(arg1, arg2);
                    iA1 = 2;
                    arg1 = api.A.h.a2(self, arg3, o1, iA1, o1);
                    arg1 = ((api.p2.r) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.A.b$c.class);
                    arg2 = ((api.A.b$c) arg1).c();
                    ((api.F2.n) o0).debug(arg2);
                    arg2 = ((api.A.b$c) arg1).b();
                    if (arg2 == null) { block = 12; continue; }
                case 5:
                    iA2 = api.V7.o.y(arg2);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg2 = ((api.A.h) self).q;
                    arg4 = ((api.A.b$c) arg1).b();
                    i2 = 1;
                    o8 = api.g.j.b(arg2, arg3, arg4, i2, o1);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    o3 = api.A.a.n;
                    o4 = ((api.A.h) self).n;
                    o7 = ((api.A.b$c) arg1).b();
                    l9 = api.java.lang.System.currentTimeMillis();
                    i6 = 1;
                    o5 = arg3;
                    arg2 = ((api.A.a$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    arg1 = "Can\'t create an extension from parameters";
                    ((api.F2.n) o0).debug(arg1);
                    return o1;
                case 11:
                    arg3 = ((api.A.h) self).h;
                    ((api.t1.n) arg3).c(arg2);
                case 12:
                    return arg1;
            }
        }
    }

    /** Z1(Ljava/lang/String;Ljava/lang/String;)Lp2/r; */
    public static Object Z1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.A.h) self).r;
                        o0 = ((api.java.util.HashMap) o0).remove(arg1);
                        o0 = bridge.Runtime.cast(o0, api.p2.r.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 4:
                    try {
                        o0 = api.A.b.$allocate();
                        o2 = ((api.A.h) self).g;
                        o5 = ((api.A.h) self).j;
                        o6 = ((api.A.h) self).m;
                        o1 = o0;
                        o3 = arg1;
                        o4 = arg2;
                        ((api.A.b) o1).$init(o2, o3, o4, o5, o6);
                        arg2 = ((api.A.h) self).o;
                        arg2 = ((api.p2.M) arg2).getBackground();
                        o1 = api.A.h$f.$allocate();
                        ((api.A.h$f) o1).$init(o0);
                        arg2 = api.p2.P.a(arg2, o1);
                        o0 = ((api.A.h) self).r;
                        ((api.java.util.Map) o0).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return arg2;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Z)LA/f$a; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.f$a.$allocate();
                    o1 = ((api.A.h) self).I0();
                    ((api.A.f$a) o0).$init(o1);
                    i1 = ((api.A.h) self).A();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** b2(Ljava/lang/String;Ljava/lang/String;Z)LA/a; */
    public static Object b2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A.h) self).f2(arg1, arg2, arg3);
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.A.h) self).j;
                    arg2 = ((api.o3.a) arg2).q();
                    oA3 = "files";
                    arg2 = ((api.o3.c) arg2).b(oA3);
                    o0 = "userscripts";
                    arg2 = ((api.o3.c) arg2).b(o0);
                    o1 = ((api.A.a) arg1).d();
                    o1 = ((api.A.c) o1).d();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ".meta";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg2 = ((api.o3.c) arg2).b(o1);
                    o1 = ((api.A.h) self).j;
                    o1 = ((api.o3.a) o1).q();
                    oA3 = ((api.o3.c) o1).b(oA3);
                    oA3 = ((api.o3.c) oA3).b(o0);
                    o0 = ((api.A.a) arg1).d();
                    o0 = ((api.A.c) o0).d();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".source";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA3 = ((api.o3.c) oA3).b(o0);
                    o0 = ((api.A.h) self).j;
                    i0 = ((api.o3.a) o0).r(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.A.h) self).j;
                    ((api.o3.a) o0).i(arg2);
                case 3:
                    o0 = ((api.A.h) self).j;
                    i0 = ((api.o3.a) o0).r(oA3);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.A.h) self).j;
                    ((api.o3.a) o0).i(oA3);
                case 5:
                    o0 = ((api.A.h) self).j;
                    o1 = ((api.A.a) arg1).e();
                    ((api.o3.a) o0).l(arg2, o1);
                    arg2 = ((api.A.h) self).j;
                    o0 = ((api.A.a) arg1).f();
                    ((api.o3.a) arg2).l(oA3, o0);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** c2()Ljava/util/List; */
    public static Object c2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.A.h) self).b2(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.A.h) self).b2(o3, o1, i2);
        o0 = new api.A.a[] {(api.A.a) o0, (api.A.a) o1};
        o0 = api.n6.q.r(o0);
        return o0;
    }

    /** d2()LA/h$b; */
    public static Object d2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A.h) self).p;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.A.h$b.class);
        return o0;
    }

    /** e2()Ljava/util/List; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A.h) self).h;
                    o0 = ((api.t1.n) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.A.h) self).c2();
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.A.a.class);
                    o3 = ((api.A.h) self).h;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.t1.n$a.a(o3, o2, i6, i4, o5);
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** f2(Ljava/lang/String;Ljava/lang/String;Z)LA/a; */
    public static Object f2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA3 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.b.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/preset/userscripts/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o3 = ".meta";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o8 = ((api.t4.b) o0).d(o1);
                    i1 = 0;
                    o1 = null;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.A.h.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read meta for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.n) arg1).warn(arg2);
                    return o1;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o2 = ".source";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o7 = ((api.t4.b) o0).d(o2);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.A.h.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read source for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.n) arg1).warn(arg2);
                    return o1;
                case 4:
                    o3 = api.A.a.n;
                    o4 = ((api.A.h) self).n;
                    l9 = api.java.lang.System.currentTimeMillis();
                    o5 = arg1;
                    i6 = arg3;
                    arg1 = ((api.A.a$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    oA3 = api.A.h.t;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to initialize preset extension \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) oA3).warn(arg2);
                case 6:
                    return arg1;
            }
        }
    }
}
