package lowered.io.sentry;

/** io.sentry.R0 */
public final class R0 {
    /** Ljava/nio/charset/Charset; */
    public static Object i;
    /** Lio/sentry/O; */
    public Object e;
    /** Lio/sentry/M; */
    public Object f;
    /** Lio/sentry/Z; */
    public Object g;
    /** Lio/sentry/ILogger; */
    public Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.R0.i = o0;
        return;
    }

    /** <init>(Lio/sentry/O;Lio/sentry/M;Lio/sentry/Z;Lio/sentry/ILogger;JI)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA5 = null;
        int i5 = 0;
        long l3 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg4;
        l3 = arg5;
        i5 = arg6;
        ((api.io.sentry.p) o0).$init(o1, o2, l3, i5);
        oA5 = "Hub is required.";
        arg1 = api.io.sentry.util.p.c(arg1, oA5);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.O.class);
        ((api.io.sentry.R0) self).e = arg1;
        arg1 = "Envelope reader is required.";
        arg1 = api.io.sentry.util.p.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.M.class);
        ((api.io.sentry.R0) self).f = arg1;
        arg1 = "Serializer is required.";
        arg1 = api.io.sentry.util.p.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.Z.class);
        ((api.io.sentry.R0) self).g = arg1;
        arg1 = "Logger is required.";
        arg1 = api.io.sentry.util.p.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.R0) self).h = arg1;
        return;
    }

    /** g(Lio/sentry/R0;Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.R0) arg1).k(arg2, arg3);
        return;
    }

    /** h(Lio/sentry/hints/j;)V */
    public static void h(Object arg1) throws Throwable {
        api.io.sentry.R0.j(arg1);
        return;
    }

    /** j(Lio/sentry/hints/j;)V */
    public static void j(Object arg1) throws Throwable {
        ((api.io.sentry.hints.j) arg1).reset();
        return;
    }

    /** a(Ljava/lang/String;Lio/sentry/C;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "Path is required.";
        api.io.sentry.util.p.c(arg1, o0);
        o0 = api.java.io.File.$allocate();
        ((api.java.io.File) o0).$init(arg1);
        ((api.io.sentry.R0) self).f(o0, arg2);
        return;
    }

    /** c(Ljava/lang/String;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = "session";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = "previous_session";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = "startup_crash";
                    iA1 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** e(Ljava/io/File;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.p) self).$parent$e(arg1);
        return;
    }

    /** f(Ljava/io/File;Lio/sentry/C;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.hints.k.class;
                    o1 = "File is required.";
                    api.io.sentry.util.p.c(arg1, o1);
                    o1 = ((api.java.io.File) arg1).getName();
                    i1 = ((api.io.sentry.R0) self).c(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.R0) self).h;
                    o0 = api.io.sentry.h2.DEBUG;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "File \'%s\' should be ignored.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 2:
                    try {
                        o1 = api.java.io.BufferedInputStream.$allocate();
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(arg1);
                        ((api.java.io.BufferedInputStream) o1).$init(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.io.sentry.R0) self).f;
                        o2 = ((api.io.sentry.M) o2).a(o1);
                        if (o2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.io.sentry.R0) self).h;
                        o3 = api.io.sentry.h2.ERROR;
                        o4 = "Stream from path %s resulted in a null envelope.";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o2 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        ((api.io.sentry.R0) self).p(o2, arg2);
                        o2 = ((api.io.sentry.R0) self).h;
                        o3 = api.io.sentry.h2.DEBUG;
                        o4 = "File \'%s\' is done.";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    o1 = ((api.io.sentry.R0) self).h;
                    o2 = api.io.sentry.P0.$allocate();
                    ((api.io.sentry.P0) o2).$init(self, arg1);
                case 9:
                    api.io.sentry.util.j.q(arg2, o0, o1, o2);
                    block = 19; continue;
                case 10:
                    o1 = caughtError;
                    block = 20; continue;
                case 11:
                    o1 = caughtError;
                    block = 17; continue;
                case 12:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    o1 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) o2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        o2 = ((api.io.sentry.R0) self).h;
                        o3 = api.io.sentry.h2.ERROR;
                        o4 = "Error processing envelope.";
                        ((api.io.sentry.ILogger) o2).b(o3, o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    o1 = ((api.io.sentry.R0) self).h;
                    o2 = api.io.sentry.P0.$allocate();
                    ((api.io.sentry.P0) o2).$init(self, arg1);
                    block = 9; continue;
                case 19:
                    return;
                case 20:
                    o2 = ((api.io.sentry.R0) self).h;
                    o3 = api.io.sentry.P0.$allocate();
                    ((api.io.sentry.P0) o3).$init(self, arg1);
                    api.io.sentry.util.j.q(arg2, o0, o2, o3);
                    throw (Throwable) o1;
            }
        }
    }

    /** i(Lio/sentry/V2;)Lio/sentry/X2; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    arg1 = ((api.io.sentry.V2) arg1).a();
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    try {
                        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                        i1 = 0;
                        o1 = null;
                        i1 = api.io.sentry.util.t.e(o0, i1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.io.sentry.R0) self).h;
                        o1 = api.io.sentry.h2.ERROR;
                        o2 = "Invalid sample rate parsed from TraceContext: %s";
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = api.io.sentry.X2.$allocate();
                        o2 = api.java.lang.Boolean.TRUE;
                        ((api.io.sentry.X2) o1).$init(o2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.io.sentry.R0) self).h;
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Unable to parse sample rate from TraceContext: %s";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
                case 7:
                    arg1 = api.io.sentry.X2.$allocate();
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.io.sentry.X2) arg1).$init(o0);
                    return arg1;
            }
        }
    }

    /** k(Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Failed to delete: %s";
                    iA2 = ((api.io.sentry.hints.k) arg2).a();
                    if (iA2 != 0) { block = 5; continue; }
                case 1:
                    try {
                        iA2 = ((api.java.io.File) arg1).delete();
                        if (iA2 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.io.sentry.R0) self).h;
                        o1 = api.io.sentry.h2.ERROR;
                        o2 = ((api.java.io.File) arg1).getAbsolutePath();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) arg2).c(o1, o0, o2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = caughtError;
                    o1 = ((api.io.sentry.R0) self).h;
                    o2 = api.io.sentry.h2.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    ((api.io.sentry.ILogger) o1).a(o2, arg2, o0, arg1);
                case 5:
                    return;
            }
        }
    }

    /** l(Lio/sentry/Y1;I)V */
    public static void l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        o0 = ((api.io.sentry.R0) self).h;
        o1 = api.io.sentry.h2.ERROR;
        oA2 = api.java.lang.Integer.valueOf(arg2);
        arg1 = ((api.io.sentry.Y1) arg1).F();
        arg1 = ((api.io.sentry.Z1) arg1).b();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) arg1};
        oA2 = "Item %d of type %s returned null by the parser.";
        ((api.io.sentry.ILogger) o0).c(o1, oA2, arg1);
        return;
    }

    /** m(I)V */
    public static void m(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = ((api.io.sentry.R0) self).h;
        o1 = api.io.sentry.h2.DEBUG;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        o2 = "Item %d is being captured.";
        ((api.io.sentry.ILogger) o0).c(o1, o2, oA1);
        return;
    }

    /** n(Lio/sentry/protocol/r;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.io.sentry.R0) self).h;
        o1 = api.io.sentry.h2.WARNING;
        o2 = "Timed out waiting for event id submission: %s";
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        ((api.io.sentry.ILogger) o0).c(o1, o2, arg1);
        return;
    }

    /** o(Lio/sentry/B1;Lio/sentry/protocol/r;I)V */
    public static void o(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        o0 = ((api.io.sentry.R0) self).h;
        o1 = api.io.sentry.h2.ERROR;
        oA3 = api.java.lang.Integer.valueOf(arg3);
        arg1 = ((api.io.sentry.B1) arg1).b();
        arg1 = ((api.io.sentry.C1) arg1).a();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) oA3, (api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        arg2 = "Item %d of has a different event id (%s) to the envelope header (%s)";
        ((api.io.sentry.ILogger) o0).c(o1, arg2, arg1);
        return;
    }

    /** p(Lio/sentry/B1;Lio/sentry/C;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.R0) self).h;
                    o1 = api.io.sentry.h2.DEBUG;
                    o2 = ((api.io.sentry.B1) arg1).c();
                    i2 = api.io.sentry.util.b.f(o2);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Processing Envelope with %d item(s)";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    o0 = ((api.io.sentry.B1) arg1).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 58; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.Y1.class);
                    i1 = i1 + 1;
                    o3 = ((api.io.sentry.Y1) o2).F();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o2 = ((api.io.sentry.R0) self).h;
                    o3 = api.io.sentry.h2.ERROR;
                    o4 = api.java.lang.Integer.valueOf(i1);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Item %d has no header";
                    ((api.io.sentry.ILogger) o2).c(o3, o5, o4);
                    block = 1; continue;
                case 4:
                    o3 = api.io.sentry.g2.Event;
                    o4 = ((api.io.sentry.Y1) o2).F();
                    o4 = ((api.io.sentry.Z1) o4).b();
                    i3 = ((api.java.lang.Object) o3).$equals(o4);
                    o4 = "Item failed to process.";
                    if (i3 == 0) { block = 28; continue; }
                case 5:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o5 = api.java.io.InputStreamReader.$allocate();
                        o6 = api.java.io.ByteArrayInputStream.$allocate();
                        o7 = ((api.io.sentry.Y1) o2).E();
                        ((api.java.io.ByteArrayInputStream) o6).$init(o7);
                        o7 = api.io.sentry.R0.i;
                        ((api.java.io.InputStreamReader) o5).$init(o6, o7);
                        ((api.java.io.BufferedReader) o3).$init(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.io.sentry.R0) self).g;
                        o6 = api.io.sentry.a2.class;
                        o5 = ((api.io.sentry.Z) o5).c(o3, o6);
                        o5 = bridge.Runtime.cast(o5, api.io.sentry.a2.class);
                        if (o5 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.io.sentry.R0) self).l(o2, i1);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o2 = caughtError;
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.io.sentry.u1) o5).L();
                        if (o2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.io.sentry.u1) o5).L();
                        o2 = ((api.io.sentry.protocol.p) o2).e();
                        api.io.sentry.util.j.s(arg2, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.io.sentry.B1) arg1).b();
                        o2 = ((api.io.sentry.C1) o2).a();
                        if (o2 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o2 = ((api.io.sentry.B1) arg1).b();
                        o2 = ((api.io.sentry.C1) o2).a();
                        o6 = ((api.io.sentry.u1) o5).G();
                        i2 = ((api.io.sentry.protocol.r) o2).$equals(o6);
                        if (i2 != 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.io.sentry.u1) o5).G();
                        ((api.io.sentry.R0) self).o(arg1, o2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 1; continue;
                case 16:
                    o2 = caughtError;
                    block = 27; continue;
                case 17:
                    try {
                        o2 = ((api.io.sentry.R0) self).e;
                        ((api.io.sentry.O) o2).z(o5, arg2);
                        ((api.io.sentry.R0) self).m(i1);
                        i2 = ((api.io.sentry.R0) self).q(arg2);
                        if (i2 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        o2 = ((api.io.sentry.u1) o5).G();
                        ((api.io.sentry.R0) self).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.Reader) o3).close();
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 20:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 21:
                    block = 54; continue;
                case 22:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    block = 26; continue;
                case 24:
                    o3 = caughtError;
                case 25:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 26:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 27:
                    o3 = ((api.io.sentry.R0) self).h;
                    o5 = api.io.sentry.h2.ERROR;
                    ((api.io.sentry.ILogger) o3).b(o5, o4, o2);
                    block = 54; continue;
                case 28:
                    o3 = api.io.sentry.g2.Transaction;
                    o5 = ((api.io.sentry.Y1) o2).F();
                    o5 = ((api.io.sentry.Z1) o5).b();
                    i3 = ((api.java.lang.Object) o3).$equals(o5);
                    if (i3 == 0) { block = 52; continue; }
                case 29:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o5 = api.java.io.InputStreamReader.$allocate();
                        o6 = api.java.io.ByteArrayInputStream.$allocate();
                        o7 = ((api.io.sentry.Y1) o2).E();
                        ((api.java.io.ByteArrayInputStream) o6).$init(o7);
                        o7 = api.io.sentry.R0.i;
                        ((api.java.io.InputStreamReader) o5).$init(o6, o7);
                        ((api.java.io.BufferedReader) o3).$init(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 30:
                    try {
                        o5 = ((api.io.sentry.R0) self).g;
                        o6 = api.io.sentry.protocol.y.class;
                        o5 = ((api.io.sentry.Z) o5).c(o3, o6);
                        o5 = bridge.Runtime.cast(o5, api.io.sentry.protocol.y.class);
                        if (o5 != null) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 31:
                    try {
                        ((api.io.sentry.R0) self).l(o2, i1);
                        block = 44; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 32:
                    try {
                        o2 = caughtError;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 33:
                    try {
                        o2 = ((api.io.sentry.B1) arg1).b();
                        o2 = ((api.io.sentry.C1) o2).a();
                        if (o2 == null) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 34:
                    try {
                        o2 = ((api.io.sentry.B1) arg1).b();
                        o2 = ((api.io.sentry.C1) o2).a();
                        o6 = ((api.io.sentry.u1) o5).G();
                        i2 = ((api.io.sentry.protocol.r) o2).$equals(o6);
                        if (i2 != 0) { block = 39; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 35:
                    try {
                        o2 = ((api.io.sentry.u1) o5).G();
                        ((api.io.sentry.R0) self).o(arg1, o2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 36:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 37:
                    block = 1; continue;
                case 38:
                    o2 = caughtError;
                    block = 51; continue;
                case 39:
                    try {
                        o2 = ((api.io.sentry.B1) arg1).b();
                        o2 = ((api.io.sentry.C1) o2).c();
                        o6 = ((api.io.sentry.u1) o5).C();
                        o6 = ((api.io.sentry.protocol.c) o6).e();
                        if (o6 == null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 40:
                    try {
                        o6 = ((api.io.sentry.u1) o5).C();
                        o6 = ((api.io.sentry.protocol.c) o6).e();
                        o7 = ((api.io.sentry.R0) self).i(o2);
                        ((api.io.sentry.L2) o6).n(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 41:
                    try {
                        o6 = ((api.io.sentry.R0) self).e;
                        ((api.io.sentry.O) o6).r(o5, o2, arg2);
                        ((api.io.sentry.R0) self).m(i1);
                        i2 = ((api.io.sentry.R0) self).q(arg2);
                        if (i2 != 0) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 42:
                    try {
                        o2 = ((api.io.sentry.u1) o5).G();
                        ((api.io.sentry.R0) self).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 32; continue;
                    }
                case 43:
                    try {
                        ((api.java.io.Reader) o3).close();
                        block = 58; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 44:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 45:
                    block = 54; continue;
                case 46:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 48; continue;
                    }
                case 47:
                    block = 50; continue;
                case 48:
                    o3 = caughtError;
                case 49:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 50:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 38; continue;
                    }
                case 51:
                    o3 = ((api.io.sentry.R0) self).h;
                    o5 = api.io.sentry.h2.ERROR;
                    ((api.io.sentry.ILogger) o3).b(o5, o4, o2);
                    block = 54; continue;
                case 52:
                    o3 = api.io.sentry.B1.$allocate();
                    o4 = ((api.io.sentry.B1) arg1).b();
                    o4 = ((api.io.sentry.C1) o4).a();
                    o5 = ((api.io.sentry.B1) arg1).b();
                    o5 = ((api.io.sentry.C1) o5).b();
                    ((api.io.sentry.B1) o3).$init(o4, o5, o2);
                    o4 = ((api.io.sentry.R0) self).e;
                    ((api.io.sentry.O) o4).m(o3, arg2);
                    o3 = ((api.io.sentry.R0) self).h;
                    o4 = api.io.sentry.h2.DEBUG;
                    o5 = ((api.io.sentry.Y1) o2).F();
                    o5 = ((api.io.sentry.Z1) o5).b();
                    o5 = ((api.io.sentry.g2) o5).getItemType();
                    o6 = api.java.lang.Integer.valueOf(i1);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5, (api.java.lang.Object) o6};
                    o6 = "%s item %d is being captured.";
                    ((api.io.sentry.ILogger) o3).c(o4, o6, o5);
                    i3 = ((api.io.sentry.R0) self).q(arg2);
                    if (i3 != 0) { block = 54; continue; }
                case 53:
                    arg1 = ((api.io.sentry.R0) self).h;
                    arg2 = api.io.sentry.h2.WARNING;
                    o0 = ((api.io.sentry.Y1) o2).F();
                    o0 = ((api.io.sentry.Z1) o0).b();
                    o0 = ((api.io.sentry.g2) o0).getItemType();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Timed out waiting for item type submission: %s";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    block = 58; continue;
                case 54:
                    o2 = api.io.sentry.util.j.g(arg2);
                    i3 = (o2 instanceof api.io.sentry.hints.p ? 1 : 0);
                    if (i3 == 0) { block = 57; continue; }
                case 55:
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.hints.p.class);
                    i2 = ((api.io.sentry.hints.p) o2).f();
                    if (i2 != 0) { block = 57; continue; }
                case 56:
                    arg1 = ((api.io.sentry.R0) self).h;
                    arg2 = api.io.sentry.h2.WARNING;
                    o0 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Envelope had a failed capture at item %d. No more items will be sent.";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o1, o0);
                    block = 58; continue;
                case 57:
                    o2 = api.io.sentry.Q0.$allocate();
                    ((api.io.sentry.Q0) o2).$init();
                    o3 = api.io.sentry.hints.j.class;
                    api.io.sentry.util.j.o(arg2, o3, o2);
                    block = 1; continue;
                case 58:
                    return;
            }
        }
    }

    /** q(Lio/sentry/C;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.io.sentry.util.j.g(arg1);
                    i0 = (arg1 instanceof api.io.sentry.hints.i ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.hints.i.class);
                    iA1 = ((api.io.sentry.hints.i) arg1).e();
                    return iA1;
                case 2:
                    o0 = api.io.sentry.hints.i.class;
                    o1 = ((api.io.sentry.R0) self).h;
                    api.io.sentry.util.n.a(o0, arg1, o1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }
}
