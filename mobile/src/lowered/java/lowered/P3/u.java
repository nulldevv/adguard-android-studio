package lowered.P3;

/** P3.u */
public final class u {
    /** LP3/u$a; */
    public static Object t;
    public boolean n;
    public String o;
    public String p;
    /** Le7/n; */
    public Object q;
    public String r;
    /** Ljava/util/Map; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.u$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.u$a) o0).$init(o1);
        api.P3.u.t = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;LX3/a;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "clazz";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P3.t) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.P3.u) self).s = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;LX3/a;LX3/c;ILkotlin/jvm/internal/h;)V */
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
                    ((api.P3.u) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l2 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    i11 = 2;
                    i12 = 0;
                    o12 = null;
                    i13 = 1;
                    o0 = api.P3.l.a;
                    o1 = ((api.P3.l$a) o0).b();
                    o2 = api.x5.y.a;
                    o3 = ((api.P3.a) self).z();
                    o3 = ((api.java.net.URL) o3).$toString();
                    o4 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    o2 = ((api.x5.y) o2).i(o3);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Start performing POST request to ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).debug(o2);
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                case 1:
                    try {
                        o4 = ((api.P3.a) self).z();
                        o4 = ((api.java.net.URL) o4).openConnection();
                        o5 = "null cannot be cast to non-null type java.net.HttpURLConnection";
                        api.kotlin.jvm.internal.p.e(o4, o5);
                        o4 = bridge.Runtime.cast(o4, api.java.net.HttpURLConnection.class);
                        o5 = "POST";
                        ((api.java.net.HttpURLConnection) o4).setRequestMethod(o5);
                        ((api.P3.u) o10).L(o4);
                        i5 = ((api.P3.a) self).y();
                        ((api.java.net.URLConnection) o4).setConnectTimeout(i5);
                        i5 = ((api.P3.a) self).w();
                        ((api.java.net.URLConnection) o4).setReadTimeout(i5);
                        ((api.java.net.URLConnection) o4).setDoOutput(i13);
                        ((api.java.net.URLConnection) o4).connect();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 2:
                    try {
                        o5 = ((api.P3.u) o10).o;
                        if (o5 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o5 = ((api.P3.u) o10).q;
                        if (o5 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o6 = o1;
                        block = 19; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        o6 = o1;
                        o16 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o1 = o4;
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        o15 = o1;
                        o16 = o15;
                        l5 = l2;
                        o14 = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o3 = o0;
                        block = 26; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o5 = api.z3.b.$allocate();
                        o6 = ((api.java.net.URLConnection) o4).getOutputStream();
                        o7 = "getOutputStream(...)";
                        api.kotlin.jvm.internal.p.f(o6, o7);
                        ((api.z3.b) o5).$init(o6);
                        o6 = ((api.P3.u) o10).O(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o7 = ((api.P3.u) o10).q;
                        if (o7 == null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        ((api.P3.u) o10).Q(o6);
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = caughtError;
                        o16 = o1;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        o16 = o1;
                        o14 = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o15 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        l5 = l2;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o7 = ((api.P3.u) o10).o;
                        o8 = ((api.P3.a) self).r();
                        api.x3.s.a(o6, o7, o8);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        ((api.P3.u) o10).N(o6);
                        l2 = ((api.z3.b) o5).p();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    try {
                        o5 = ((api.P3.a) self).v();
                        i7 = ((api.java.net.HttpURLConnection) o4).getResponseCode();
                        ((api.P3.v) o5).k(i7);
                        o5 = api.z3.a.$allocate();
                        o7 = ((api.java.net.URLConnection) o4).getInputStream();
                        o8 = "getInputStream(...)";
                        api.kotlin.jvm.internal.p.f(o7, o8);
                        ((api.z3.a) o5).$init(o7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        o1 = ((api.P3.a) self).z();
                        ((api.P3.l$a) o0).c(o1, o5, l2);
                        o0 = ((api.P3.a) self).v();
                        o1 = ((api.P3.a) self).r();
                        o1 = api.x3.m.a(o5, o1);
                        ((api.P3.v) o0).j(o1);
                        o0 = ((api.P3.a) self).v();
                        ((api.P3.v) o0).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    o0 = new api.java.io.Closeable[i11];
                    ((Object[]) o0)[i12] = o6;
                    ((Object[]) o0)[i13] = o5;
                    ((api.P3.a) o10).o(o4, o0);
                    return;
                case 22:
                    o0 = caughtError;
                    o1 = o4;
                    o16 = o5;
                    block = 32; continue;
                case 23:
                    o0 = caughtError;
                    o14 = o4;
                    o16 = o5;
                    block = 15; continue;
                case 24:
                    o0 = caughtError;
                    o6 = o1;
                    o16 = o6;
                    block = 32; continue;
                case 25:
                    o0 = caughtError;
                    o14 = o1;
                    o15 = o14;
                    o16 = o15;
                    block = 16; continue;
                case 26:
                    try {
                        o0 = ((api.P3.a) self).z();
                        o1 = ((api.P3.u) o10).o;
                        if (o1 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 27:
                    try {
                        i1 = ((api.java.lang.String) o1).length();
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 28:
                    try {
                        o0 = caughtError;
                        o1 = o14;
                        o6 = o15;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 29:
                    try {
                        i1 = i12;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 30:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o4 = "Error posting request to ";
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append$2(o0);
                        o0 = ", post data length=";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o4 = ((api.java.lang.StringBuilder) o2).$toString();
                        i8 = 16;
                        i9 = 0;
                        o9 = null;
                        i7 = 0;
                        o7 = null;
                        o1 = self;
                        o2 = o14;
                        api.P3.a.n(o1, o2, o3, o4, l5, o7, i8, o9);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 31:
                    o0 = new api.java.io.Closeable[i11];
                    ((Object[]) o0)[i12] = o15;
                    ((Object[]) o0)[i13] = o16;
                    ((api.P3.a) o10).o(o14, o0);
                    return;
                case 32:
                    o2 = new api.java.io.Closeable[i11];
                    ((Object[]) o2)[i12] = o6;
                    ((Object[]) o2)[i13] = o16;
                    ((api.P3.a) o10).o(o1, o2);
                    throw (Throwable) o0;
            }
        }
    }

    /** J(Ljava/lang/String;Ljava/io/File;)LP3/u; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.e7.n.$allocate();
                    ((api.e7.n) o0).$init(arg1, arg2);
                    ((api.P3.u) self).q = o0;
                    iA1 = 0;
                    arg1 = null;
                    ((api.P3.u) self).r = arg1;
                    arg1 = api.java.util.UUID.randomUUID();
                    arg1 = ((api.java.util.UUID) arg1).$toString();
                    ((api.P3.u) self).p = arg1;
                case 2:
                    arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.p.e(self, arg1);
                    return self;
            }
        }
    }

    /** K(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)LP3/u; */
    public static Object K(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "fileName";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    ((api.P3.u) self).J(arg1, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.P3.u) self).r = arg3;
                case 2:
                    arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.p.e(self, arg1);
                    return self;
            }
        }
    }

    /** L(Ljava/net/HttpURLConnection;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.P3.u) self).q;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = "Cache-Control";
                    o2 = "no-cache";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = "Accept";
                    o2 = "*/*";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = "Expect";
                    o2 = "100-continue";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = ((api.P3.u) self).p;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "multipart/form-data;boundary=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = "application/x-www-form-urlencoded";
                case 3:
                    o2 = "Content-Type";
                    ((api.java.util.Map) o0).put(o2, o1);
                    i1 = ((api.P3.u) self).n;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = "Content-Encoding";
                    o2 = "gzip";
                    ((api.java.util.Map) o0).put(o1, o2);
                case 5:
                    ((api.P3.a) self).i(arg1, o0);
                    return;
            }
        }
    }

    /** M(Ljava/lang/String;Ljava/lang/String;)LP3/u; */
    public static Object M(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P3.u) self).s;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                case 2:
                    arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
                    api.kotlin.jvm.internal.p.e(self, arg1);
                    return self;
            }
        }
    }

    /** N(Ljava/io/OutputStream;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P3.u) self).n;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "null cannot be cast to non-null type java.util.zip.GZIPOutputStream";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.zip.GZIPOutputStream.class);
                    ((api.java.util.zip.GZIPOutputStream) arg1).finish();
                    block = 3; continue;
                case 2:
                    ((api.java.io.OutputStream) arg1).flush();
                case 3:
                    return;
            }
        }
    }

    /** O(Lz3/b;)Ljava/io/OutputStream; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P3.u) self).n;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.zip.GZIPOutputStream.$allocate();
                    ((api.java.util.zip.GZIPOutputStream) o0).$init(arg1);
                    arg1 = o0;
                case 2:
                    return arg1;
            }
        }
    }

    /** P(Ljava/lang/String;)LP3/u; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "postData";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.P3.u) self).o = arg1;
        arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder";
        api.kotlin.jvm.internal.p.e(self, arg1);
        return self;
    }

    /** Q(Ljava/io/OutputStream;)V */
    public static void Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.u) self).q;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.io.File.class);
                    o2 = ((api.P3.u) self).r;
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.io.File) o0).getName();
                case 3:
                    o3 = ((api.P3.u) self).o;
                    o4 = "getBytes(...)";
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o5 = api.N8.d.b;
                    o3 = ((api.java.lang.String) o3).getBytes(o5);
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    ((api.java.io.OutputStream) arg1).write(o3);
                case 5:
                    o3 = ((api.P3.u) self).p;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "\r\n--";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = "\r\n";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = api.N8.d.b;
                    o3 = ((api.java.lang.String) o3).getBytes(o5);
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    ((api.java.io.OutputStream) arg1).write(o3);
                    o3 = api.P3.u.t;
                    o1 = api.P3.u$a.a(o3, o1);
                    api.kotlin.jvm.internal.p.d(o2);
                    o2 = api.P3.u$a.a(o3, o2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o7 = "Content-Disposition: form-data; name=\"";
                    ((api.java.lang.StringBuilder) o3).append(o7);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = "\"; filename=\"";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o1 = "\"\r\n";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = ((api.java.lang.String) o1).getBytes(o5);
                    api.kotlin.jvm.internal.p.f(o1, o4);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    o1 = "Content-Type: application/octet-stream\r\n\r\n";
                    o1 = ((api.java.lang.String) o1).getBytes(o5);
                    api.kotlin.jvm.internal.p.f(o1, o4);
                    ((api.java.io.OutputStream) arg1).write(o1);
                    o0 = api.q7.i.b(o0);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    o0 = ((api.P3.u) self).p;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "--\r\n";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.java.lang.String) o0).getBytes(o5);
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    ((api.java.io.OutputStream) arg1).write(o0);
                    return;
                case 6:
                    arg1 = api.java.io.IOException.$allocate();
                    o0 = "File to be posted is not specified";
                    ((api.java.io.IOException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.u) self).q;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.P3.u) self).s;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o4 = ((api.P3.u) self).p;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "\r\n--";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = "\r\n";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Content-Disposition: form-data; name=\"";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = "\"\r\n\r\n";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 2; continue;
                case 4:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.P3.u) self).o = o0;
                    block = 11; continue;
                case 5:
                    o0 = ((api.P3.u) self).s;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    o0 = api.K5.b.$allocate();
                    ((api.K5.b) o0).$init();
                    o1 = ((api.P3.u) self).o;
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    if (i2 <= 0) { block = 10; continue; }
                case 8:
                    ((api.K5.b) o0).e(o1);
                    i1 = api.N8.o.k1(o1);
                    i2 = 38;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    o1 = api.java.lang.Character.valueOf(i2);
                    ((api.K5.b) o0).e(o1);
                case 10:
                    o1 = api.x5.y.a;
                    o2 = ((api.P3.u) self).s;
                    o0 = ((api.x5.y) o1).b(o2, o0);
                    o0 = ((api.K5.c) o0).$toString();
                    ((api.P3.u) self).o = o0;
                case 11:
                    o0 = ((api.P3.a) self).v();
                    o1 = ((api.P3.u) self).o;
                    ((api.P3.v) o0).i(o1);
                    return;
            }
        }
    }
}
