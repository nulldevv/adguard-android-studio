package lowered.C;

/** C.h */
public final class h {
    /** LC/h$c; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** Landroid/content/Context; */
    public Object g;
    /** LE1/n; */
    public Object h;
    /** LF3/e; */
    public Object i;
    /** Lq4/a; */
    public Object j;
    /** Lm3/e; */
    public Object k;
    /** LQ/b; */
    public Object l;
    /** LQ3/a; */
    public Object m;
    /** LX3/c; */
    public Object n;
    /** Lm3/N; */
    public Object o;
    /** Le7/g; */
    public Object p;
    /** Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser; */
    public Object q;
    /** Ljava/util/HashMap; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C.h$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C.h$c) o0).$init(o1);
        api.C.h.s = o0;
        o0 = api.C3.q.a;
        o1 = api.C.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.C.h.t = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/n;LF3/e;Lq4/a;Lm3/e;LQ/b;LQ3/a;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        o0 = "userscripts";
        ((api.M3.a) self).$init(o0, arg9);
        ((api.C.h) self).g = arg1;
        ((api.C.h) self).h = arg2;
        ((api.C.h) self).i = arg3;
        ((api.C.h) self).j = arg4;
        ((api.C.h) self).k = arg5;
        ((api.C.h) self).l = arg6;
        ((api.C.h) self).m = arg7;
        ((api.C.h) self).n = arg8;
        ((api.C.h) self).o = arg9;
        arg1 = api.C.h$e.e;
        arg1 = api.e7.h.b(arg1);
        ((api.C.h) self).p = arg1;
        arg1 = api.com.adguard.corelibs.proxy.userscripts.UserscriptParser.$allocate();
        arg2 = api.C.g.$allocate();
        ((api.C.g) arg2).$init(self);
        ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) arg1).$init(arg2);
        ((api.C.h) self).q = arg1;
        arg1 = ((api.m3.N) arg9).getBackground();
        arg2 = api.C.h$a.e;
        ((api.m3.P) arg1).d(arg2);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.C.h) self).r = arg1;
        return;
    }

    /** C7(LC/h;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lm3/s; */
    public static Object C7(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    arg1 = ((api.C.h) arg1).o7(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** O2(LC/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c; */
    public static Object O2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.C.h) arg1).N6(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** S2(LC/h;)Lm3/e; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.C.h) arg1).k;
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.C.h.t;
        return o0;
    }

    /** e2(LC/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void e2(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.C.h.zb(arg1, arg2, arg3);
        return;
    }

    /** zb(LC/h;Ljava/lang/String;Ljava/io/OutputStream;)V */
    public static void zb(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.x5.y.a;
                    api.kotlin.jvm.internal.p.d(arg2);
                    i0 = ((api.x5.y) o0).h(arg2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    o0 = api.android.net.Uri.parse(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    arg1 = ((api.C.h) arg1).j;
                    arg1 = ((api.l4.c) arg1).c(o0);
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    try {
                        api.kotlin.jvm.internal.p.d(arg3);
                        iA1 = 0;
                        arg2 = null;
                        i0 = 2;
                        api.q7.b.b(arg1, arg3, iA1, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.c.a(arg1, o1);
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
                    api.q7.c.a(arg1, arg2);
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
                    o2 = ((api.C.h) arg1).m;
                    o4 = api.Q3.s.$allocate();
                    api.kotlin.jvm.internal.p.d(arg3);
                    ((api.Q3.s) o4).$init(arg3);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o3 = arg2;
                    arg1 = api.Q3.a$a.d(o2, o3, o4, o5, i6, o7);
                    iA2 = ((api.Q3.l) arg1).c();
                    i0 = 200;
                    if (iA2 != i0) { block = 12; continue; }
                case 11:
                    o1 = arg1;
                case 12:
                    if (o1 == null) { block = 16; continue; }
                case 13:
                    arg1 = ((api.Q3.l) o1).b();
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = ((api.Q3.l) o1).b();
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

    /** A5(LU/c;)V */
    public static void A5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.U.c) arg1).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.C.h) self).V0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.C.h) self).M8(i0);
                case 3:
                    arg1 = ((api.U.c) arg1).b();
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.C.h) self).U8();
                    o0 = api.f7.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    ((api.C.h) self).Ab(o1);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.n.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.C.a.class);
                    o1 = ((api.C.h) self).h;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.E1.n$a.a(o1, o0, i4, i2, o3);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** Aa(LC/i;)V */
    public static void Aa(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extensionsSettingsFromLink";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C.i) arg1).b();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.C.h) self).V0();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.C.h) self).M8(i0);
                case 3:
                    arg1 = ((api.C.i) arg1).a();
                    if (arg1 == null) { block = 10; continue; }
                case 4:
                    o0 = ((api.C.h) self).U8();
                    o0 = api.f7.q.Z0(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    ((api.C.h) self).Ab(o1);
                    block = 5; continue;
                case 7:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.C.a.class);
                    o1 = ((api.C.h) self).h;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.E1.n$a.a(o1, o0, i4, i2, o3);
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** Ab(LC/a;)V */
    public static void Ab(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.h) self).h;
        ((api.E1.n) o0).g0(arg1);
        arg1 = ((api.C.a) arg1).d();
        arg1 = ((api.C.c) arg1).j();
        api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(arg1);
        return;
    }

    /** Bb()V */
    public static void Bb(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C.h) self).wb();
        i0 = ((api.C.h$b) o0).a();
        ((api.C.h) self).M8(i0);
        return;
    }

    /** E4(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/d$c; */
    public static Object E4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.C.h.t;
                    o1 = "Request \'process extension source\' received";
                    ((api.C3.n) o0).info(o1);
                case 1:
                    try {
                        o0 = ((api.C.h) self).q;
                        if (arg2 == null) { block = 3; continue; }
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = 1;
                        block = 4; continue;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o7 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) o0).makeMetaJson(arg2, arg1, arg3, i1);
                        o2 = api.C.a.n;
                        o3 = ((api.C.h) self).n;
                        api.kotlin.jvm.internal.p.d(o7);
                        l8 = api.java.lang.System.currentTimeMillis();
                        i4 = 0;
                        o4 = null;
                        i5 = 1;
                        o6 = arg1;
                        arg1 = ((api.C.a$a) o2).b(o3, o4, i5, o6, o7, l8);
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = api.C.h.t;
                    arg3 = "Exception while trying to parse an extension from source";
                    ((api.C3.n) arg2).warn(arg3, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = api.C.d$c$b.a;
                    return arg1;
                case 9:
                    arg2 = ((api.C.a) arg1).d();
                    arg2 = ((api.C.c) arg2).j();
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    arg2 = "";
                case 11:
                    arg3 = api.N8.d.b;
                    arg2 = ((api.java.lang.String) arg2).getBytes(arg3);
                    arg3 = "getBytes(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    iA3 = 240;
                    if (iA2 <= iA3) { block = 13; continue; }
                case 12:
                    arg1 = api.C.d$c$a.a;
                    return arg1;
                case 13:
                    arg2 = api.C.d$c$c.$allocate();
                    ((api.C.d$c$c) arg2).$init(arg1);
                    return arg2;
                case 14:
                    arg1 = api.C.h.t;
                    arg2 = "Unsupported user style found";
                    ((api.C3.n) arg1).info(arg2);
                    arg1 = api.C.d$c$d.a;
                    return arg1;
            }
        }
    }

    /** I7()Ljava/util/List; */
    public static Object I7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.C.h) self).xb(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.C.h) self).xb(o3, o1, i2);
        o0 = new api.C.a[] {(api.C.a) o0, (api.C.a) o1};
        o0 = api.f7.q.r(o0);
        return o0;
    }

    /** Ka()V */
    public static void Ka(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.h) self).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.C.a.class);
                    o1 = ((api.C.a) o1).d();
                    o1 = ((api.C.c) o1).j();
                    api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.C.h) self).h;
                    ((api.E1.n) o0).a();
                    ((api.C.h) self).Bb();
                    return;
            }
        }
    }

    /** M0(LC/a;Z)V */
    public static void M0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.h) self).h;
        ((api.E1.n) o0).M0(arg1, arg2);
        return;
    }

    /** M8(Z)V */
    public static void M8(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.C.h) self).h;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.n) o0).e(oA1);
        return;
    }

    /** N6(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c; */
    public static Object N6(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C.h.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg4);
                    o2 = " downloading";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(o1);
                    o1 = ((api.C.h) self).q;
                    arg1 = api.g.r.a(o1, arg1, arg2);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.C.b$c.$allocate();
                    arg3 = api.C.b$b.FileNotDownloaded;
                    ((api.C.b$c) arg1).$init(o1, arg3, arg2);
                    return arg1;
                case 2:
                    arg2 = api.java.lang.Boolean.FALSE;
                    iA2 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "No updates available for extension ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    return o1;
                case 4:
                    arg2 = api.java.lang.Boolean.TRUE;
                    api.kotlin.jvm.internal.p.b(arg1, arg2);
                    iA1 = 2;
                    arg1 = api.C.h.C7(self, arg3, o1, iA1, o1);
                    arg1 = ((api.m3.s) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.C.b$c.class);
                    arg2 = ((api.C.b$c) arg1).c();
                    ((api.C3.n) o0).debug(arg2);
                    arg2 = ((api.C.b$c) arg1).b();
                    if (arg2 == null) { block = 12; continue; }
                case 5:
                    iA2 = api.N8.o.y(arg2);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg2 = ((api.C.h) self).q;
                    arg4 = ((api.C.b$c) arg1).b();
                    i2 = 1;
                    o8 = api.g.r.b(arg2, arg3, arg4, i2, o1);
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    o3 = api.C.a.n;
                    o4 = ((api.C.h) self).n;
                    o7 = ((api.C.b$c) arg1).b();
                    l9 = api.java.lang.System.currentTimeMillis();
                    i6 = 1;
                    o5 = arg3;
                    arg2 = ((api.C.a$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    arg1 = "Can\'t create an extension from parameters";
                    ((api.C3.n) o0).debug(arg1);
                    return o1;
                case 11:
                    arg3 = ((api.C.h) self).h;
                    ((api.E1.n) arg3).o1(arg2);
                case 12:
                    return arg1;
            }
        }
    }

    /** O3(LC/a;I)V */
    public static void O3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C.h) self).U8();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = -1;
                    if (arg2 == i1) { block = 2; continue; }
                case 1:
                    if (i0 > arg2) { block = 3; continue; }
                case 2:
                    arg2 = i0;
                case 3:
                    o0 = ((api.C.h) self).h;
                    ((api.E1.n) o0).c(arg1, arg2);
                    return;
            }
        }
    }

    /** R8(Ljava/lang/String;)Z */
    public static int R8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C.h) self).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o2 = ((api.C.a) o2).d();
                    o2 = ((api.C.c) o2).j();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** T9(Ljava/lang/String;Ljava/lang/String;Z)LC/a; */
    public static Object T9(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.C.h) self).xb(arg1, arg2, arg3);
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg2 = ((api.C.h) self).j;
                    arg2 = ((api.l4.c) arg2).s();
                    oA3 = "files";
                    arg2 = ((api.l4.e) arg2).b(oA3);
                    o0 = "userscripts";
                    arg2 = ((api.l4.e) arg2).b(o0);
                    o1 = ((api.C.a) arg1).d();
                    o1 = ((api.C.c) o1).j();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ".meta";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg2 = ((api.l4.e) arg2).b(o1);
                    o1 = ((api.C.h) self).j;
                    o1 = ((api.l4.c) o1).s();
                    oA3 = ((api.l4.e) o1).b(oA3);
                    oA3 = ((api.l4.e) oA3).b(o0);
                    o0 = ((api.C.a) arg1).d();
                    o0 = ((api.C.c) o0).j();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ".source";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA3 = ((api.l4.e) oA3).b(o0);
                    o0 = ((api.C.h) self).j;
                    i0 = ((api.l4.c) o0).o(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.C.h) self).j;
                    ((api.l4.c) o0).g(arg2);
                case 3:
                    o0 = ((api.C.h) self).j;
                    i0 = ((api.l4.c) o0).o(oA3);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.C.h) self).j;
                    ((api.l4.c) o0).g(oA3);
                case 5:
                    o0 = ((api.C.h) self).j;
                    o1 = ((api.C.a) arg1).e();
                    ((api.l4.c) o0).j(arg2, o1);
                    arg2 = ((api.C.h) self).j;
                    o0 = ((api.C.a) arg1).f();
                    ((api.l4.c) arg2).j(oA3, o0);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** U8()Ljava/util/List; */
    public static Object U8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.h) self).h;
                    o0 = ((api.E1.n) o0).b();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.C.h) self).fa();
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o3 = ((api.C.h) self).h;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.E1.n$a.a(o3, o2, i6, i4, o5);
                    block = 2; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** V0()Z */
    public static int V0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.h) self).h;
                    o0 = ((api.E1.n) o0).V0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C.h) self).wb();
                    i0 = ((api.C.h$b) o0).a();
                case 3:
                    return i0;
            }
        }
    }

    /** X9(LC/a;)V */
    public static void X9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.h) self).h;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.E1.n$a.a(o0, arg1, i3, i1, o2);
        return;
    }

    /** b(Z)LC/d$d; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.C.d$d.$allocate();
                    o1 = ((api.C.h) self).z5();
                    ((api.C.d$d) o0).$init(o1);
                    i1 = ((api.C.h) self).V0();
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

    /** fa()Ljava/util/List; */
    public static Object fa(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "adguard-extra";
        i1 = 1;
        o2 = "https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js";
        o0 = ((api.C.h) self).T9(o2, o0, i1);
        o1 = "disable-amp";
        i2 = 0;
        o2 = null;
        o3 = "https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js";
        o1 = ((api.C.h) self).T9(o3, o1, i2);
        o0 = new api.C.a[] {(api.C.a) o0, (api.C.a) o1};
        o0 = api.f7.q.r(o0);
        return o0;
    }

    /** g0(LC/a;)I */
    public static int g0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.C.h) self).U8();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.C.a.class);
                    o2 = ((api.C.a) o2).d();
                    o2 = ((api.C.c) o2).j();
                    o3 = ((api.C.a) arg1).d();
                    o3 = ((api.C.c) o3).j();
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = -1;
                case 6:
                    ((api.C.h) self).Ab(arg1);
                    return i1;
            }
        }
    }

    /** i4(LC/a;)V */
    public static void i4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extension";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.C.h.t;
                    o1 = "Request \'reinstall extension\' received";
                    ((api.C3.n) o0).info(o1);
                    o1 = ((api.C.h) self).i;
                    o1 = ((api.F3.e) o1).a();
                    o1 = ((api.F3.f) o1).a();
                    o2 = api.F3.j.Available;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.C.h) self).k;
                    o1 = api.C.d$b.a;
                    o2 = api.C.d$b.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) arg1).a(o2, o1);
                    arg1 = "No internet, skipping reinstall extension";
                    ((api.C3.n) o0).info(arg1);
                    return;
                case 2:
                    o1 = ((api.C.a) arg1).d();
                    o1 = ((api.C.c) o1).j();
                    api.com.adguard.corelibs.proxy.userscripts.GmStorage.deleteValues(o1);
                    arg1 = ((api.C.a) arg1).d();
                    arg1 = ((api.C.c) arg1).c();
                    if (arg1 == null) { block = 17; continue; }
                case 3:
                    i1 = api.android.webkit.URLUtil.isNetworkUrl(arg1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    arg1 = ((api.C.h) self).y9(arg1);
                    i1 = (arg1 instanceof api.C.d$a$b ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o1 = api.C.d$a$a.a;
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o1 = api.C.d$a$d.a;
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = "Failed to reinstall the extension";
                    ((api.C3.n) o0).warn(arg1);
                    block = 16; continue;
                case 14:
                    i1 = (arg1 instanceof api.C.d$a$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = "Extension successfully reinstalled";
                    ((api.C3.n) o0).info(o1);
                    o0 = ((api.C.h) self).h;
                    arg1 = bridge.Runtime.cast(arg1, api.C.d$a$c.class);
                    arg1 = ((api.C.d$a$c) arg1).a();
                    ((api.E1.n) o0).o1(arg1);
                case 16:
                    return;
                case 17:
                    arg1 = "No download url, skipping download";
                    ((api.C3.n) o0).info(arg1);
                    return;
            }
        }
    }

    /** m9(Ljava/lang/String;)V */
    public static void m9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.h) self).o;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.C.h$i.$allocate();
        ((api.C.h$i) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.U.c.class);
        ((api.C.h) self).A5(arg1);
        return;
    }

    /** o1(LC/a;)V */
    public static void o1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.C.h) self).h;
        ((api.E1.n) o0).o1(arg1);
        return;
    }

    /** o7(Ljava/lang/String;Ljava/lang/String;)Lm3/s; */
    public static Object o7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.C.h) self).r;
                        o0 = ((api.java.util.HashMap) o0).remove(arg1);
                        o0 = bridge.Runtime.cast(o0, api.m3.s.class);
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
                        o0 = api.C.b.$allocate();
                        o2 = ((api.C.h) self).g;
                        o5 = ((api.C.h) self).j;
                        o6 = ((api.C.h) self).m;
                        o1 = o0;
                        o3 = arg1;
                        o4 = arg2;
                        ((api.C.b) o1).$init(o2, o3, o4, o5, o6);
                        arg2 = ((api.C.h) self).o;
                        arg2 = ((api.m3.N) arg2).getBackground();
                        o1 = api.C.h$f.$allocate();
                        ((api.C.h$f) o1).$init(o0);
                        arg2 = api.m3.Q.a(arg2, o1);
                        o0 = ((api.C.h) self).r;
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

    /** s6()LU/c; */
    public static Object s6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C.h) self).V0();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = ((api.C.h) self).U8();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    i4 = 0;
                    o4 = null;
                case 3:
                    try {
                        o5 = ((api.C.a) o3).d();
                        o5 = ((api.C.c) o5).j();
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
                    o4 = api.e7.t.a(o3, o5);
                case 9:
                    if (o4 == null) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 11:
                    o1 = ((api.C.h) self).l;
                    o1 = ((api.Q.b) o1).d(o2);
                    o2 = api.U.c.$allocate();
                    ((api.U.c) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.h) self).s6();
        return o0;
    }

    /** wb()LC/h$b; */
    public static Object wb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C.h) self).p;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C.h$b.class);
        return o0;
    }

    /** xb(Ljava/lang/String;Ljava/lang/String;Z)LC/a; */
    public static Object xb(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA3 = null;
        int i1 = 0, i6 = 0;
        long l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/preset/userscripts/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o3 = ".meta";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o8 = ((api.x5.b) o0).d(o1);
                    i1 = 0;
                    o1 = null;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.C.h.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read meta for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.n) arg1).warn(arg2);
                    return o1;
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o2 = ".source";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o7 = ((api.x5.b) o0).d(o2);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.C.h.t;
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Failed to read source for preset extension ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.n) arg1).warn(arg2);
                    return o1;
                case 4:
                    o3 = api.C.a.n;
                    o4 = ((api.C.h) self).n;
                    l9 = api.java.lang.System.currentTimeMillis();
                    o5 = arg1;
                    i6 = arg3;
                    arg1 = ((api.C.a$a) o3).b(o4, o5, i6, o7, o8, l9);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    oA3 = api.C.h.t;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to initialize preset extension \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) oA3).warn(arg2);
                case 6:
                    return arg1;
            }
        }
    }

    /** y9(Ljava/lang/String;)LC/d$a; */
    public static Object y9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o0 = api.C.h.C7(self, arg1, o1, i0, o1);
                    o0 = ((api.m3.s) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.C.b$c.class);
                    o2 = api.C.h.t;
                    o3 = api.C.h$j.$allocate();
                    ((api.C.h$j) o3).$init(o0);
                    ((api.C3.n) o2).o(o3);
                    o2 = ((api.C.b$c) o0).b();
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    i2 = api.N8.o.y(o2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.C.b$c) o0).b();
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    ((api.C.h) self).yb(arg1);
                    o6 = o1;
                case 5:
                    if (o6 == null) { block = 12; continue; }
                case 6:
                    try {
                        o0 = ((api.C.h) self).q;
                        i2 = 1;
                        o7 = ((api.com.adguard.corelibs.proxy.userscripts.UserscriptParser) o0).makeMetaJson(arg1, o6, o1, i2);
                        if (o7 != null) { block = 8; continue; }
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        block = 12; continue;
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        api.kotlin.jvm.internal.p.d(o7);
                        o2 = api.C.a.n;
                        o3 = ((api.C.h) self).n;
                        l8 = api.java.lang.System.currentTimeMillis();
                        i5 = 1;
                        o4 = arg1;
                        o1 = ((api.C.a$a) o2).b(o3, o4, i5, o6, o7, l8);
                    } catch (caught.api.com.adguard.corelibs.proxy.userscripts.UserscriptParser$UnsupportedUserstyleException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    o0 = caughtError;
                    o1 = api.C.h.t;
                    o2 = "Exception while trying to parse an extension";
                    ((api.C3.n) o1).warn(o2, o0);
                    ((api.C.h) self).yb(arg1);
                    arg1 = api.C.d$a$a.a;
                    return arg1;
                case 11:
                    o0 = api.C.h.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported user style for extension at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    ((api.C.h) self).yb(arg1);
                    arg1 = api.C.d$a$d.a;
                    return arg1;
                case 12:
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    ((api.C.h) self).yb(arg1);
                    arg1 = api.C.d$a$a.a;
                    return arg1;
                case 14:
                    arg1 = ((api.C.a) o1).d();
                    arg1 = ((api.C.c) arg1).j();
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    arg1 = "";
                case 16:
                    o0 = api.N8.d.b;
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    o0 = "getBytes(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 240;
                    if (iA1 <= i0) { block = 18; continue; }
                case 17:
                    arg1 = api.C.d$a$b.a;
                    return arg1;
                case 18:
                    arg1 = api.C.d$a$c.$allocate();
                    ((api.C.d$a$c) arg1).$init(o1);
                    return arg1;
            }
        }
    }

    /** yb(Ljava/lang/String;)V */
    public static void yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.C.h) self).r;
                        ((api.java.util.HashMap) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.C.h) self).U8();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.C.a.class);
                    i5 = ((api.C.a) o4).b();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o4 = ((api.C.a) o4).d();
                    o4 = ((api.C.c) o4).m();
                    if (o4 == null) { block = 1; continue; }
                case 4:
                    i4 = api.N8.o.y(o4);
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
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    o4 = ((api.C.a) o3).d();
                    o4 = ((api.C.c) o4).j();
                    i5 = 0;
                    o5 = null;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    o6 = ((api.C.a) o3).d();
                    o6 = ((api.C.c) o6).n();
                    if (o6 != null) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    o7 = ((api.C.a) o3).d();
                    o7 = ((api.C.c) o7).c();
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    o3 = ((api.C.a) o3).d();
                    o3 = ((api.C.c) o3).m();
                    if (o3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = api.C.h$d.$allocate();
                    ((api.C.h$d) o5).$init(o4, o6, o7, o3);
                case 18:
                    if (o5 == null) { block = 8; continue; }
                case 19:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 8; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 21:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C.h$d.class);
                    o4 = api.C.h$g.$allocate();
                    ((api.C.h$g) o4).$init(self, o3, o0);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 21; continue;
                case 23:
                    o1 = api.C.h$h.$allocate();
                    ((api.C.h$h) o1).$init(o0);
                    o0 = api.f7.q.I0(o2, o1);
                    return o0;
            }
        }
    }

    /** z5()Ljava/util/List; */
    public static Object z5(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.h) self).U8();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.C.a.class);
                    i3 = ((api.C.a) o3).b();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }
}
