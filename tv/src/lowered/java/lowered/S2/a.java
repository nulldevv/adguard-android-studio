package lowered.S2;

/** S2.a */
public abstract class a {
    /** LS2/v; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Ljava/nio/charset/Charset; */
    public Object d;
    public String e;
    /** Ljava/net/URL; */
    public Object f;
    public int g;
    public int h;
    public boolean i;
    public String j;
    public String k;
    public String l;
    public String m;

    /** C()V */
    public abstract void C();

    /** k()V */
    public abstract void k();

    /** <init>(Ljava/lang/Class;La3/a;La3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "clazz";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.S2.v.$allocate();
        ((api.S2.v) o0).$init(arg1, arg2, arg3);
        ((api.S2.a) self).b = o0;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.S2.a) self).c = arg1;
        arg1 = api.java.nio.charset.StandardCharsets.UTF_8;
        arg2 = "UTF_8";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        ((api.S2.a) self).d = arg1;
        iA1 = 10000;
        ((api.S2.a) self).g = iA1;
        ((api.S2.a) self).h = iA1;
        arg1 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_9_5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.85 Safari/537.36";
        ((api.S2.a) self).j = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;La3/a;La3/c;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.S2.a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** n(LS2/a;Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;ILjava/lang/Object;)V */
    public static void n(Object arg1, Object arg2, Object arg3, Object arg4, long arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int iA4 = 0, iA8 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg8 != null) { block = 6; continue; }
                case 1:
                    iA8 = arg7 & 8;
                    if (iA8 == 0) { block = 3; continue; }
                case 2:
                    arg5 = 0L;
                case 3:
                    l4 = arg5;
                    iA4 = arg7 & 16;
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    arg6 = ((api.S2.a) arg1).d;
                case 5:
                    o6 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    ((api.S2.a) o0).m(o1, o2, o3, l4, o6);
                    return;
                case 6:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: checkOnlyOnSuccess";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** A(Z)LS2/a; */
    public static Object A(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).i = arg1;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, oA1);
        return self;
    }

    /** B(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection; */
    public static Object B(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.java.net.URL) arg1).openConnection();
                    o0 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                    api.kotlin.jvm.internal.p.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.net.HttpURLConnection.class);
                    o0 = "Accept-Encoding";
                    o1 = "gzip";
                    o0 = api.m6.t.a(o0, o1);
                    o0 = new api.m6.n[] {(api.m6.n) o0};
                    o0 = api.n6.L.l(o0);
                    ((api.S2.a) self).i(arg1, o0);
                    i0 = ((api.S2.a) self).g;
                    ((api.java.net.URLConnection) arg1).setReadTimeout(i0);
                    i0 = ((api.S2.a) self).h;
                    ((api.java.net.URLConnection) arg1).setConnectTimeout(i0);
                    ((api.java.net.URLConnection) arg1).connect();
                    o0 = ((api.S2.a) self).b;
                    i1 = ((api.java.net.HttpURLConnection) arg1).getResponseCode();
                    ((api.S2.v) o0).k(i1);
                    o0 = ((api.S2.a) self).b;
                    i0 = ((api.S2.v) o0).c();
                    i1 = 400;
                    if (i1 > i0) { block = 5; continue; }
                case 1:
                    i2 = 600;
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    arg2 = api.java.io.IOException.$allocate();
                    iA1 = ((api.java.net.HttpURLConnection) arg1).getResponseCode();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Response status is ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.io.IOException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 5:
                    i2 = 301;
                    if (i2 > i0) { block = 8; continue; }
                case 6:
                    if (i0 >= i1) { block = 8; continue; }
                case 7:
                    o0 = "Location";
                    o0 = ((api.java.net.URLConnection) arg1).getHeaderField(o0);
                    ((api.java.net.HttpURLConnection) arg1).disconnect();
                    arg1 = api.java.net.URL.$allocate();
                    ((api.java.net.URL) arg1).$init(o0);
                    arg1 = ((api.S2.a) self).B(arg1, arg2, arg3);
                    return arg1;
                case 8:
                    iA2 = 204;
                    if (i0 != iA2) { block = 10; continue; }
                case 9:
                    ((api.java.net.HttpURLConnection) arg1).disconnect();
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** D(I)LS2/a; */
    public static Object D(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).g = arg1;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, oA1);
        return self;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).b;
                    i0 = ((api.S2.v) o0).c();
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.S2.a) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.R2.a.b;
                    o1 = ((api.R2.a$a) o1).a();
                    o0 = ((api.R2.a) o1).d(o0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.S2.a) self).q();
                    o2 = api.V7.k.$allocate();
                    o3 = ".*\\://?([^\\/]+)";
                    ((api.V7.k) o2).$init(o3);
                    o1 = ((api.V7.k) o2).h(o1, o0);
                    ((api.S2.a) self).F(o1);
                    o1 = api.S2.l.a;
                    o1 = ((api.S2.l$a) o1).b();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Retrying with fallback ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).debug(o0);
                    i0 = 1;
                    return i0;
                case 9:
                    return i2;
            }
        }
    }

    /** F(Ljava/lang/String;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.S2.a) self).e = arg1;
        return;
    }

    /** G(Ljava/net/URL;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.S2.a) self).f = arg1;
        return;
    }

    /** H(I)LS2/a; */
    public static Object H(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.S2.a) self).h = arg1;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, oA1);
        return self;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S2.a) self).l();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.S2.a) self).C();
                case 2:
                    i0 = ((api.S2.a) self).E();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.S2.a) self).b;
                    ((api.S2.v) o0).e();
                    ((api.S2.a) self).C();
                case 4:
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)LS2/r; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S2.a) self).p(arg1);
        return arg1;
    }

    /** b(Z)LS2/r; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).A(arg1);
        return oA1;
    }

    /** c(Ljava/lang/String;)LS2/r; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S2.a) self).j(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)LS2/r; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.S2.a) self).g(arg1, arg2);
        return arg1;
    }

    /** e(I)LS2/r; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).H(arg1);
        return oA1;
    }

    /** f(I)LS2/r; */
    public static Object f(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.S2.a) self).D(arg1);
        return oA1;
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)LS2/a; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.S2.a) self).c;
        ((api.java.util.Map) o0).put(arg1, arg2);
        arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, arg1);
        return self;
    }

    /** h(Ljava/net/HttpURLConnection;Ljava/lang/String;Ljava/lang/String;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).c;
                    o0 = ((api.java.util.Map) o0).keySet();
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.java.net.URLConnection) arg1).setRequestProperty(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** i(Ljava/net/HttpURLConnection;Ljava/util/Map;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "defaultHeaders";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "User-Agent";
                    o1 = ((api.java.util.Map) arg2).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.S2.a) self).t();
                    ((api.java.util.Map) arg2).put(o0, o1);
                case 2:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.S2.a) self).h(arg1, o1, o0);
                    block = 3; continue;
                case 5:
                    arg2 = ((api.S2.a) self).c;
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.java.net.URLConnection) arg1).setRequestProperty(o1, o0);
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** j(Ljava/lang/String;)LS2/a; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "baseUrl";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.S2.a) self).F(arg1);
        arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, arg1);
        return self;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.S2.a) self).k();
                        o1 = api.java.net.URL.$allocate();
                        o2 = ((api.S2.a) self).q();
                        ((api.java.net.URL) o1).$init(o2);
                        ((api.S2.a) self).G(o1);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.m6.D error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = 1;
                    block = 7; continue;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o2 = ((api.S2.a) self).b;
                    o3 = api.S2.b.$allocate();
                    ((api.S2.b) o3).$init(o1);
                    ((api.S2.v) o2).h(o3);
                    block = 7; continue;
                case 6:
                    o2 = ((api.S2.a) self).b;
                    ((api.S2.v) o2).h(o1);
                case 7:
                    return i0;
            }
        }
    }

    /** m(Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3, long arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ex";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "logErrorMessage";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "charset";
                    api.kotlin.jvm.internal.p.f(arg5, o0);
                    i0 = ((api.S2.a) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.S2.a) self).b;
                    ((api.S2.v) arg1).h(arg2);
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 14; continue; }
                case 3:
                    try {
                        o1 = api.C2.a.$allocate();
                        arg1 = ((api.java.net.HttpURLConnection) arg1).getErrorStream();
                        o2 = "getErrorStream(...)";
                        api.kotlin.jvm.internal.p.e(arg1, o2);
                        ((api.C2.a) o1).$init(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.S2.a) self).b;
                        arg5 = api.A2.m.a(o1, arg5);
                        ((api.S2.v) arg1).j(arg5);
                        arg1 = api.S2.l.a;
                        arg5 = ((api.S2.a) self).z();
                        ((api.S2.l$a) arg1).c(arg5, o1, arg4);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        api.y6.c.a(o1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 13; continue;
                case 7:
                    arg1 = caughtError;
                    block = 12; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    oA4 = caughtError;
                case 11:
                    try {
                        api.y6.c.a(o1, arg1);
                        throw (Throwable) oA4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    oA4 = api.S2.l.a;
                    oA4 = ((api.S2.l$a) oA4).b();
                    ((api.F2.n) oA4).error(arg3, arg1);
                    arg3 = ((api.S2.a) self).b;
                    ((api.S2.v) arg3).h(arg1);
                case 13:
                    o0 = api.m6.E.a;
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    arg1 = ((api.S2.a) self).b;
                    ((api.S2.v) arg1).h(arg2);
                case 16:
                    return;
            }
        }
    }

    /** o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "closeables";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    api.A2.f.a(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    ((api.java.net.HttpURLConnection) arg1).disconnect();
                case 7:
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;)LS2/a; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fallbackDomain";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.S2.a) self).m = arg1;
        arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.AbstractBuilder";
        api.kotlin.jvm.internal.p.d(self, arg1);
        return self;
    }

    /** q()Ljava/lang/String; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** r()Ljava/nio/charset/Charset; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).d;
        return o0;
    }

    /** s()Ljava/util/Map; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).c;
        return o0;
    }

    /** t()Ljava/lang/String; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S2.r.a;
                    o1 = ((api.S2.r$a) o0).a();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.S2.r$a) o0).b();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    o4 = ((api.S2.a) self).k;
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    o5 = ((api.S2.a) self).l;
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    if (i1 != 0) { block = 10; continue; }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.S2.a) self).j;
                    return o0;
                case 10:
                    o1 = "/";
                    if (i2 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.S2.a) self).l;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 12:
                    o3 = o0;
                    block = 14; continue;
                case 13:
                    o2 = ((api.S2.r$a) o0).a();
                    o0 = ((api.S2.r$a) o0).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    block = 12; continue;
                case 14:
                    try {
                        o0 = "http.agent";
                        o1 = api.java.lang.System.getProperty(o0);
                        if (o1 == null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    try {
                        o2 = " (";
                        i5 = 4;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o0 = api.V7.o.w0(o1, o2, o3, o4, i5, o6);
                        if (o0 == null) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    try {
                        o1 = api.V7.k.$allocate();
                        o2 = "[^!-~\\s]";
                        ((api.V7.k) o1).$init(o2);
                        o2 = "";
                        o0 = ((api.V7.k) o1).f(o0, o2);
                        if (o0 != null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    try {
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 19:
                    try {
                        o0 = ((api.S2.a) self).j;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    block = 22; continue;
                case 21:
                    o1 = api.S2.l.a;
                    o1 = ((api.S2.l$a) o1).b();
                    o2 = "Failed to get \"http.agent\" from system properties";
                    ((api.F2.n) o1).warn(o2, o0);
                    o0 = ((api.S2.a) self).j;
                case 22:
                    return o0;
            }
        }
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).i;
        return i0;
    }

    /** v()LS2/v; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a) self).b;
        return o0;
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).g;
        return i0;
    }

    /** x()LS2/v; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.S2.a) self).I();
                    o0 = ((api.S2.a) self).b;
                    o0 = ((api.S2.v) o0).a();
                    i0 = (o0 instanceof api.S2.b ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.S2.a) self).b;
                    o1 = ((api.S2.a) self).q();
                    ((api.S2.v) o0).l(o1);
                case 2:
                    o0 = ((api.S2.a) self).b;
                    return o0;
            }
        }
    }

    /** y()I */
    public static int y(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a) self).h;
        return i0;
    }

    /** z()Ljava/net/URL; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.a) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
