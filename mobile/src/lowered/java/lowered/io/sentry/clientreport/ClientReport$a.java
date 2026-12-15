package lowered.io.sentry.clientreport;

/** ClientReport.java (io.sentry.clientreport.c$a) */
public final class ClientReport$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** c(Ljava/lang/String;Lio/sentry/ILogger;)Ljava/lang/Exception; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Missing required field \"";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "\"";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.IllegalStateException.$allocate();
        ((api.java.lang.IllegalStateException) o0).$init(arg1);
        o1 = api.io.sentry.SentryLevel.ERROR;
        ((api.io.sentry.ILogger) arg2).b(o1, arg1, o0);
        return o0;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.clientreport.ClientReport$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/clientreport/c; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    o3 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o4 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o5 = "timestamp";
                    o6 = "discarded_events";
                    if (o3 != o4) { block = 9; continue; }
                case 2:
                    o3 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o3).$hashCode();
                    i4 = ((api.java.lang.String) o3).$equals(o6);
                    if (i4 != 0) { block = 8; continue; }
                case 3:
                    i4 = ((api.java.lang.String) o3).$equals(o5);
                    if (i4 != 0) { block = 7; continue; }
                case 4:
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                case 6:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o2, o3);
                    block = 1; continue;
                case 7:
                    o1 = ((api.io.sentry.ObjectReader) arg1).d0(arg2);
                    block = 1; continue;
                case 8:
                    o3 = api.io.sentry.clientreport.DiscardedEvent$a.$allocate();
                    ((api.io.sentry.clientreport.DiscardedEvent$a) o3).$init();
                    o3 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o3);
                    ((api.java.util.List) o0).addAll(o3);
                    block = 1; continue;
                case 9:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    if (o1 == null) { block = 13; continue; }
                case 10:
                    iA1 = ((api.java.util.List) o0).isEmpty();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    arg1 = api.io.sentry.clientreport.ClientReport.$allocate();
                    ((api.io.sentry.clientreport.ClientReport) arg1).$init(o1, o0);
                    ((api.io.sentry.clientreport.ClientReport) arg1).b(o2);
                    return arg1;
                case 12:
                    arg1 = ((api.io.sentry.clientreport.ClientReport$a) self).c(o6, arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = ((api.io.sentry.clientreport.ClientReport$a) self).c(o5, arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
