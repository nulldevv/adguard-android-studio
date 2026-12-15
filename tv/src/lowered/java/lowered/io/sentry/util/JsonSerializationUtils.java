package lowered.io.sentry.util;

/** JsonSerializationUtils.java (io.sentry.util.l) */
public final class JsonSerializationUtils {
    /** Ljava/nio/charset/Charset; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.util.JsonSerializationUtils.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/concurrent/atomic/AtomicIntegerArray;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerArray) arg1).length();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i3 = ((api.java.util.concurrent.atomic.AtomicIntegerArray) arg1).get(i2);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.List) o1).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** b(Lio/sentry/Z;Lio/sentry/ILogger;Lio/sentry/r0;)[B */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA0 = 0;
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
                        block = 6; continue;
                    }
                case 1:
                    try {
                        o1 = api.java.io.BufferedWriter.$allocate();
                        o2 = api.java.io.OutputStreamWriter.$allocate();
                        o3 = api.io.sentry.util.JsonSerializationUtils.a;
                        ((api.java.io.OutputStreamWriter) o2).$init$2(o0, o3);
                        ((api.java.io.BufferedWriter) o1).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        ((api.io.sentry.ISerializer) arg1).a(arg3, o1);
                        arg1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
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
                    arg1 = caughtError;
                case 9:
                    try {
                        ((api.java.io.Writer) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 13; continue;
                case 11:
                    arg3 = caughtError;
                case 12:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    arg3 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg3);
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
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Could not serialize serializable";
                    ((api.io.sentry.ILogger) arg2).b(arg3, o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/Calendar;)Ljava/util/Map; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        i1 = 1;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "year";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 2;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "month";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 5;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "dayOfMonth";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 11;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "hourOfDay";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 12;
        i1 = ((api.java.util.Calendar) arg1).get(i1);
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = "minute";
        ((api.java.util.Map) o0).put(o2, o1);
        i1 = 13;
        iA0 = ((api.java.util.Calendar) arg1).get(i1);
        arg1 = api.java.lang.Integer.valueOf(iA0);
        o1 = "second";
        ((api.java.util.Map) o0).put(o1, arg1);
        return o0;
    }
}
