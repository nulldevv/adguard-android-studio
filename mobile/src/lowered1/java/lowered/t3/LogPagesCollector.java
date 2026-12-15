package lowered.t3;

/** LogPagesCollector.kt (t3.d) */
public final class LogPagesCollector {
    /** Lt3/d$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** LH5/d; */
    public Object regexPattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t3.LogPagesCollector$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t3.LogPagesCollector$a) o0).$init(o1);
        api.t3.LogPagesCollector.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.t3.LogPagesCollector.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.t3.LogPagesCollector.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.t3.LogPagesCollector) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(LH5/d;)V */
    public static void initialize$2(Object self, Object regexPattern) throws Throwable {
        Object o0 = null;
        o0 = "regexPattern";
        api.kotlin.jvm.internal.Intrinsics.g(regexPattern, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t3.LogPagesCollector) self).regexPattern = regexPattern;
        return;
    }

    /** <init>(LH5/d;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.H5.RegexPatternImpl.$allocate();
                    ((api.H5.RegexPatternImpl) arg1).$init();
                case 2:
                    ((api.t3.LogPagesCollector) self).$init(arg1);
                    return;
            }
        }
    }

    /** b(Lt3/d;Ljava/lang/String;IILjava/lang/Object;)Ljava/util/Map; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 3;
                case 2:
                    arg1 = ((api.t3.LogPagesCollector) arg1).a(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;I)Ljava/util/Map; */
    public static Object a(Object self, Object logFilePath, int pagesCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l3 = 0L, l7 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = logFilePath;
                    i1 = pagesCount;
                    o2 = api.f7.L.c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.t3.LogPagesCollector.c;
                    o1 = "Log file path is null, skipping log pages collection";
                    ((api.C3.Logger) o0).debug(o1);
                    block = 20; continue;
                case 2:
                    o9 = api.z3.File.$allocate();
                    ((api.z3.File) o9).$init(o0);
                    i3 = ((api.z3.File) o9).isFile();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.t3.LogPagesCollector.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Log file does not exist or is not a file: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).warn(o0);
                    block = 20; continue;
                case 4:
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init(i1);
                    i11 = 0;
                    o11 = null;
                    i3 = i11;
                case 5:
                    if (i3 >= i1) { block = 7; continue; }
                case 6:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.ArrayList) o10).add(o4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    l3 = ((api.z3.File) o9).getFileSize();
                    l12 = 0L;
                    i1 = Long.compare(l3, l12);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o1 = api.t3.LogPagesCollector.c;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Log file is empty: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).debug(o0);
                    block = 20; continue;
                case 9:
                    o0 = ((api.java.lang.Iterable) o10).iterator();
                    l14 = l3;
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.java.util.ArrayList.class);
                    i6 = 16384;
                    o3 = self;
                    o4 = o9;
                    l7 = l14;
                    l3 = ((api.t3.LogPagesCollector) o3).c(o4, o5, i6, l7);
                    i1 = Long.compare(l3, l12);
                    if (i1 <= 0) { block = 10; continue; }
                case 12:
                    l14 = l14 - l3;
                    block = 10; continue;
                case 13:
                    o0 = api.f7.q.S(o10);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    i3 = i11 + 1;
                    if (i11 >= 0) { block = 17; continue; }
                case 16:
                    api.f7.q.w();
                case 17:
                    o12 = o1;
                    o12 = bridge.Runtime.cast(o12, api.java.util.ArrayList.class);
                    i19 = 62;
                    i20 = 0;
                    o20 = null;
                    o13 = "\n";
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    o1 = api.f7.q.u0(o12, o13, o14, o15, i16, o17, o18, i19, o20);
                    i4 = ((api.java.lang.CharSequence) o1).length();
                    if (i4 <= 0) { block = 19; continue; }
                case 18:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Log file, page ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.Map) o2).put(o4, o1);
                case 19:
                    i11 = i3;
                    block = 14; continue;
                case 20:
                    o0 = api.f7.L.b(o2);
                    return o0;
            }
        }
    }

    /** c(Lz3/c;Ljava/util/ArrayList;IJ)J */
    public static long c(Object self, Object logFile, Object resultBuffer, int bufferSizeBytes, long offsetSizeBytes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i5 = 0, i6 = 0, i8 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l13 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = resultBuffer;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o12 = api.A3.ReversedLinesFileReader.$allocate();
                        i10 = 2;
                        i11 = 0;
                        o11 = null;
                        l4 = 0L;
                        l8 = 4096L;
                        o2 = o12;
                        o3 = logFile;
                        l6 = offsetSizeBytes;
                        ((api.A3.ReversedLinesFileReader) o2).$init(o3, l4, l6, l8, i10, o11);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 2:
                    i1 = 120;
                case 3:
                    try {
                        ((api.java.util.ArrayList) o0).ensureCapacity(i1);
                        l1 = 0L;
                        i5 = bufferSizeBytes;
                        l3 = l1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 4:
                    try {
                        l6 = (long) i5;
                        i8 = Long.compare(l1, l6);
                        if (i8 >= 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 5:
                    try {
                        o8 = ((api.A3.ReversedLinesFileReader) o12).m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 6:
                    if (o8 == null) { block = 14; continue; }
                case 7:
                    o9 = self;
                case 8:
                    try {
                        o10 = ((api.t3.LogPagesCollector) o9).regexPattern;
                        o10 = ((api.H5.AbstractRegexPattern) o10).b(o8);
                        l6 = l6 - l1;
                        i11 = ((api.java.lang.String) o10).length();
                        l13 = (long) i11;
                        i6 = Long.compare(l6, l13);
                        if (i6 >= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        i6 = 0;
                        o6 = null;
                        ((api.java.util.ArrayList) o0).add(i6, o10);
                        i6 = ((api.java.lang.String) o8).length();
                        i6 = i6 + 1;
                        l6 = (long) i6;
                        l3 = l3 + l6;
                        i6 = ((api.java.lang.String) o10).length();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    i6 = i6 + 1;
                    l6 = (long) i6;
                    l1 = l1 + l6;
                    block = 4; continue;
                case 12:
                    o0 = caughtError;
                case 13:
                    o1 = o12;
                    block = 18; continue;
                case 14:
                    o9 = self;
                    block = 16; continue;
                case 15:
                    o0 = caughtError;
                    o9 = self;
                    block = 13; continue;
                case 16:
                    ((api.A3.FileChunkReader) o12).a();
                    return l3;
                case 17:
                    o0 = caughtError;
                    o9 = self;
                case 18:
                    try {
                        o2 = api.t3.LogPagesCollector.c;
                        o3 = "Error occurred while reading log file";
                        ((api.C3.Logger) o2).error(o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 19:
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.A3.FileChunkReader) o1).a();
                case 21:
                    l0 = -1L;
                    return l0;
                case 22:
                    o0 = caughtError;
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    ((api.A3.FileChunkReader) o1).a();
                case 24:
                    throw (Throwable) o0;
            }
        }
    }
}
