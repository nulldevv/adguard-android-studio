package lowered.io.sentry;

/** ReplayRecording.java (io.sentry.a1) */
public final class ReplayRecording {
    /** Ljava/lang/Integer; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ReplayRecording) self).i;
        return o0;
    }

    /** b(Ljava/util/List;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ReplayRecording) self).i = arg1;
        return;
    }

    /** c(Ljava/lang/Integer;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ReplayRecording) self).e = arg1;
        return;
    }

    /** d(Ljava/util/Map;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ReplayRecording) self).j = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.ReplayRecording.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ReplayRecording.class);
                    o2 = ((api.io.sentry.ReplayRecording) self).e;
                    o3 = ((api.io.sentry.ReplayRecording) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.io.sentry.ReplayRecording) self).i;
                    arg1 = ((api.io.sentry.ReplayRecording) arg1).i;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.ReplayRecording) self).e;
        o1 = ((api.io.sentry.ReplayRecording) self).i;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.io.sentry.ReplayRecording) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "segment_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ReplayRecording) self).e;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 2:
                    o0 = ((api.io.sentry.ReplayRecording) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.ReplayRecording) self).j;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 4; continue;
                case 6:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    i0 = 1;
                    ((api.io.sentry.ObjectWriter) arg1).h(i0);
                    o0 = ((api.io.sentry.ReplayRecording) self).e;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "\n";
                    ((api.io.sentry.ObjectWriter) arg1).e(o0);
                case 8:
                    o0 = ((api.io.sentry.ReplayRecording) self).i;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o0);
                case 10:
                    iA2 = 0;
                    arg2 = null;
                    ((api.io.sentry.ObjectWriter) arg1).h(iA2);
                    return;
            }
        }
    }
}
