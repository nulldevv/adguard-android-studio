package lowered.io.sentry;

/** SentryEnvelopeItemHeader.java (io.sentry.Z1) */
public final class SentryEnvelopeItemHeader {
    public String e;
    public String i;
    /** Lio/sentry/g2; */
    public Object j;
    public int k;
    /** Ljava/util/concurrent/Callable; */
    public Object l;
    public String m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>(Lio/sentry/g2;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "type is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryItemType.class);
        ((api.io.sentry.SentryEnvelopeItemHeader) self).j = arg1;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).e = arg3;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).k = arg2;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).i = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).l = arg1;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).m = arg5;
        return;
    }

    /** <init>(Lio/sentry/g2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.io.sentry.SentryEnvelopeItemHeader) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lio/sentry/g2;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "type is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryItemType.class);
        ((api.io.sentry.SentryEnvelopeItemHeader) self).j = arg1;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).e = arg3;
        iA1 = -1;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).k = iA1;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).i = arg4;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).l = arg2;
        ((api.io.sentry.SentryEnvelopeItemHeader) self).m = arg5;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.java.util.concurrent.Callable) o0).call();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                        i0 = ((api.java.lang.Integer) o0).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return i0;
                case 3:
                    i0 = -1;
                    return i0;
                case 4:
                    i0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).k;
                    return i0;
            }
        }
    }

    /** b()Lio/sentry/g2; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).j;
        return o0;
    }

    /** c(Ljava/util/Map;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryEnvelopeItemHeader) self).n = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "content_type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryEnvelopeItemHeader) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "filename";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryEnvelopeItemHeader) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryEnvelopeItemHeader) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).m;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "attachment_type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryEnvelopeItemHeader) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = "length";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryEnvelopeItemHeader) self).a();
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.SentryEnvelopeItemHeader) self).n;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.SentryEnvelopeItemHeader) self).n;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 8; continue;
                case 10:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
