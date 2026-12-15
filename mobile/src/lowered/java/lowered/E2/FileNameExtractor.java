package lowered.E2;

/** FileNameExtractor.kt (E2.a) */
public final class FileNameExtractor {
    /** LE2/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.E2.FileNameExtractor.$allocate();
        ((api.E2.FileNameExtractor) o0).$init();
        api.E2.FileNameExtractor.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object url, Object contentDisposition, Object mimetype) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = "contentDisposition";
                    api.kotlin.jvm.internal.Intrinsics.g(contentDisposition, o0);
                    o0 = "mimetype";
                    api.kotlin.jvm.internal.Intrinsics.g(mimetype, o0);
                    o0 = ";";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.x3.CharSequenceExtensions.e(contentDisposition, o0, i1, i2, o3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = "filename*=";
                    i5 = api.N8.o.K(o5, o6, i1, i2, o3);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o4 = o3;
                case 5:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 == null) { block = 8; continue; }
                case 6:
                    o0 = ((api.E2.FileNameExtractor) self).b(o4);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = api.android.webkit.URLUtil.guessFileName(url, contentDisposition, mimetype);
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.E2.FileNameExtractor) self).c(o0);
                case 11:
                    return o3;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substring(...)";
                    o1 = "filename*=";
                    arg1 = api.N8.o.s0(arg1, o1);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    o3 = "\'\'";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    i1 = api.N8.o.c0(o2, o3, i4, i5, i6, o7);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 3; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                case 2:
                    try {
                        o2 = ((api.java.lang.String) arg1).substring(i2, i1);
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                        i1 = i1 + 2;
                        arg1 = ((api.java.lang.String) arg1).substring(i1);
                        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                        o3 = api.java.net.URLDecoder.decode(arg1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o3;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o1 = "UTF_8";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = ((api.java.lang.String) arg1).getBytes(o0);
                    o3 = "getBytes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i4 = 255;
                    if (i2 > i4) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i9 = 6;
                    i10 = 0;
                    o10 = null;
                    i6 = 46;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = arg1;
                    i2 = api.N8.o.g0(o5, i6, i7, i8, i9, o10);
                    i5 = -1;
                    if (i2 != i5) { block = 4; continue; }
                case 3:
                    arg1 = ((api.E2.FileNameExtractor) self).d(arg1, i4);
                    return arg1;
                case 4:
                    o5 = ((api.java.lang.String) arg1).substring(i2);
                    o6 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.String) o5).getBytes(o0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 < i4) { block = 6; continue; }
                case 5:
                    arg1 = ((api.E2.FileNameExtractor) self).d(arg1, i4);
                    return arg1;
                case 6:
                    i4 = i4 - i0;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(i0, i2);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o6);
                    arg1 = ((api.E2.FileNameExtractor) self).d(arg1, i4);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;I)Ljava/lang/String; */
    public static Object d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o1 = "UTF_8";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.java.lang.String) arg1).getBytes(o0);
                    o2 = "getBytes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 > arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    if (arg2 <= 0) { block = 5; continue; }
                case 3:
                    iA1 = ((byte[]) o0)[arg2];
                    iA1 = iA1 & 192;
                    i2 = 128;
                    if (iA1 != i2) { block = 5; continue; }
                case 4:
                    arg2 = arg2 + -1;
                    block = 2; continue;
                case 5:
                    arg1 = api.java.nio.charset.StandardCharsets.UTF_8;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.lang.String.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.java.lang.String) o1).$init(o0, i2, arg2, arg1);
                    return o1;
            }
        }
    }
}
