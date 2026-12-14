package lowered.io.sentry;

/** io.sentry.s0 */
public final class s0 {
    /** Ljava/nio/charset/Charset; */
    public static Object c;
    /** Lio/sentry/q2; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.s0.c = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.s0) self).a = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.io.sentry.s0) self).b = arg1;
        o0 = api.io.sentry.protocol.a$a.$allocate();
        ((api.io.sentry.protocol.a$a) o0).$init();
        o1 = api.io.sentry.protocol.a.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.e$a.$allocate();
        ((api.io.sentry.e$a) o0).$init();
        o1 = api.io.sentry.e.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.b$a.$allocate();
        ((api.io.sentry.protocol.b$a) o0).$init();
        o1 = api.io.sentry.protocol.b.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.c$a.$allocate();
        ((api.io.sentry.protocol.c$a) o0).$init();
        o1 = api.io.sentry.protocol.c.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.DebugImage$a.$allocate();
        ((api.io.sentry.protocol.DebugImage$a) o0).$init();
        o1 = api.io.sentry.protocol.DebugImage.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.d$a.$allocate();
        ((api.io.sentry.protocol.d$a) o0).$init();
        o1 = api.io.sentry.protocol.d.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.e$a.$allocate();
        ((api.io.sentry.protocol.e$a) o0).$init();
        o1 = api.io.sentry.protocol.e.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.e$b$a.$allocate();
        ((api.io.sentry.protocol.e$b$a) o0).$init();
        o1 = api.io.sentry.protocol.e$b.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.g$a.$allocate();
        ((api.io.sentry.protocol.g$a) o0).$init();
        o1 = api.io.sentry.protocol.g.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.h$a.$allocate();
        ((api.io.sentry.protocol.h$a) o0).$init();
        o1 = api.io.sentry.protocol.h.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.i$a.$allocate();
        ((api.io.sentry.protocol.i$a) o0).$init();
        o1 = api.io.sentry.protocol.i.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.j$a.$allocate();
        ((api.io.sentry.protocol.j$a) o0).$init();
        o1 = api.io.sentry.protocol.j.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.k$a.$allocate();
        ((api.io.sentry.protocol.k$a) o0).$init();
        o1 = api.io.sentry.protocol.k.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.l$a.$allocate();
        ((api.io.sentry.protocol.l$a) o0).$init();
        o1 = api.io.sentry.protocol.l.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.V0$b.$allocate();
        ((api.io.sentry.V0$b) o0).$init();
        o1 = api.io.sentry.V0.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.W0$a.$allocate();
        ((api.io.sentry.W0$a) o0).$init();
        o1 = api.io.sentry.W0.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.profilemeasurements.a$a.$allocate();
        ((api.io.sentry.profilemeasurements.a$a) o0).$init();
        o1 = api.io.sentry.profilemeasurements.a.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.profilemeasurements.b$a.$allocate();
        ((api.io.sentry.profilemeasurements.b$a) o0).$init();
        o1 = api.io.sentry.profilemeasurements.b.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.m$a.$allocate();
        ((api.io.sentry.protocol.m$a) o0).$init();
        o1 = api.io.sentry.protocol.m.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.a1$b.$allocate();
        ((api.io.sentry.a1$b) o0).$init();
        o1 = api.io.sentry.a1.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.a$a.$allocate();
        ((api.io.sentry.rrweb.a$a) o0).$init();
        o1 = api.io.sentry.rrweb.a.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.c$a.$allocate();
        ((api.io.sentry.rrweb.c$a) o0).$init();
        o1 = api.io.sentry.rrweb.c.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.e$a.$allocate();
        ((api.io.sentry.rrweb.e$a) o0).$init();
        o1 = api.io.sentry.rrweb.e.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.f$a.$allocate();
        ((api.io.sentry.rrweb.f$a) o0).$init();
        o1 = api.io.sentry.rrweb.f.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.g$a.$allocate();
        ((api.io.sentry.rrweb.g$a) o0).$init();
        o1 = api.io.sentry.rrweb.g.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.h$a.$allocate();
        ((api.io.sentry.rrweb.h$a) o0).$init();
        o1 = api.io.sentry.rrweb.h.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.rrweb.i$a.$allocate();
        ((api.io.sentry.rrweb.i$a) o0).$init();
        o1 = api.io.sentry.rrweb.i.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.o$a.$allocate();
        ((api.io.sentry.protocol.o$a) o0).$init();
        o1 = api.io.sentry.protocol.o.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.p$a.$allocate();
        ((api.io.sentry.protocol.p$a) o0).$init();
        o1 = api.io.sentry.protocol.p.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.C1$a.$allocate();
        ((api.io.sentry.C1$a) o0).$init();
        o1 = api.io.sentry.C1.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.Z1$a.$allocate();
        ((api.io.sentry.Z1$a) o0).$init();
        o1 = api.io.sentry.Z1.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.a2$a.$allocate();
        ((api.io.sentry.a2$a) o0).$init();
        o1 = api.io.sentry.a2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.q$a.$allocate();
        ((api.io.sentry.protocol.q$a) o0).$init();
        o1 = api.io.sentry.protocol.q.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.g2$a.$allocate();
        ((api.io.sentry.g2$a) o0).$init();
        o1 = api.io.sentry.g2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.h2$a.$allocate();
        ((api.io.sentry.h2$a) o0).$init();
        o1 = api.io.sentry.h2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.i2$a.$allocate();
        ((api.io.sentry.i2$a) o0).$init();
        o1 = api.io.sentry.i2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.s$a.$allocate();
        ((api.io.sentry.protocol.s$a) o0).$init();
        o1 = api.io.sentry.protocol.s.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.t$a.$allocate();
        ((api.io.sentry.protocol.t$a) o0).$init();
        o1 = api.io.sentry.protocol.t.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.r2$a.$allocate();
        ((api.io.sentry.r2$a) o0).$init();
        o1 = api.io.sentry.r2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.u$a.$allocate();
        ((api.io.sentry.protocol.u$a) o0).$init();
        o1 = api.io.sentry.protocol.u.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.v$a.$allocate();
        ((api.io.sentry.protocol.v$a) o0).$init();
        o1 = api.io.sentry.protocol.v.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.w$a.$allocate();
        ((api.io.sentry.protocol.w$a) o0).$init();
        o1 = api.io.sentry.protocol.w.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.s1$a.$allocate();
        ((api.io.sentry.s1$a) o0).$init();
        o1 = api.io.sentry.s1.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.x$a.$allocate();
        ((api.io.sentry.protocol.x$a) o0).$init();
        o1 = api.io.sentry.protocol.x.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.y$a.$allocate();
        ((api.io.sentry.protocol.y$a) o0).$init();
        o1 = api.io.sentry.protocol.y.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.F2$a.$allocate();
        ((api.io.sentry.F2$a) o0).$init();
        o1 = api.io.sentry.F2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.L2$a.$allocate();
        ((api.io.sentry.L2$a) o0).$init();
        o1 = api.io.sentry.L2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.N2$a.$allocate();
        ((api.io.sentry.N2$a) o0).$init();
        o1 = api.io.sentry.N2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.P2$a.$allocate();
        ((api.io.sentry.P2$a) o0).$init();
        o1 = api.io.sentry.P2.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.B$a.$allocate();
        ((api.io.sentry.protocol.B$a) o0).$init();
        o1 = api.io.sentry.protocol.B.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.f$a.$allocate();
        ((api.io.sentry.protocol.f$a) o0).$init();
        o1 = api.io.sentry.protocol.f.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.d3$a.$allocate();
        ((api.io.sentry.d3$a) o0).$init();
        o1 = api.io.sentry.d3.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.clientreport.c$a.$allocate();
        ((api.io.sentry.clientreport.c$a) o0).$init();
        o1 = api.io.sentry.clientreport.c.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.D$a.$allocate();
        ((api.io.sentry.protocol.D$a) o0).$init();
        o1 = api.io.sentry.protocol.D.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        o0 = api.io.sentry.protocol.C$a.$allocate();
        ((api.io.sentry.protocol.C$a) o0).$init();
        o1 = api.io.sentry.protocol.C.class;
        ((api.java.util.Map) arg1).put(o1, o0);
        return;
    }

    /** a(Ljava/lang/Object;Ljava/io/Writer;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The entity is required.";
                    api.io.sentry.util.p.c(arg1, o0);
                    o0 = "The Writer object is required.";
                    api.io.sentry.util.p.c(arg2, o0);
                    o0 = ((api.io.sentry.s0) self).a;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.DEBUG;
                    i0 = ((api.io.sentry.ILogger) o0).d(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.s0) self).a;
                    i0 = ((api.io.sentry.q2) o0).isEnablePrettySerializationOutput();
                    o0 = ((api.io.sentry.s0) self).h(arg1, i0);
                    o2 = ((api.io.sentry.s0) self).a;
                    o2 = ((api.io.sentry.q2) o2).getLogger();
                    o3 = "Serializing object: %s";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.io.sentry.ILogger) o2).c(o1, o3, o0);
                case 2:
                    o0 = api.io.sentry.p0.$allocate();
                    o1 = ((api.io.sentry.s0) self).a;
                    i1 = ((api.io.sentry.q2) o1).getMaxDepth();
                    ((api.io.sentry.p0) o0).$init(arg2, i1);
                    o1 = ((api.io.sentry.s0) self).a;
                    o1 = ((api.io.sentry.q2) o1).getLogger();
                    ((api.io.sentry.p0) o0).y(o1, arg1);
                    ((api.java.io.Writer) arg2).flush();
                    return;
            }
        }
    }

    /** b(Lio/sentry/B1;Ljava/io/OutputStream;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\n";
                    o1 = "The SentryEnvelope object is required.";
                    api.io.sentry.util.p.c(arg1, o1);
                    o1 = "The Stream object is required.";
                    api.io.sentry.util.p.c(arg2, o1);
                    o1 = api.java.io.BufferedOutputStream.$allocate();
                    ((api.java.io.BufferedOutputStream) o1).$init(arg2);
                    o2 = api.java.io.BufferedWriter.$allocate();
                    o3 = api.java.io.OutputStreamWriter.$allocate();
                    o4 = api.io.sentry.s0.c;
                    ((api.java.io.OutputStreamWriter) o3).$init$2(o1, o4);
                    ((api.java.io.BufferedWriter) o2).$init(o3);
                case 1:
                    try {
                        o1 = ((api.io.sentry.B1) arg1).b();
                        o3 = api.io.sentry.p0.$allocate();
                        o4 = ((api.io.sentry.s0) self).a;
                        i4 = ((api.io.sentry.q2) o4).getMaxDepth();
                        ((api.io.sentry.p0) o3).$init(o2, i4);
                        o4 = ((api.io.sentry.s0) self).a;
                        o4 = ((api.io.sentry.q2) o4).getLogger();
                        ((api.io.sentry.C1) o1).serialize(o3, o4);
                        ((api.java.io.Writer) o2).write(o0);
                        arg1 = ((api.io.sentry.B1) arg1).c();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.io.sentry.Y1.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.io.sentry.Y1) o1).E();
                        o1 = ((api.io.sentry.Y1) o1).F();
                        o4 = api.io.sentry.p0.$allocate();
                        o5 = ((api.io.sentry.s0) self).a;
                        i5 = ((api.io.sentry.q2) o5).getMaxDepth();
                        ((api.io.sentry.p0) o4).$init(o2, i5);
                        o5 = ((api.io.sentry.s0) self).a;
                        o5 = ((api.io.sentry.q2) o5).getLogger();
                        ((api.io.sentry.Z1) o1).serialize(o4, o5);
                        ((api.java.io.Writer) o2).write(o0);
                        ((api.java.io.Writer) o2).flush();
                        ((api.java.io.OutputStream) arg2).write(o3);
                        ((api.java.io.Writer) o2).write(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    o1 = caughtError;
                case 8:
                    try {
                        o3 = ((api.io.sentry.s0) self).a;
                        o3 = ((api.io.sentry.q2) o3).getLogger();
                        o4 = api.io.sentry.h2.ERROR;
                        o5 = "Failed to create envelope item. Dropping it.";
                        ((api.io.sentry.ILogger) o3).b(o4, o5, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    block = 2; continue;
                case 10:
                    ((api.java.io.Writer) o2).flush();
                    return;
                case 11:
                    ((api.java.io.Writer) o2).flush();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.io.sentry.n0.$allocate();
                        ((api.io.sentry.n0) o1).$init(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.io.sentry.s0) self).b;
                        arg1 = ((api.java.util.Map) arg1).get(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.h0.class);
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.io.sentry.s0) self).a;
                        o2 = ((api.io.sentry.q2) o2).getLogger();
                        arg1 = ((api.io.sentry.h0) arg1).a(o1, o2);
                        arg1 = ((api.java.lang.Class) arg2).cast(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.io.sentry.n0) o1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 18; continue;
                case 7:
                    arg1 = caughtError;
                    block = 13; continue;
                case 8:
                    try {
                        iA1 = ((api.io.sentry.s0) self).g(arg2);
                        if (iA1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.io.sentry.n0) o1).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        ((api.io.sentry.n0) o1).close();
                        return arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        ((api.io.sentry.n0) o1).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    return o0;
                case 13:
                    try {
                        ((api.io.sentry.n0) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    arg2 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    arg2 = ((api.io.sentry.s0) self).a;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error when deserializing";
                    ((api.io.sentry.ILogger) arg2).b(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** d(Ljava/io/InputStream;)Lio/sentry/B1; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "The InputStream object is required.";
                    api.io.sentry.util.p.c(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.io.sentry.s0) self).a;
                        o0 = ((api.io.sentry.q2) o0).getEnvelopeReader();
                        arg1 = ((api.io.sentry.M) o0).a(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.io.sentry.s0) self).a;
                    o0 = ((api.io.sentry.q2) o0).getLogger();
                    o1 = api.io.sentry.h2.ERROR;
                    o2 = "Error deserializing envelope.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** e(Ljava/io/Reader;Ljava/lang/Class;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.io.sentry.n0.$allocate();
                        ((api.io.sentry.n0) o0).$init(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        arg1 = api.java.util.Collection.class;
                        iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                        if (iA1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        if (arg3 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.io.sentry.n0) o0).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.io.sentry.n0) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 19; continue;
                case 7:
                    arg1 = caughtError;
                    block = 14; continue;
                case 8:
                    try {
                        arg1 = ((api.io.sentry.s0) self).a;
                        arg1 = ((api.io.sentry.q2) arg1).getLogger();
                        arg1 = ((api.io.sentry.n0) o0).H0(arg1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        ((api.io.sentry.n0) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    return arg1;
                case 11:
                    try {
                        arg1 = ((api.io.sentry.n0) o0).y0();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        ((api.io.sentry.n0) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    return arg1;
                case 14:
                    try {
                        ((api.io.sentry.n0) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    arg2 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 19:
                    arg2 = ((api.io.sentry.s0) self).a;
                    arg2 = ((api.io.sentry.q2) arg2).getLogger();
                    arg3 = api.io.sentry.h2.ERROR;
                    o0 = "Error when deserializing";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(Ljava/util/Map;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.io.sentry.s0) self).h(arg1, i0);
        return arg1;
    }

    /** g(Ljava/lang/Class;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = api.java.lang.String.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.java.util.Map.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/Object;Z)Ljava/lang/String; */
    public static Object h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.StringWriter.$allocate();
                    ((api.java.io.StringWriter) o0).$init();
                    o1 = api.io.sentry.p0.$allocate();
                    o2 = ((api.io.sentry.s0) self).a;
                    i2 = ((api.io.sentry.q2) o2).getMaxDepth();
                    ((api.io.sentry.p0) o1).$init(o0, i2);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = "\t";
                    ((api.io.sentry.p0) o1).v(oA2);
                case 2:
                    oA2 = ((api.io.sentry.s0) self).a;
                    oA2 = ((api.io.sentry.q2) oA2).getLogger();
                    ((api.io.sentry.p0) o1).y(oA2, arg1);
                    arg1 = ((api.java.io.StringWriter) o0).$toString();
                    return arg1;
            }
        }
    }
}
