package lowered.r4;

/** r4.g */
public final class g {
    /** Lr4/g$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Ll4/c; */
    public Object a;
    /** Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r4.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r4.g$a) o0).$init(o1);
        api.r4.g.c = o0;
        o0 = api.C3.q.a;
        o1 = api.r4.g.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.r4.g.d = o0;
        return;
    }

    /** <init>(Ll4/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fileSystemAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r4.g) self).a = arg1;
        arg1 = api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative.$allocate();
        ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) arg1).$init();
        ((api.r4.g) self).b = arg1;
        return;
    }

    /** f(Ljava/util/List;Ljava/lang/String;JJZ)Z */
    public static int f(Object arg1, Object arg2, long arg3, long arg4, int arg5) throws Throwable {
        int iA0 = 0;
        iA0 = api.r4.g.m(arg1, arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** g(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function2;Lr4/g;Ll4/a;Ljava/lang/String;JJZ)Z */
    public static int g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6, long arg7, int arg8) throws Throwable {
        int iA0 = 0;
        iA0 = api.r4.g.l(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return iA0;
    }

    /** h(Lkotlin/jvm/functions/Function1;D)V */
    public static void h(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        api.r4.g.q(arg1, Double.longBitsToDouble(bits1));
        return;
    }

    /** i(Lr4/g;)Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.r4.g) arg1).b;
        return arg1;
    }

    /** l(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function2;Lr4/g;Ll4/a;Ljava/lang/String;JJZ)Z */
    public static int l(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6, long arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0;
        long l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o11 = arg5;
                    o4 = "$continueIteration";
                    api.kotlin.jvm.internal.p.g(arg1, o4);
                    o4 = "$onEntry";
                    api.kotlin.jvm.internal.p.g(arg2, o4);
                    o4 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg3, o4);
                    o4 = "$descriptor";
                    api.kotlin.jvm.internal.p.g(o3, o4);
                    o4 = "path";
                    api.kotlin.jvm.internal.p.g(o11, o4);
                    i4 = ((api.kotlin.jvm.internal.D) o0).e;
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o12 = api.r4.i.$allocate();
                    o4 = o12;
                    o5 = arg5;
                    i6 = arg8;
                    l7 = arg6;
                    l9 = arg7;
                    ((api.r4.i) o4).$init(o5, i6, l7, l9);
                    o4 = api.r4.g$c.$allocate();
                    ((api.r4.g$c) o4).$init(arg3, o3, o11);
                    o1 = ((api.kotlin.jvm.functions.Function2) arg2).invoke(o12, o4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    ((api.kotlin.jvm.internal.D) o0).e = i1;
                    return i1;
            }
        }
    }

    /** m(Ljava/util/List;Ljava/lang/String;JJZ)Z */
    public static int m(Object arg1, Object arg2, long arg3, long arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, iA0 = 0;
        long l4 = 0L, l6 = 0L;
        o0 = "$entries";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "path";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.r4.i.$allocate();
        o1 = o0;
        o2 = arg2;
        i3 = arg5;
        l4 = arg3;
        l6 = arg4;
        ((api.r4.i) o1).$init(o2, i3, l4, l6);
        ((api.java.util.List) arg1).add(o0);
        iA0 = 1;
        return iA0;
    }

    /** q(Lkotlin/jvm/functions/Function1;D)V */
    public static void q(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA1 = null;
        o0 = "$callback";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits1));
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA1);
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zipPath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "entryPath";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 15; continue; }
                case 1:
                    i0 = api.N8.o.y(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    try {
                        o0 = ((api.r4.g) self).a;
                        o0 = ((api.l4.c) o0).v(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    try {
                        o2 = ((api.r4.g) self).b;
                        i3 = ((api.l4.a) o0).getValue();
                        o2 = ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) o2).nativeReadEntry(i3, arg2);
                        o3 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        api.r7.a.a(o0, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    o1 = o2;
                    block = 15; continue;
                case 9:
                    o0 = caughtError;
                    block = 14; continue;
                case 10:
                    o2 = caughtError;
                case 11:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o3 = caughtError;
                case 13:
                    try {
                        api.r7.a.a(o0, o2);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    o2 = api.r4.g.d;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Exception while reading ZIP entry: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = "/";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o2).error(arg1, o0);
                case 15:
                    return o1;
            }
        }
    }

    /** b(Ljava/util/List;Landroid/net/Uri;Lr4/h;Lkotlin/jvm/functions/Function1;)Z */
    public static int b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zippables";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "compression";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.r4.g) self).k(arg1);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i2 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) arg1).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.r4.k.class);
                        o4 = api.r4.l.a;
                        o3 = ((api.r4.k) o3).a();
                        i3 = ((api.r4.l) o4).a(o3);
                        if (i3 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.Collection) o1).add(o2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.java.util.List) o1).isEmpty();
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = api.r4.g.d;
                        arg3 = "ZIP operation failed: No files to zip";
                        ((api.C3.n) arg1).warn(arg3);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.r4.g) self).a;
                        arg1 = ((api.l4.c) arg1).u(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    if (arg1 == null) { block = 26; continue; }
                case 10:
                    try {
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i3 = api.f7.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.r4.k.class);
                        o3 = ((api.r4.g) self).p(o3);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg3 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o1 = new api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry[i0];
                        o1 = ((api.java.util.Collection) o2).toArray(o1);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry[].class);
                        o2 = api.r4.j.$allocate();
                        ((api.r4.j) o2).$init(arg1);
                        i3 = 0;
                        o3 = null;
                        if (arg4 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o4 = api.r4.d.$allocate();
                        ((api.r4.d) o4).$init(arg4);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        arg4 = ((api.r4.g) self).b;
                        iA3 = ((api.r4.g) self).o(arg3);
                        iA3 = ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) arg4).b(o1, iA3, o2, o4);
                        arg4 = "ZIP (URI)";
                        l1 = ((api.r4.j) o2).a();
                        o1 = api.java.lang.Long.valueOf(l1);
                        ((api.r4.g) self).n(arg4, iA3, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    if (iA3 != 0) { block = 20; continue; }
                case 19:
                    iA3 = 1;
                    block = 21; continue;
                case 20:
                    iA3 = i0;
                case 21:
                    try {
                        api.q7.c.a(arg1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    i0 = iA3;
                    block = 29; continue;
                case 23:
                    try {
                        throw (Throwable) arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    arg4 = caughtError;
                case 25:
                    try {
                        api.q7.c.a(arg1, arg3);
                        throw (Throwable) arg4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        arg1 = api.r4.g.d;
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        arg4 = "Failed to create output stream for URI: ";
                        ((api.java.lang.StringBuilder) arg3).append(arg4);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.C3.n) arg1).error(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    return i0;
                case 28:
                    arg3 = api.r4.g.d;
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o1 = "Failed to create ZIP archive with URI: ";
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.C3.n) arg3).error(arg2, arg1);
                case 29:
                    return i0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zipPath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        o2 = ((api.r4.g) self).a;
                        o2 = ((api.l4.c) o2).v(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    try {
                        o3 = ((api.r4.g) self).b;
                        i4 = ((api.l4.a) o2).getValue();
                        o5 = api.r4.f.$allocate();
                        ((api.r4.f) o5).$init(o0);
                        ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) o3).a(i4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        api.r7.a.a(o2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    o1 = o0;
                    block = 14; continue;
                case 8:
                    o0 = caughtError;
                    block = 13; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o3 = caughtError;
                case 12:
                    try {
                        api.r7.a.a(o2, o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    o2 = api.r4.g.d;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Exception while listing ZIP entries: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o2).error(arg1, o0);
                case 14:
                    return o1;
            }
        }
    }

    /** d(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "zipPath";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "onEntry";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    try {
                        o0 = ((api.r4.g) self).a;
                        o0 = ((api.l4.c) o0).v(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    try {
                        o2 = api.kotlin.jvm.internal.D.$allocate();
                        ((api.kotlin.jvm.internal.D) o2).$init();
                        i3 = 1;
                        ((api.kotlin.jvm.internal.D) o2).e = i3;
                        o4 = api.r4.e.$allocate();
                        ((api.r4.e) o4).$init(o2, arg2, self, o0);
                        arg2 = ((api.r4.g) self).b;
                        i2 = ((api.l4.a) o0).getValue();
                        iA2 = ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) arg2).a(i2, o4);
                        o2 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    try {
                        api.r7.a.a(o0, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    if (iA2 != 0) { block = 16; continue; }
                case 9:
                    i1 = i3;
                    block = 16; continue;
                case 10:
                    arg2 = caughtError;
                    block = 15; continue;
                case 11:
                    arg2 = caughtError;
                case 12:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    o2 = caughtError;
                case 14:
                    try {
                        api.r7.a.a(o0, arg2);
                        throw (Throwable) o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    o0 = api.r4.g.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Exception while iterating ZIP entries: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(arg1, arg2);
                case 16:
                    return i1;
            }
        }
    }

    /** e(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lr4/h;Lkotlin/jvm/functions/Function1;)Z */
    public static int e(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "directoryPath";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "destination";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "pathInZip";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "compression";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = api.r4.k$a.$allocate();
        ((api.r4.k$a) o0).$init(arg1, arg3);
        arg1 = api.f7.q.e(o0);
        iA1 = ((api.r4.g) self).b(arg1, arg2, arg4, arg5);
        return iA1;
    }

    /** j(Ll4/e;Ljava/lang/String;)Ljava/util/List; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    try {
                        o1 = ((api.r4.g) self).a;
                        o1 = ((api.l4.c) o1).r(arg1);
                        o1 = ((api.java.util.List) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.l4.e.class);
                        o3 = ((api.l4.e) o2).c();
                        i4 = api.N8.o.y(o3);
                        i4 = i4 ^ 1;
                        if (i4 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    try {
                        i3 = 0;
                        o3 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 6:
                    try {
                        if (o3 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    try {
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.java.lang.CharSequence) arg2).length();
                        if (i4 != 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(arg2);
                        o5 = "/";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o4 = api.r4.l.a;
                        i4 = ((api.r4.l) o4).a(o3);
                        if (i4 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o2 = api.r4.g.d;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping unsafe path: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o2).warn(o3);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg2 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.r4.g) self).a;
                        i4 = ((api.l4.c) o4).i(o2);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.r4.g) self).j(o2, o3);
                        ((api.java.util.List) o0).addAll(o2);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.r4.g) self).a;
                        l4 = ((api.l4.c) o4).q(o2);
                        l6 = 0L;
                        i4 = Long.compare(l4, l6);
                        if (i4 < 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o4 = api.r4.k$b.$allocate();
                        o2 = ((api.l4.e) o2).a();
                        ((api.r4.k$b) o4).$init(o2, o3);
                        ((api.java.util.List) o0).add(o4);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        o3 = api.r4.g.d;
                        o2 = ((api.l4.e) o2).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping inaccessible file: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o3).warn(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    block = 2; continue;
                case 20:
                    o1 = api.r4.g.d;
                    arg1 = ((api.l4.e) arg1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error processing directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(arg1, arg2);
                case 21:
                    return o0;
            }
        }
    }

    /** k(Ljava/util/List;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.r4.k.class);
                    i2 = (o1 instanceof api.r4.k$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 4:
                    i2 = (o1 instanceof api.r4.k$c ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.r4.k$a ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.r4.k$a.class);
                    o3 = ((api.r4.k$a) o2).b();
                    i3 = api.N8.o.y(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.r4.g.d;
                    o2 = "Skipping directory with empty path";
                    ((api.C3.n) o1).warn(o2);
                    block = 1; continue;
                case 9:
                    o3 = ((api.r4.g) self).a;
                    o4 = ((api.r4.k$a) o2).b();
                    o3 = ((api.l4.c) o3).k(o4);
                    o4 = ((api.r4.g) self).a;
                    i4 = ((api.l4.c) o4).o(o3);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    o1 = api.r4.g.d;
                    o2 = ((api.r4.k$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-existent directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).warn(o2);
                    block = 1; continue;
                case 11:
                    o4 = ((api.r4.g) self).a;
                    i4 = ((api.l4.c) o4).i(o3);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o1 = api.r4.g.d;
                    o2 = ((api.r4.k$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).warn(o2);
                    block = 1; continue;
                case 13:
                    o1 = ((api.r4.k) o1).a();
                    o1 = ((api.r4.g) self).j(o3, o1);
                    ((api.java.util.List) o0).addAll(o1);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** n(Ljava/lang/String;ILjava/lang/Long;)V */
    public static void n(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 8; continue; }
                case 1:
                    iA3 = 2;
                    if (arg2 == iA3) { block = 7; continue; }
                case 2:
                    iA3 = 4;
                    if (arg2 == iA3) { block = 6; continue; }
                case 3:
                    iA3 = 99;
                    if (arg2 == iA3) { block = 5; continue; }
                case 4:
                    arg3 = api.r4.g.d;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " failed: Unexpected error code ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.n) arg3).error(arg1);
                    block = 12; continue;
                case 5:
                    oA2 = api.r4.g.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Unknown error";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) oA2).error(arg1);
                    block = 12; continue;
                case 6:
                    oA2 = api.r4.g.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Invalid input";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) oA2).error(arg1);
                    block = 12; continue;
                case 7:
                    oA2 = api.r4.g.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Write failed";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.C3.n) oA2).error(arg1);
                    block = 12; continue;
                case 8:
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " completed successfully, bytes written: ";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg3);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 11; continue;
                case 10:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " completed successfully";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 11:
                    oA2 = api.r4.g.d;
                    ((api.C3.n) oA2).j(arg1);
                case 12:
                    return;
            }
        }
    }

    /** o(Lr4/h;)I */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r4.g$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 8; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    i0 = 9;
                    block = 8; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    i0 = 6;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return i0;
            }
        }
    }

    /** p(Lr4/k;)Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.r4.k$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    o2 = ((api.r4.k) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.r4.k$b.class);
                    arg1 = ((api.r4.k$b) arg1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o0).$init(i3, o2, arg1, o1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.r4.k$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.r4.k$c.class);
                    o0 = ((api.r4.k$c) o0).b();
                    o0 = api.N8.o.u(o0);
                    o2 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    i3 = 1;
                    arg1 = ((api.r4.k) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o2).$init(i3, arg1, o1, o0);
                    o0 = o2;
                case 4:
                    return o0;
                case 5:
                    iA1 = (arg1 instanceof api.r4.k$a ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.r4.g.d;
                    o0 = "Directory should be expanded before conversion";
                    ((api.C3.n) arg1).error(o0);
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
