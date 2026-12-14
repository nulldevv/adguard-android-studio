package lowered.S2;

/** S2.g */
public final class g {
    /** Ljava/io/OutputStream; */
    public Object n;
    public long o;

    /** <init>(Ljava/io/OutputStream;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = "out";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.S2.c) self).$init();
        ((api.S2.g) self).n = arg1;
        l0 = -1L;
        ((api.S2.g) self).o = l0;
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = ((api.S2.a) self).v();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    api.S2.v.g(o1, i2, i3, o4);
                    o1 = api.S2.l.a;
                    o5 = ((api.S2.l$a) o1).b();
                    o6 = api.t4.x.a;
                    o7 = ((api.S2.a) self).z();
                    o7 = ((api.java.net.URL) o7).$toString();
                    o8 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(o7, o8);
                    o7 = ((api.t4.x) o6).i(o7);
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Start binary downloading from ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.F2.n) o5).debug(o7);
                case 1:
                    try {
                        o5 = ((api.S2.a) self).z();
                        o7 = ((api.S2.a) self).s();
                        o5 = ((api.S2.a) self).B(o5, o7, i3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 2:
                    if (o5 != null) { block = 9; continue; }
                case 3:
                    try {
                        o1 = ((api.S2.l$a) o1).b();
                        o7 = ((api.S2.a) self).z();
                        o7 = ((api.java.net.URL) o7).$toString();
                        api.kotlin.jvm.internal.p.e(o7, o8);
                        o6 = ((api.t4.x) o6).i(o7);
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "Failed to download binary from ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.F2.n) o1).debug(o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o1 = ((api.S2.g) self).n;
                    o0 = new api.java.io.Closeable[i0];
                    ((Object[]) o0)[i2] = o1;
                    ((Object[]) o0)[i3] = o4;
                    ((api.S2.a) self).o(o5, o0);
                    return;
                case 5:
                    o1 = caughtError;
                    o14 = o5;
                    o5 = o4;
                case 6:
                    o4 = o14;
                    block = 35; continue;
                case 7:
                    o1 = caughtError;
                    o14 = o5;
                    o5 = o4;
                case 8:
                    o4 = o14;
                    block = 28; continue;
                case 9:
                    try {
                        o1 = api.C2.a.$allocate();
                        o6 = ((api.java.net.URLConnection) o5).getInputStream();
                        o7 = "getInputStream(...)";
                        api.kotlin.jvm.internal.p.e(o6, o7);
                        ((api.C2.a) o1).$init(o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o4 = "gzip";
                        o6 = "Content-Encoding";
                        o6 = ((api.java.net.URLConnection) o5).getHeaderField(o6);
                        i4 = api.kotlin.jvm.internal.p.a(o4, o6);
                        if (i4 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o4 = api.java.util.zip.GZIPInputStream.$allocate();
                        ((api.java.util.zip.GZIPInputStream) o4).$init(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 16; continue;
                case 13:
                    o4 = caughtError;
                    o14 = o5;
                    o5 = o1;
                    o1 = o4;
                    block = 6; continue;
                case 14:
                    o4 = caughtError;
                    o14 = o5;
                    o5 = o1;
                    o1 = o4;
                    block = 8; continue;
                case 15:
                    o4 = o1;
                case 16:
                    i6 = 4096;
                case 17:
                    try {
                        o6 = new byte[i6];
                        o7 = api.kotlin.jvm.internal.E.$allocate();
                        ((api.kotlin.jvm.internal.E) o7).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        i8 = ((api.java.io.InputStream) o4).read(o6);
                        ((api.kotlin.jvm.internal.E) o7).e = i8;
                        i9 = -1;
                        l10 = 0L;
                        if (i8 == i9) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        l8 = ((api.S2.g) self).o;
                        l12 = -1L;
                        i8 = Long.compare(l8, l12);
                        if (i8 == 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        l8 = ((api.C2.a) o1).o();
                        l12 = ((api.S2.g) self).o;
                        i8 = Long.compare(l8, l12);
                        if (i8 <= 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o6 = ((api.S2.a) self).v();
                        o7 = api.S2.s.$allocate();
                        l8 = ((api.S2.g) self).o;
                        o12 = ((api.S2.a) self).q();
                        ((api.S2.s) o7).$init(l8, o12);
                        ((api.S2.v) o6).h(o7);
                        o6 = api.S2.l.a;
                        o7 = ((api.S2.a) self).z();
                        ((api.S2.l$a) o6).c(o7, o1, l10);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    o1 = ((api.S2.g) self).n;
                    o0 = new api.java.io.Closeable[i0];
                    ((Object[]) o0)[i2] = o1;
                    ((Object[]) o0)[i3] = o4;
                    ((api.S2.a) self).o(o5, o0);
                    return;
                case 23:
                    try {
                        o8 = ((api.S2.g) self).n;
                        i9 = ((api.kotlin.jvm.internal.E) o7).e;
                        ((api.java.io.OutputStream) o8).write(o6, i2, i9);
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        o6 = api.S2.l.a;
                        o7 = ((api.S2.a) self).z();
                        ((api.S2.l$a) o6).c(o7, o1, l10);
                        o1 = ((api.S2.a) self).v();
                        ((api.S2.v) o1).m();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    o1 = ((api.S2.g) self).n;
                    o0 = new api.java.io.Closeable[i0];
                    ((Object[]) o0)[i2] = o1;
                    ((Object[]) o0)[i3] = o4;
                    ((api.S2.a) self).o(o5, o0);
                    block = 34; continue;
                case 26:
                    o1 = caughtError;
                    o5 = o4;
                    block = 35; continue;
                case 27:
                    o1 = caughtError;
                    o5 = o4;
                case 28:
                    try {
                        o6 = api.S2.l.a;
                        o7 = ((api.S2.l$a) o6).b();
                        i7 = ((api.F2.n) o7).d();
                        if (i7 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        o6 = ((api.S2.l$a) o6).b();
                        o7 = api.t4.x.a;
                        o8 = ((api.S2.a) self).q();
                        o7 = ((api.t4.x) o7).i(o8);
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Error downloading from ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o7 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.F2.n) o6).warn(o7, o1);
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o1 = caughtError;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 31:
                    try {
                        o6 = ((api.S2.l$a) o6).b();
                        o7 = api.t4.x.a;
                        o8 = ((api.S2.a) self).q();
                        o7 = ((api.t4.x) o7).i(o8);
                        o8 = ((api.java.lang.Throwable) o1).getMessage();
                        o9 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o9).$init();
                        o10 = "Cannot download from ";
                        ((api.java.lang.StringBuilder) o9).append(o10);
                        ((api.java.lang.StringBuilder) o9).append(o7);
                        o7 = ": ";
                        ((api.java.lang.StringBuilder) o9).append(o7);
                        ((api.java.lang.StringBuilder) o9).append(o8);
                        o7 = ((api.java.lang.StringBuilder) o9).$toString();
                        ((api.F2.n) o6).warn(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 32:
                    try {
                        o6 = ((api.S2.a) self).v();
                        ((api.S2.v) o6).h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 33:
                    o1 = ((api.S2.g) self).n;
                    o0 = new api.java.io.Closeable[i0];
                    ((Object[]) o0)[i2] = o1;
                    ((Object[]) o0)[i3] = o5;
                    ((api.S2.a) self).o(o4, o0);
                case 34:
                    return;
                case 35:
                    o6 = ((api.S2.g) self).n;
                    o0 = new api.java.io.Closeable[i0];
                    ((Object[]) o0)[i2] = o6;
                    ((Object[]) o0)[i3] = o5;
                    ((api.S2.a) self).o(o4, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** J(J)LS2/g; */
    public static Object J(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        ((api.S2.g) self).o = arg1;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.Builder";
        api.kotlin.jvm.internal.p.d(self, oA1);
        return self;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        return;
    }
}
