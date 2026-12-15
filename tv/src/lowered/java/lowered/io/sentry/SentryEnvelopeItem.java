package lowered.io.sentry;

/** SentryEnvelopeItem.java (io.sentry.Y1) */
public final class SentryEnvelopeItem {
    /** Ljava/nio/charset/Charset; */
    public static Object d;
    /** Lio/sentry/Z1; */
    public Object a;
    /** Ljava/util/concurrent/Callable; */
    public Object b;
    /** [B */
    public byte[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.SentryEnvelopeItem.d = o0;
        return;
    }

    /** <init>(Lio/sentry/Z1;Ljava/util/concurrent/Callable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "SentryEnvelopeItemHeader is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryEnvelopeItemHeader.class);
        ((api.io.sentry.SentryEnvelopeItem) self).a = arg1;
        arg1 = "DataFactory is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.Callable.class);
        ((api.io.sentry.SentryEnvelopeItem) self).b = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.io.sentry.SentryEnvelopeItem) self).c = arg1;
        return;
    }

    /** <init>(Lio/sentry/Z1;[B)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "SentryEnvelopeItemHeader is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryEnvelopeItemHeader.class);
        ((api.io.sentry.SentryEnvelopeItem) self).a = arg1;
        ((api.io.sentry.SentryEnvelopeItem) self).c = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.io.sentry.SentryEnvelopeItem) self).b = arg1;
        return;
    }

    /** A(Lio/sentry/V0;JLio/sentry/Z;)Lio/sentry/Y1; */
    public static Object A(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null, oA2 = null;
        long l2 = 0L;
        o6 = ((api.io.sentry.ProfilingTraceData) arg1).C();
        o7 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o8 = api.io.sentry.G1.$allocate();
        o0 = o8;
        o1 = o6;
        l2 = arg2;
        o4 = arg1;
        o5 = arg3;
        ((api.io.sentry.G1) o0).$init(o1, l2, o4, o5);
        ((api.io.sentry.SentryEnvelopeItem$a) o7).$init(o8);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        oA1 = api.io.sentry.SentryItemType.Profile;
        oA2 = api.io.sentry.H1.$allocate();
        ((api.io.sentry.H1) oA2).$init(o7);
        arg3 = "application-json";
        o0 = ((api.java.io.File) o6).getName();
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(oA1, oA2, arg3, o0);
        oA1 = api.io.sentry.SentryEnvelopeItem.$allocate();
        oA2 = api.io.sentry.I1.$allocate();
        ((api.io.sentry.I1) oA2).$init(o7);
        ((api.io.sentry.SentryEnvelopeItem) oA1).$init(arg1, oA2);
        return oA1;
    }

    /** B(Lio/sentry/Z;Lio/sentry/ILogger;Lio/sentry/r2;Lio/sentry/a1;Z)Lio/sentry/Y1; */
    public static Object B(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0, iA3 = 0;
        o4 = ((api.io.sentry.SentryReplayEvent) arg3).h0();
        o7 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o8 = api.io.sentry.D1.$allocate();
        o0 = o8;
        o1 = arg1;
        o2 = arg3;
        o3 = arg4;
        o5 = arg2;
        i6 = arg5;
        ((api.io.sentry.D1) o0).$init(o1, o2, o3, o4, o5, i6);
        ((api.io.sentry.SentryEnvelopeItem$a) o7).$init(o8);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        arg2 = api.io.sentry.SentryItemType.ReplayVideo;
        arg3 = api.io.sentry.O1.$allocate();
        ((api.io.sentry.O1) arg3).$init(o7);
        iA3 = 0;
        arg4 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(arg2, arg3, arg4, arg4);
        arg2 = api.io.sentry.SentryEnvelopeItem.$allocate();
        arg3 = api.io.sentry.Q1.$allocate();
        ((api.io.sentry.Q1) arg3).$init(o7);
        ((api.io.sentry.SentryEnvelopeItem) arg2).$init(arg1, arg3);
        return arg2;
    }

    /** C(Lio/sentry/Z;Lio/sentry/F2;)Lio/sentry/Y1; */
    public static Object C(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "ISerializer is required.";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = "Session is required.";
        api.io.sentry.util.Objects.c(arg2, o0);
        o0 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o1 = api.io.sentry.R1.$allocate();
        ((api.io.sentry.R1) o1).$init(arg1, arg2);
        ((api.io.sentry.SentryEnvelopeItem$a) o0).$init(o1);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        arg2 = api.io.sentry.SentryItemType.Session;
        o1 = api.io.sentry.S1.$allocate();
        ((api.io.sentry.S1) o1).$init(o0);
        o2 = "application/json";
        i3 = 0;
        o3 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(arg2, o1, o2, o3);
        arg2 = api.io.sentry.SentryEnvelopeItem.$allocate();
        o1 = api.io.sentry.T1.$allocate();
        ((api.io.sentry.T1) o1).$init(o0);
        ((api.io.sentry.SentryEnvelopeItem) arg2).$init(arg1, o1);
        return arg2;
    }

    /** H(Lio/sentry/b;JLio/sentry/Z;Lio/sentry/ILogger;)[B */
    public static Object H(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int iA4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Attachment) arg1).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.io.sentry.Attachment) arg1).e();
                    iA4 = java.lang.reflect.Array.getLength(arg3);
                    l0 = (long) iA4;
                    arg1 = ((api.io.sentry.Attachment) arg1).g();
                    api.io.sentry.SentryEnvelopeItem.v(l0, arg2, arg1);
                    return arg3;
                case 2:
                    o0 = ((api.io.sentry.Attachment) arg1).i();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.io.sentry.Attachment) arg1).i();
                    arg3 = api.io.sentry.util.JsonSerializationUtils.b(arg3, arg4, o0);
                    if (arg3 == null) { block = 7; continue; }
                case 4:
                    iA4 = java.lang.reflect.Array.getLength(arg3);
                    l0 = (long) iA4;
                    arg1 = ((api.io.sentry.Attachment) arg1).g();
                    api.io.sentry.SentryEnvelopeItem.v(l0, arg2, arg1);
                    return arg3;
                case 5:
                    arg3 = ((api.io.sentry.Attachment) arg1).h();
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.io.sentry.Attachment) arg1).h();
                    arg1 = api.io.sentry.util.FileUtils.b(arg1, arg2);
                    return arg1;
                case 7:
                    oA1 = api.io.sentry.exception.SentryEnvelopeException.$allocate();
                    arg1 = ((api.io.sentry.Attachment) arg1).g();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    oA2 = "Couldn\'t attach the attachment %s.\nPlease check that either bytes, serializable or a path is set.";
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.io.sentry.exception.SentryEnvelopeException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** I(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object I(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** J(Lio/sentry/Y1$a;)[B */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** K(Lio/sentry/Z;Lio/sentry/clientreport/c;)[B */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o2 = api.java.io.OutputStreamWriter.$allocate();
                        o3 = api.io.sentry.SentryEnvelopeItem.d;
                        ((api.java.io.OutputStreamWriter) o2).$init$2(o0, o3);
                        ((api.java.io.BufferedWriter) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.ISerializer) arg1).a(arg2, o1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg2 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg2 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }

    /** L(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object L(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** M(Lio/sentry/Y1$a;)[B */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** N(Lio/sentry/Z;Lio/sentry/u1;)[B */
    public static Object N(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o2 = api.java.io.OutputStreamWriter.$allocate();
                        o3 = api.io.sentry.SentryEnvelopeItem.d;
                        ((api.java.io.OutputStreamWriter) o2).$init$2(o0, o3);
                        ((api.java.io.BufferedWriter) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.ISerializer) arg1).a(arg2, o1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg2 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg2 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }

    /** O(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object O(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** P(Lio/sentry/Y1$a;)[B */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** Q(Lio/sentry/metrics/a;)[B */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.metrics.EncodedMetrics) arg1).a();
        return arg1;
    }

    /** R(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object R(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** S(Lio/sentry/Y1$a;)[B */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** T(Ljava/io/File;JLio/sentry/V0;Lio/sentry/Z;)[B */
    public static Object T(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg1).exists();
                    if (i0 == 0) { block = 26; continue; }
                case 1:
                    o0 = ((api.java.io.File) arg1).getPath();
                    oA1 = api.io.sentry.util.FileUtils.b(o0, arg2);
                    iA2 = 3;
                    oA1 = api.io.sentry.vendor.Base64.c(oA1, iA2);
                    iA2 = ((api.java.lang.String) oA1).isEmpty();
                    if (iA2 != 0) { block = 25; continue; }
                case 2:
                    ((api.io.sentry.ProfilingTraceData) arg3).G(oA1);
                    ((api.io.sentry.ProfilingTraceData) arg3).F();
                case 3:
                    try {
                        oA1 = api.java.io.ByteArrayOutputStream.$allocate();
                        ((api.java.io.ByteArrayOutputStream) oA1).$init();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        oA2 = api.java.io.BufferedWriter.$allocate();
                        o0 = api.java.io.OutputStreamWriter.$allocate();
                        o1 = api.io.sentry.SentryEnvelopeItem.d;
                        ((api.java.io.OutputStreamWriter) o0).$init$2(oA1, o1);
                        ((api.java.io.BufferedWriter) oA2).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        ((api.io.sentry.ISerializer) arg4).a(arg3, oA2);
                        arg3 = ((api.java.io.ByteArrayOutputStream) oA1).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.Writer) oA2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.ByteArrayOutputStream) oA1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.java.io.File) arg1).delete();
                    return arg3;
                case 9:
                    oA1 = caughtError;
                    block = 24; continue;
                case 10:
                    oA1 = caughtError;
                    block = 23; continue;
                case 11:
                    oA2 = caughtError;
                    block = 18; continue;
                case 12:
                    arg3 = caughtError;
                case 13:
                    try {
                        ((api.java.io.Writer) oA2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    oA2 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) arg3).addSuppressed(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        ((api.java.io.ByteArrayOutputStream) oA1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    oA1 = caughtError;
                case 21:
                    try {
                        ((api.java.lang.Throwable) oA2).addSuppressed(oA1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) oA2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 23:
                    try {
                        oA2 = api.io.sentry.exception.SentryEnvelopeException.$allocate();
                        arg3 = "Failed to serialize profiling trace data\n%s";
                        oA1 = ((api.java.lang.Throwable) oA1).getMessage();
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                        oA1 = api.java.lang.String.format(arg3, oA1);
                        ((api.io.sentry.exception.SentryEnvelopeException) oA2).$init(oA1);
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 24:
                    ((api.java.io.File) arg1).delete();
                    throw (Throwable) oA1;
                case 25:
                    arg1 = api.io.sentry.exception.SentryEnvelopeException.$allocate();
                    oA1 = "Profiling trace file is empty";
                    ((api.io.sentry.exception.SentryEnvelopeException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 26:
                    oA1 = api.io.sentry.exception.SentryEnvelopeException.$allocate();
                    arg1 = ((api.java.io.File) arg1).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    oA2 = "Dropping profiling trace data, because the file \'%s\' doesn\'t exists";
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.io.sentry.exception.SentryEnvelopeException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object U(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** V(Lio/sentry/Y1$a;)[B */
    public static Object V(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** W(Lio/sentry/Z;Lio/sentry/r2;Lio/sentry/a1;Ljava/io/File;Lio/sentry/ILogger;Z)[B */
    public static Object W(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA0 = 0, iA1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.ByteArrayOutputStream.$allocate();
                        ((api.java.io.ByteArrayOutputStream) o0).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 1:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o2 = api.java.io.OutputStreamWriter.$allocate();
                        o3 = api.io.sentry.SentryEnvelopeItem.d;
                        ((api.java.io.OutputStreamWriter) o2).$init$2(o0, o3);
                        ((api.java.io.BufferedWriter) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o2).$init();
                        ((api.io.sentry.ISerializer) arg1).a(arg2, o1);
                        arg2 = api.io.sentry.SentryItemType.ReplayEvent;
                        arg2 = ((api.io.sentry.SentryItemType) arg2).getItemType();
                        o3 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                        ((api.java.util.Map) o2).put(arg2, o3);
                        ((api.java.io.ByteArrayOutputStream) o0).reset();
                        if (arg3 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.io.sentry.ISerializer) arg1).a(arg3, o1);
                        arg1 = api.io.sentry.SentryItemType.ReplayRecording;
                        arg1 = ((api.io.sentry.SentryItemType) arg1).getItemType();
                        arg2 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                        ((api.java.util.Map) o2).put(arg1, arg2);
                        ((api.java.io.ByteArrayOutputStream) o0).reset();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        if (arg4 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        iA0 = ((api.java.io.File) arg4).exists();
                        if (iA0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.java.io.File) arg4).getPath();
                        lA1 = 10485760L;
                        arg1 = api.io.sentry.util.FileUtils.b(arg1, lA1);
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                        if (iA1 <= 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        arg2 = api.io.sentry.SentryItemType.ReplayVideo;
                        arg2 = ((api.io.sentry.SentryItemType) arg2).getItemType();
                        ((api.java.util.Map) o2).put(arg2, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        arg1 = api.io.sentry.SentryEnvelopeItem.c0(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 11:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 12:
                    if (arg4 == null) { block = 16; continue; }
                case 13:
                    if (arg6 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.java.io.File) arg4).getParentFile();
                    api.io.sentry.util.FileUtils.a(arg2);
                    block = 16; continue;
                case 15:
                    ((api.java.io.File) arg4).delete();
                case 16:
                    return arg1;
                case 17:
                    arg1 = caughtError;
                    block = 29; continue;
                case 18:
                    arg1 = caughtError;
                    block = 24; continue;
                case 19:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 23; continue;
                case 21:
                    arg2 = caughtError;
                case 22:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 23:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 24:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 28; continue;
                case 26:
                    arg2 = caughtError;
                case 27:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 28:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 29:
                    try {
                        arg2 = api.io.sentry.SentryLevel.ERROR;
                        arg3 = "Could not serialize replay recording";
                        ((api.io.sentry.ILogger) arg5).b(arg2, arg3, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 30:
                    if (arg4 == null) { block = 34; continue; }
                case 31:
                    if (arg6 == 0) { block = 33; continue; }
                case 32:
                    arg1 = ((api.java.io.File) arg4).getParentFile();
                    api.io.sentry.util.FileUtils.a(arg1);
                    block = 34; continue;
                case 33:
                    ((api.java.io.File) arg4).delete();
                case 34:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 35:
                    arg1 = caughtError;
                    if (arg4 == null) { block = 39; continue; }
                case 36:
                    if (arg6 == 0) { block = 38; continue; }
                case 37:
                    arg2 = ((api.java.io.File) arg4).getParentFile();
                    api.io.sentry.util.FileUtils.a(arg2);
                    block = 39; continue;
                case 38:
                    ((api.java.io.File) arg4).delete();
                case 39:
                    throw (Throwable) arg1;
            }
        }
    }

    /** X(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object X(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** Y(Lio/sentry/Y1$a;)[B */
    public static Object Y(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** Z(Lio/sentry/Z;Lio/sentry/F2;)[B */
    public static Object Z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o2 = api.java.io.OutputStreamWriter.$allocate();
                        o3 = api.io.sentry.SentryEnvelopeItem.d;
                        ((api.java.io.OutputStreamWriter) o2).$init$2(o0, o3);
                        ((api.java.io.BufferedWriter) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.ISerializer) arg1).a(arg2, o1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg2 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    arg2 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Lio/sentry/Y1$a;)[B */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.Y(arg1);
        return arg1;
    }

    /** a0(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object a0(Object arg1) throws Throwable {
        int iA0 = 0;
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        iA0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        return arg1;
    }

    /** b(Lio/sentry/Y1$a;)[B */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.b0(arg1);
        return arg1;
    }

    /** b0(Lio/sentry/Y1$a;)[B */
    public static Object b0(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.SentryEnvelopeItem$a) arg1).a();
        return arg1;
    }

    /** c(Lio/sentry/Z;Lio/sentry/r2;Lio/sentry/a1;Ljava/io/File;Lio/sentry/ILogger;Z)[B */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.W(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** c0(Ljava/util/Map;)[B */
    public static Object c0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                case 1:
                    try {
                        i1 = ((api.java.util.Map) arg1).size();
                        i1 = i1 | 128;
                        i1 = (byte) i1;
                        ((api.java.io.ByteArrayOutputStream) o0).write(i1);
                        arg1 = ((api.java.util.Map) arg1).entrySet();
                        arg1 = ((api.java.util.Set) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getKey();
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        o3 = api.io.sentry.SentryEnvelopeItem.d;
                        o2 = ((api.java.lang.String) o2).getBytes(o3);
                        i3 = java.lang.reflect.Array.getLength(o2);
                        i4 = -39;
                        ((api.java.io.ByteArrayOutputStream) o0).write(i4);
                        i3 = (byte) i3;
                        ((api.java.io.ByteArrayOutputStream) o0).write(i3);
                        ((api.java.io.OutputStream) o0).write(o2);
                        o1 = ((api.java.util.Map$Entry) o1).getValue();
                        o1 = bridge.Runtime.cast(o1, byte[].class);
                        i2 = java.lang.reflect.Array.getLength(o1);
                        i3 = -58;
                        ((api.java.io.ByteArrayOutputStream) o0).write(i3);
                        i3 = 4;
                        o3 = api.java.nio.ByteBuffer.allocate(i3);
                        o4 = api.java.nio.ByteOrder.BIG_ENDIAN;
                        o3 = ((api.java.nio.ByteBuffer) o3).order(o4);
                        o2 = ((api.java.nio.ByteBuffer) o3).putInt(i2);
                        o2 = ((api.java.nio.ByteBuffer) o2).array();
                        ((api.java.io.OutputStream) o0).write(o2);
                        ((api.java.io.OutputStream) o0).write(o1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.java.io.ByteArrayOutputStream) o0).close();
                    return arg1;
                case 7:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Lio/sentry/Z;Lio/sentry/clientreport/c;)[B */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.K(arg1, arg2);
        return arg1;
    }

    /** e(Lio/sentry/Y1$a;)[B */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.M(arg1);
        return arg1;
    }

    /** f(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.L(arg1);
        return arg1;
    }

    /** g(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.U(arg1);
        return arg1;
    }

    /** h(Lio/sentry/Y1$a;)[B */
    public static Object h(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.P(arg1);
        return arg1;
    }

    /** i(Lio/sentry/b;JLio/sentry/Z;Lio/sentry/ILogger;)[B */
    public static Object i(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.H(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** j(Lio/sentry/Y1$a;)[B */
    public static Object j(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.V(arg1);
        return arg1;
    }

    /** k(Lio/sentry/Z;Lio/sentry/u1;)[B */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.N(arg1, arg2);
        return arg1;
    }

    /** l(Ljava/io/File;JLio/sentry/V0;Lio/sentry/Z;)[B */
    public static Object l(Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.T(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** m(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.R(arg1);
        return arg1;
    }

    /** n(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.I(arg1);
        return arg1;
    }

    /** o(Lio/sentry/metrics/a;)[B */
    public static Object o(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.Q(arg1);
        return arg1;
    }

    /** p(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.O(arg1);
        return arg1;
    }

    /** q(Lio/sentry/Z;Lio/sentry/F2;)[B */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.Z(arg1, arg2);
        return arg1;
    }

    /** r(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.X(arg1);
        return arg1;
    }

    /** s(Lio/sentry/Y1$a;)Ljava/lang/Integer; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.a0(arg1);
        return arg1;
    }

    /** t(Lio/sentry/Y1$a;)[B */
    public static Object t(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.J(arg1);
        return arg1;
    }

    /** u(Lio/sentry/Y1$a;)[B */
    public static Object u(Object arg1) throws Throwable {
        arg1 = api.io.sentry.SentryEnvelopeItem.S(arg1);
        return arg1;
    }

    /** v(JJLjava/lang/String;)V */
    public static void v(long arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Long.compare(arg1, arg2);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.io.sentry.exception.SentryEnvelopeException.$allocate();
                    oA0 = api.java.lang.Long.valueOf(arg1);
                    oA1 = api.java.lang.Long.valueOf(arg2);
                    oA0 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) oA0, (api.java.lang.Object) oA1};
                    oA1 = "Dropping attachment with filename \'%s\', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.";
                    oA0 = api.java.lang.String.format(oA1, oA0);
                    ((api.io.sentry.exception.SentryEnvelopeException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** w(Lio/sentry/Z;Lio/sentry/ILogger;Lio/sentry/b;J)Lio/sentry/Y1; */
    public static Object w(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        long l3 = 0L;
        o0 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o7 = api.io.sentry.X1.$allocate();
        o1 = o7;
        o2 = arg3;
        l3 = arg4;
        o5 = arg1;
        o6 = arg2;
        ((api.io.sentry.X1) o1).$init(o2, l3, o5, o6);
        ((api.io.sentry.SentryEnvelopeItem$a) o0).$init(o7);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        o2 = api.io.sentry.SentryItemType.Attachment;
        o3 = api.io.sentry.E1.$allocate();
        ((api.io.sentry.E1) o3).$init(o0);
        o4 = ((api.io.sentry.Attachment) arg3).f();
        o5 = ((api.io.sentry.Attachment) arg3).g();
        o6 = ((api.io.sentry.Attachment) arg3).d();
        o1 = arg1;
        ((api.io.sentry.SentryEnvelopeItemHeader) o1).$init(o2, o3, o4, o5, o6);
        arg2 = api.io.sentry.SentryEnvelopeItem.$allocate();
        arg3 = api.io.sentry.F1.$allocate();
        ((api.io.sentry.F1) arg3).$init(o0);
        ((api.io.sentry.SentryEnvelopeItem) arg2).$init(arg1, arg3);
        return arg2;
    }

    /** x(Lio/sentry/Z;Lio/sentry/clientreport/c;)Lio/sentry/Y1; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "ISerializer is required.";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = "ClientReport is required.";
        api.io.sentry.util.Objects.c(arg2, o0);
        o0 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o1 = api.io.sentry.M1.$allocate();
        ((api.io.sentry.M1) o1).$init(arg1, arg2);
        ((api.io.sentry.SentryEnvelopeItem$a) o0).$init(o1);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        arg2 = api.io.sentry.SentryItemType.resolve(arg2);
        o1 = api.io.sentry.N1.$allocate();
        ((api.io.sentry.N1) o1).$init(o0);
        o2 = "application/json";
        i3 = 0;
        o3 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(arg2, o1, o2, o3);
        arg2 = api.io.sentry.SentryEnvelopeItem.$allocate();
        o1 = api.io.sentry.P1.$allocate();
        ((api.io.sentry.P1) o1).$init(o0);
        ((api.io.sentry.SentryEnvelopeItem) arg2).$init(arg1, o1);
        return arg2;
    }

    /** y(Lio/sentry/Z;Lio/sentry/u1;)Lio/sentry/Y1; */
    public static Object y(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "ISerializer is required.";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = "SentryEvent is required.";
        api.io.sentry.util.Objects.c(arg2, o0);
        o0 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o1 = api.io.sentry.J1.$allocate();
        ((api.io.sentry.J1) o1).$init(arg1, arg2);
        ((api.io.sentry.SentryEnvelopeItem$a) o0).$init(o1);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        arg2 = api.io.sentry.SentryItemType.resolve(arg2);
        o1 = api.io.sentry.K1.$allocate();
        ((api.io.sentry.K1) o1).$init(o0);
        o2 = "application/json";
        i3 = 0;
        o3 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(arg2, o1, o2, o3);
        arg2 = api.io.sentry.SentryEnvelopeItem.$allocate();
        o1 = api.io.sentry.L1.$allocate();
        ((api.io.sentry.L1) o1).$init(o0);
        ((api.io.sentry.SentryEnvelopeItem) arg2).$init(arg1, o1);
        return arg2;
    }

    /** z(Lio/sentry/metrics/a;)Lio/sentry/Y1; */
    public static Object z(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        o0 = api.io.sentry.SentryEnvelopeItem$a.$allocate();
        o1 = api.io.sentry.U1.$allocate();
        ((api.io.sentry.U1) o1).$init(arg1);
        ((api.io.sentry.SentryEnvelopeItem$a) o0).$init(o1);
        arg1 = api.io.sentry.SentryEnvelopeItemHeader.$allocate();
        o1 = api.io.sentry.SentryItemType.Statsd;
        o2 = api.io.sentry.V1.$allocate();
        ((api.io.sentry.V1) o2).$init(o0);
        o3 = "application/octet-stream";
        i4 = 0;
        o4 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) arg1).$init(o1, o2, o3, o4);
        o1 = api.io.sentry.SentryEnvelopeItem.$allocate();
        o2 = api.io.sentry.W1.$allocate();
        ((api.io.sentry.W1) o2).$init(o0);
        ((api.io.sentry.SentryEnvelopeItem) o1).$init(arg1, o2);
        return o1;
    }

    /** D(Lio/sentry/Z;)Lio/sentry/clientreport/c; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEnvelopeItem) self).a;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) o0).b();
                    o1 = api.io.sentry.SentryItemType.ClientReport;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = api.java.io.BufferedReader.$allocate();
                    o1 = api.java.io.InputStreamReader.$allocate();
                    o2 = api.java.io.ByteArrayInputStream.$allocate();
                    o3 = ((api.io.sentry.SentryEnvelopeItem) self).E();
                    ((api.java.io.ByteArrayInputStream) o2).$init(o3);
                    o3 = api.io.sentry.SentryEnvelopeItem.d;
                    ((api.java.io.InputStreamReader) o1).$init(o2, o3);
                    ((api.java.io.BufferedReader) o0).$init(o1);
                case 4:
                    try {
                        o1 = api.io.sentry.clientreport.ClientReport.class;
                        arg1 = ((api.io.sentry.ISerializer) arg1).c(o0, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.clientreport.ClientReport.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.java.io.Reader) o0).close();
                    return arg1;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** E()[B */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEnvelopeItem) self).c;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryEnvelopeItem) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.concurrent.Callable) o0).call();
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    ((api.io.sentry.SentryEnvelopeItem) self).c = o0;
                case 3:
                    o0 = ((api.io.sentry.SentryEnvelopeItem) self).c;
                    return o0;
            }
        }
    }

    /** F()Lio/sentry/Z1; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryEnvelopeItem) self).a;
        return o0;
    }

    /** G(Lio/sentry/Z;)Lio/sentry/protocol/y; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEnvelopeItem) self).a;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) o0).b();
                    o1 = api.io.sentry.SentryItemType.Transaction;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = api.java.io.BufferedReader.$allocate();
                    o1 = api.java.io.InputStreamReader.$allocate();
                    o2 = api.java.io.ByteArrayInputStream.$allocate();
                    o3 = ((api.io.sentry.SentryEnvelopeItem) self).E();
                    ((api.java.io.ByteArrayInputStream) o2).$init(o3);
                    o3 = api.io.sentry.SentryEnvelopeItem.d;
                    ((api.java.io.InputStreamReader) o1).$init(o2, o3);
                    ((api.java.io.BufferedReader) o0).$init(o1);
                case 4:
                    try {
                        o1 = api.io.sentry.protocol.SentryTransaction.class;
                        arg1 = ((api.io.sentry.ISerializer) arg1).c(o0, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.SentryTransaction.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    ((api.java.io.Reader) o0).close();
                    return arg1;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.Reader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
