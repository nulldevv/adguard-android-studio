package lowered.io.sentry;

/** UserFeedback.java (io.sentry.d3) */
public final class UserFeedback {
    /** Lio/sentry/protocol/r; */
    public Object e;
    public String i;
    public String j;
    public String k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>(Lio/sentry/protocol/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.UserFeedback) self).e = arg1;
        ((api.io.sentry.UserFeedback) self).i = arg2;
        ((api.io.sentry.UserFeedback) self).j = arg3;
        ((api.io.sentry.UserFeedback) self).k = arg4;
        return;
    }

    /** a(Ljava/util/Map;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.UserFeedback) self).l = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "event_id";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o0 = ((api.io.sentry.UserFeedback) self).e;
                    ((api.io.sentry.protocol.SentryId) o0).serialize(arg1, arg2);
                    o0 = ((api.io.sentry.UserFeedback) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.UserFeedback) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.UserFeedback) self).j;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "email";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.UserFeedback) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.UserFeedback) self).k;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "comments";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.UserFeedback) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.UserFeedback) self).l;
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
                    o2 = ((api.io.sentry.UserFeedback) self).l;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 8; continue;
                case 10:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "UserFeedback{eventId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.UserFeedback) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", name=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.io.sentry.UserFeedback) self).i;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 39;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = ", email=\'";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.io.sentry.UserFeedback) self).j;
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = ", comments=\'";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.io.sentry.UserFeedback) self).k;
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
