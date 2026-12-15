package lowered.io.sentry.protocol;

/** SdkVersion.java (io.sentry.protocol.p$a) */
public final class SdkVersion$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.protocol.SdkVersion$a) self).b(arg1, arg2);
        return arg1;
    }

    /** b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/protocol/p; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.io.sentry.ObjectReader) arg1).m();
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                    o4 = o3;
                case 1:
                    o5 = ((api.io.sentry.ObjectReader) arg1).peek();
                    o6 = api.io.sentry.vendor.gson.stream.JsonToken.NAME;
                    if (o5 != o6) { block = 26; continue; }
                case 2:
                    o5 = ((api.io.sentry.ObjectReader) arg1).a0();
                    ((api.java.lang.String) o5).$hashCode();
                    i6 = ((api.java.lang.String) o5).$hashCode();
                    i7 = -1;
                    switch (i6) {
                        case 3373707: block = 13; continue;
                        case 351608024: block = 10; continue;
                        case 750867693: block = 7; continue;
                        case 1487029535: block = 4; continue;
                    }
                case 3:
                    block = 16; continue;
                case 4:
                    o6 = "integrations";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    i7 = 3;
                    block = 16; continue;
                case 7:
                    o6 = "packages";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i7 = 2;
                    block = 16; continue;
                case 10:
                    o6 = "version";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    i7 = 1;
                    block = 16; continue;
                case 13:
                    o6 = "name";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i7 = 0;
                    o7 = null;
                case 16:
                    switch (i7) {
                        case 0: block = 25; continue;
                        case 1: block = 24; continue;
                        case 2: block = 22; continue;
                        case 3: block = 20; continue;
                    }
                case 17:
                    if (o4 != null) { block = 19; continue; }
                case 18:
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                case 19:
                    ((api.io.sentry.ObjectReader) arg1).T(arg2, o4, o5);
                    block = 1; continue;
                case 20:
                    o5 = ((api.io.sentry.ObjectReader) arg1).y0();
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    if (o5 == null) { block = 1; continue; }
                case 21:
                    ((api.java.util.List) o1).addAll(o5);
                    block = 1; continue;
                case 22:
                    o5 = api.io.sentry.protocol.SentryPackage$a.$allocate();
                    ((api.io.sentry.protocol.SentryPackage$a) o5).$init();
                    o5 = ((api.io.sentry.ObjectReader) arg1).H0(arg2, o5);
                    if (o5 == null) { block = 1; continue; }
                case 23:
                    ((api.java.util.List) o0).addAll(o5);
                    block = 1; continue;
                case 24:
                    o3 = ((api.io.sentry.ObjectReader) arg1).s();
                    block = 1; continue;
                case 25:
                    o2 = ((api.io.sentry.ObjectReader) arg1).s();
                    block = 1; continue;
                case 26:
                    ((api.io.sentry.ObjectReader) arg1).k();
                    if (o2 == null) { block = 30; continue; }
                case 27:
                    if (o3 == null) { block = 29; continue; }
                case 28:
                    arg1 = api.io.sentry.protocol.SdkVersion.$allocate();
                    ((api.io.sentry.protocol.SdkVersion) arg1).$init(o2, o3);
                    arg2 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) arg2).$init(o0);
                    api.io.sentry.protocol.SdkVersion.a(arg1, arg2);
                    arg2 = api.java.util.concurrent.CopyOnWriteArraySet.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArraySet) arg2).$init(o1);
                    api.io.sentry.protocol.SdkVersion.b(arg1, arg2);
                    ((api.io.sentry.protocol.SdkVersion) arg1).i(o4);
                    return arg1;
                case 29:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"version\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
                case 30:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Missing required field \"name\"";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    ((api.io.sentry.ILogger) arg2).b(o1, o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }
}
