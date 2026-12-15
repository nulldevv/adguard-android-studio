package lowered.io.sentry.clientreport;

/** DiscardedEvent.java (io.sentry.clientreport.g$a) */
public final class DiscardedEvent$a {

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
        arg1 = ((api.io.sentry.clientreport.DiscardedEvent$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/clientreport/g; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i5 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    o4 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o5 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    o6 = "category";
                    o7 = "reason";
                    o8 = "quantity";
                    if (o4 != o5) { block = 20; continue; }
                case 2:
                    o4 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o4).$hashCode();
                    i5 = ((api.java.lang.String) o4).$hashCode();
                    i9 = -1;
                    switch (i5) {
                        case -1285004149: block = 10; continue;
                        case -934964668: block = 7; continue;
                        case 50511102: block = 4; continue;
                    }
                case 3:
                    block = 13; continue;
                case 4:
                    i5 = ((api.java.lang.String) o4).$equals(o6);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i9 = 2;
                    block = 13; continue;
                case 7:
                    i5 = ((api.java.lang.String) o4).$equals(o7);
                    if (i5 != 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i9 = 1;
                    block = 13; continue;
                case 10:
                    i5 = ((api.java.lang.String) o4).$equals(o8);
                    if (i5 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i9 = 0;
                    o9 = null;
                case 13:
                    switch (i9) {
                        case 0: block = 19; continue;
                        case 1: block = 18; continue;
                        case 2: block = 17; continue;
                    }
                case 14:
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                case 16:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o3, o4);
                    block = 1; continue;
                case 17:
                    o1 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 18:
                    o0 = ((api.io.sentry.ObjectReader) arg1).P();
                    block = 1; continue;
                case 19:
                    o2 = ((api.io.sentry.ObjectReader) arg1).F();
                    block = 1; continue;
                case 20:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    if (o0 == null) { block = 26; continue; }
                case 21:
                    if (o1 == null) { block = 25; continue; }
                case 22:
                    if (o2 == null) { block = 24; continue; }
                case 23:
                    arg1 = api.io.sentry.clientreport.DiscardedEvent.$allocate();
                    ((api.io.sentry.clientreport.DiscardedEvent) arg1).$init(o0, o1, o2);
                    ((api.io.sentry.clientreport.DiscardedEvent) arg1).d(o3);
                    return arg1;
                case 24:
                    arg1 = ((api.io.sentry.clientreport.DiscardedEvent$a) self).c(o8, arg2);
                    throw (Throwable) arg1;
                case 25:
                    arg1 = ((api.io.sentry.clientreport.DiscardedEvent$a) self).c(o6, arg2);
                    throw (Throwable) arg1;
                case 26:
                    arg1 = ((api.io.sentry.clientreport.DiscardedEvent$a) self).c(o7, arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
