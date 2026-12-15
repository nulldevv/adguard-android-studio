package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j$o) */
public final class HttpsFilteringManagerImpl$o {
    /** LJ/j; */
    public Object e;
    /** LJ/q; */
    public Object i;
    /** Landroid/net/Uri; */
    public Object j;

    /** <init>(LJ/j;LJ/q;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.J.HttpsFilteringManagerImpl$o) self).e = arg1;
        ((api.J.HttpsFilteringManagerImpl$o) self).i = arg2;
        ((api.J.HttpsFilteringManagerImpl$o) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.J.HttpsFilteringManagerImpl$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                    o1 = ((api.J.HttpsFilteringManagerImpl$o) self).i;
                    o0 = api.J.HttpsFilteringManagerImpl.R0(o0, o1);
                case 1:
                    try {
                        o1 = ((api.J.HttpsFilteringManagerImpl$o) self).j;
                        if (o1 == null) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                        o1 = api.J.HttpsFilteringManagerImpl.U0(o1);
                        o2 = ((api.J.HttpsFilteringManagerImpl$o) self).j;
                        o1 = ((api.l4.FileSystemAdapter) o1).e(o2);
                        o2 = api.g5.FileValidator.a;
                        o3 = "crt";
                        ((api.g5.FileValidator) o2).a(o1, o3);
                        if (o0 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.J.CertKeyPair) o0).a();
                        if (o0 == null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                        o2 = api.J.HttpsFilteringManagerImpl.U0(o2);
                        o3 = ((api.J.HttpsFilteringManagerImpl$o) self).j;
                        o2 = ((api.l4.FileSystemAdapter) o2).u(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 14; continue; }
                case 6:
                    try {
                        ((api.java.io.OutputStream) o2).write(o0);
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        api.q7.Closeable.a(o2, o3);
                        o3 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 14; continue;
                case 9:
                    o0 = caughtError;
                    block = 19; continue;
                case 10:
                    o0 = caughtError;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                case 13:
                    try {
                        api.q7.Closeable.a(o2, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        if (o3 == null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                        o0 = api.J.HttpsFilteringManagerImpl.D(o0);
                        o2 = api.J.HttpsFilteringManager$c$b.$allocate();
                        ((api.J.HttpsFilteringManager$c$b) o2).$init(o1);
                        o1 = api.J.HttpsFilteringManager$c$b.class;
                        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                        ((api.m3.Bus$e) o0).a(o1, o2);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o0 = api.java.io.IOException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Unable to open a file ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = " to export a certificate CA";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.io.IOException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o0 = api.java.lang.Exception.$allocate();
                        o1 = "No certificate CA to export";
                        ((api.java.lang.Exception) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        o0 = api.java.io.IOException.$allocate();
                        o1 = "The passed URI is null, can\'t export CA certificate";
                        ((api.java.io.IOException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    o1 = api.J.HttpsFilteringManagerImpl.K1();
                    o2 = "The error occurred while exporting a certificate CA";
                    ((api.C3.AsyncLoggerDecorator) o1).error(o2, o0);
                    o0 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.D(o0);
                    o1 = api.J.HttpsFilteringManager$c$a.a;
                    o2 = api.J.HttpsFilteringManager$c$a.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                    o0 = ((api.J.HttpsFilteringManagerImpl$o) self).j;
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    return;
                case 21:
                    o0 = ((api.J.HttpsFilteringManagerImpl$o) self).e;
                    o0 = api.J.HttpsFilteringManagerImpl.U0(o0);
                    o1 = ((api.J.HttpsFilteringManagerImpl$o) self).j;
                    ((api.l4.FileSystemAdapter) o0).l(o1);
                case 22:
                    return;
            }
        }
    }
}
