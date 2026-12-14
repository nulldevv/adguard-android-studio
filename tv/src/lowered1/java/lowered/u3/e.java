package lowered.u3;

/** u3.e */
public final class e {
    /** Lu3/e$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lo3/a; */
    public Object a;
    /** Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.u3.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.u3.e$a) o0).$init(o1);
        api.u3.e.c = o0;
        o0 = api.F2.q.a;
        o1 = api.u3.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.u3.e.d = o0;
        return;
    }

    /** <init>(Lo3/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fileSystemAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.u3.e) self).a = arg1;
        arg1 = api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative.$allocate();
        ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) arg1).$init();
        ((api.u3.e) self).b = arg1;
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;D)V */
    public static void c(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        api.u3.e.i(arg1, Double.longBitsToDouble(bits1));
        return;
    }

    /** i(Lkotlin/jvm/functions/Function1;D)V */
    public static void i(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, oA1 = null;
        o0 = "$callback";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        oA1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(bits1));
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(oA1);
        return;
    }

    /** a(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lu3/f;Lkotlin/jvm/functions/Function1;)Z */
    public static int a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "directoryPath";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "destination";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "pathInZip";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "compression";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = api.u3.h$a.$allocate();
        ((api.u3.h$a) o0).$init(arg1, arg3);
        arg1 = api.n6.q.e(o0);
        iA1 = ((api.u3.e) self).b(arg1, arg2, arg4, arg5);
        return iA1;
    }

    /** b(Ljava/util/List;Landroid/net/Uri;Lu3/f;Lkotlin/jvm/functions/Function1;)Z */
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "compression";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.u3.e) self).e(arg1);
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
                        o3 = bridge.Runtime.cast(o3, api.u3.h.class);
                        o4 = api.u3.i.a;
                        o3 = ((api.u3.h) o3).a();
                        i3 = ((api.u3.i) o4).a(o3);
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
                        arg1 = api.u3.e.d;
                        arg3 = "ZIP operation failed: No files to zip";
                        ((api.F2.n) arg1).warn(arg3);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.u3.e) self).a;
                        arg1 = ((api.o3.a) arg1).s(arg2);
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
                        i3 = api.n6.q.x(o1, i3);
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
                        o3 = bridge.Runtime.cast(o3, api.u3.h.class);
                        o3 = ((api.u3.e) self).h(o3);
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
                        o2 = api.u3.g.$allocate();
                        ((api.u3.g) o2).$init(arg1);
                        i3 = 0;
                        o3 = null;
                        if (arg4 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o4 = api.u3.d.$allocate();
                        ((api.u3.d) o4).$init(arg4);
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
                        arg4 = ((api.u3.e) self).b;
                        iA3 = ((api.u3.e) self).g(arg3);
                        iA3 = ((api.com.adguard.mobile.multikit.common.storage.zip.ZipperNative) arg4).a(o1, iA3, o2, o4);
                        arg4 = "ZIP (URI)";
                        l1 = ((api.u3.g) o2).a();
                        o1 = api.java.lang.Long.valueOf(l1);
                        ((api.u3.e) self).f(arg4, iA3, o1);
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
                        api.y6.c.a(arg1, o3);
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
                        api.y6.c.a(arg1, arg3);
                        throw (Throwable) arg4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        arg1 = api.u3.e.d;
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        arg4 = "Failed to create output stream for URI: ";
                        ((api.java.lang.StringBuilder) arg3).append(arg4);
                        ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                        arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        ((api.F2.n) arg1).error(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    return i0;
                case 28:
                    arg3 = api.u3.e.d;
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o1 = "Failed to create ZIP archive with URI: ";
                    ((api.java.lang.StringBuilder) arg4).append(o1);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.F2.n) arg3).error(arg2, arg1);
                case 29:
                    return i0;
            }
        }
    }

    /** d(Lo3/c;Ljava/lang/String;)Ljava/util/List; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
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
                        o1 = ((api.u3.e) self).a;
                        o1 = ((api.o3.a) o1).c(arg1);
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
                        o2 = bridge.Runtime.cast(o2, api.o3.c.class);
                        o3 = ((api.o3.c) o2).c();
                        i4 = api.V7.o.y(o3);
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
                        o4 = api.u3.i.a;
                        i4 = ((api.u3.i) o4).a(o3);
                        if (i4 != 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    try {
                        o2 = api.u3.e.d;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping unsafe path: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.n) o2).warn(o3);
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
                        o4 = ((api.u3.e) self).a;
                        i4 = ((api.o3.a) o4).t(o2);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o2 = ((api.u3.e) self).d(o2, o3);
                        ((api.java.util.List) o0).addAll(o2);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.u3.e) self).a;
                        l4 = ((api.o3.a) o4).k(o2);
                        l6 = 0L;
                        i4 = Long.compare(l4, l6);
                        if (i4 < 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o4 = api.u3.h$b.$allocate();
                        o2 = ((api.o3.c) o2).a();
                        ((api.u3.h$b) o4).$init(o2, o3);
                        ((api.java.util.List) o0).add(o4);
                        block = 2; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        o3 = api.u3.e.d;
                        o2 = ((api.o3.c) o2).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Skipping inaccessible file: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.F2.n) o3).warn(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    block = 2; continue;
                case 20:
                    o1 = api.u3.e.d;
                    arg1 = ((api.o3.c) arg1).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error processing directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).error(arg1, arg2);
                case 21:
                    return o0;
            }
        }
    }

    /** e(Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object arg1) throws Throwable {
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
                    o1 = bridge.Runtime.cast(o1, api.u3.h.class);
                    i2 = (o1 instanceof api.u3.h$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 4:
                    i2 = (o1 instanceof api.u3.h$c ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 6:
                    i2 = (o1 instanceof api.u3.h$a ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.u3.h$a.class);
                    o3 = ((api.u3.h$a) o2).b();
                    i3 = api.V7.o.y(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.u3.e.d;
                    o2 = "Skipping directory with empty path";
                    ((api.F2.n) o1).warn(o2);
                    block = 1; continue;
                case 9:
                    o3 = ((api.u3.e) self).a;
                    o4 = ((api.u3.h$a) o2).b();
                    o3 = ((api.o3.a) o3).j(o4);
                    o4 = ((api.u3.e) self).a;
                    i4 = ((api.o3.a) o4).r(o3);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    o1 = api.u3.e.d;
                    o2 = ((api.u3.h$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-existent directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o1).warn(o2);
                    block = 1; continue;
                case 11:
                    o4 = ((api.u3.e) self).a;
                    i4 = ((api.o3.a) o4).t(o3);
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o1 = api.u3.e.d;
                    o2 = ((api.u3.h$a) o2).b();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Skipping non-directory: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.n) o1).warn(o2);
                    block = 1; continue;
                case 13:
                    o1 = ((api.u3.h) o1).a();
                    o1 = ((api.u3.e) self).d(o3, o1);
                    ((api.java.util.List) o0).addAll(o1);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/String;ILjava/lang/Long;)V */
    public static void f(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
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
                    arg3 = api.u3.e.d;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " failed: Unexpected error code ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg3).error(arg1);
                    block = 12; continue;
                case 5:
                    oA2 = api.u3.e.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Unknown error";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) oA2).error(arg1);
                    block = 12; continue;
                case 6:
                    oA2 = api.u3.e.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Invalid input";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) oA2).error(arg1);
                    block = 12; continue;
                case 7:
                    oA2 = api.u3.e.d;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = " failed: Write failed";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.F2.n) oA2).error(arg1);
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
                    oA2 = api.u3.e.d;
                    ((api.F2.n) oA2).i(arg1);
                case 12:
                    return;
            }
        }
    }

    /** g(Lu3/f;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u3.e$b.a;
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
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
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

    /** h(Lu3/h;)Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.u3.h$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    o2 = ((api.u3.h) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.u3.h$b.class);
                    arg1 = ((api.u3.h$b) arg1).b();
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o0).$init(i3, o2, arg1, o1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.u3.h$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.u3.h$c.class);
                    o0 = ((api.u3.h$c) o0).b();
                    o0 = api.V7.o.u(o0);
                    o2 = api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry.$allocate();
                    i3 = 1;
                    arg1 = ((api.u3.h) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry) o2).$init(i3, arg1, o1, o0);
                    o0 = o2;
                case 4:
                    return o0;
                case 5:
                    iA1 = (arg1 instanceof api.u3.h$a ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.u3.e.d;
                    o0 = "Directory should be expanded before conversion";
                    ((api.F2.n) arg1).error(o0);
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
