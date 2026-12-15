package lowered.io.sentry;

/** Dsn.java (io.sentry.r) */
public final class Dsn {
    public String a;
    public String b;
    public String c;
    public String d;
    /** Ljava/net/URI; */
    public Object e;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "/";
                    ((api.java.lang.Object) self).$init();
                case 1:
                    try {
                        o1 = "The DSN is required.";
                        api.io.sentry.util.Objects.c(arg1, o1);
                        o1 = api.java.net.URI.$allocate();
                        ((api.java.net.URI) o1).$init(arg1);
                        arg1 = ((api.java.net.URI) o1).normalize();
                        o2 = ((api.java.net.URI) arg1).getScheme();
                        o1 = "http";
                        i1 = ((api.java.lang.String) o1).equalsIgnoreCase(o2);
                        if (i1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = "https";
                        i1 = ((api.java.lang.String) o1).equalsIgnoreCase(o2);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Invalid DSN scheme: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.net.URI) arg1).getUserInfo();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    o3 = "Invalid DSN: No public key provided.";
                    if (o1 == null) { block = 22; continue; }
                case 8:
                    try {
                        i4 = ((api.java.lang.String) o1).isEmpty();
                        if (i4 != 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o4 = ":";
                        i5 = -1;
                        o1 = ((api.java.lang.String) o1).split(o4, i5);
                        i4 = 0;
                        o4 = null;
                        o5 = ((Object[]) o1)[i4];
                        ((api.io.sentry.Dsn) self).d = o5;
                        if (o5 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.java.lang.String) o5).isEmpty();
                        if (i5 != 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i3 = java.lang.reflect.Array.getLength(o1);
                        i5 = 1;
                        if (i3 <= i5) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o1 = ((Object[]) o1)[i5];
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        ((api.io.sentry.Dsn) self).c = o1;
                        o1 = ((api.java.net.URI) arg1).getPath();
                        i3 = ((api.java.lang.String) o1).endsWith(o0);
                        if (i3 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        i3 = ((api.java.lang.String) o1).length();
                        i3 = i3 - i5;
                        o1 = ((api.java.lang.String) o1).substring(i4, i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        i3 = ((api.java.lang.String) o1).lastIndexOf(o0);
                        i3 = i3 + i5;
                        o4 = ((api.java.lang.String) o1).substring(i4, i3);
                        i5 = ((api.java.lang.String) o4).endsWith(o0);
                        if (i5 != 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        ((api.java.lang.StringBuilder) o5).append(o0);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        ((api.io.sentry.Dsn) self).b = o4;
                        o0 = ((api.java.lang.String) o1).substring(i3);
                        ((api.io.sentry.Dsn) self).a = o0;
                        i1 = ((api.java.lang.String) o0).isEmpty();
                        if (i1 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        o9 = api.java.net.URI.$allocate();
                        o5 = ((api.java.net.URI) arg1).getHost();
                        iA1 = ((api.java.net.URI) arg1).getPort();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o4);
                        o3 = "api/";
                        ((api.java.lang.StringBuilder) o1).append(o3);
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o6 = ((api.java.lang.StringBuilder) o1).$toString();
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i3 = 0;
                        o3 = null;
                        o1 = o9;
                        o4 = o5;
                        i5 = iA1;
                        ((api.java.net.URI) o1).$init(o2, o3, o4, i5, o6, o7, o8);
                        ((api.io.sentry.Dsn) self).e = o9;
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Invalid DSN: A Project Id is required.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o3);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o3);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Dsn) self).d;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Dsn) self).c;
        return o0;
    }

    /** c()Ljava/net/URI; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Dsn) self).e;
        return o0;
    }
}
