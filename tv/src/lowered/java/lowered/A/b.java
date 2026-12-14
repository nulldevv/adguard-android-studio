package lowered.A;

/** A.b */
public final class b {
    /** LA/b$a; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Landroid/content/Context; */
    public Object a;
    public String b;
    public String c;
    /** Lt3/a; */
    public Object d;
    /** LT2/a; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A.b$a) o0).$init(o1);
        api.A.b.f = o0;
        o0 = api.F2.q.a;
        o1 = api.A.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.A.b.g = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lt3/a;LT2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A.b) self).a = arg1;
        ((api.A.b) self).b = arg2;
        ((api.A.b) self).c = arg3;
        ((api.A.b) self).d = arg4;
        ((api.A.b) self).e = arg5;
        return;
    }

    /** a(LA/b;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A.b) arg1).c;
        return arg1;
    }

    /** b()LA/b$c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.b.g;
                    o1 = ((api.A.b) self).b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Download extension from ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    o1 = api.t4.x.a;
                    o2 = ((api.A.b) self).b;
                    i1 = ((api.t4.x) o1).h(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 23; continue; }
                case 1:
                    try {
                        o1 = ((api.A.b) self).b;
                        o1 = api.android.net.Uri.parse(o1);
                        o3 = ((api.A.b) self).d;
                        o1 = ((api.o3.a) o3).d(o1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (o1 == null) { block = 17; continue; }
                case 3:
                    try {
                        o3 = api.V7.d.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o3 = api.y6.o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        api.y6.c.a(o4, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        api.y6.c.a(o1, o2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 18; continue;
                case 8:
                    o0 = caughtError;
                    block = 22; continue;
                case 9:
                    o0 = caughtError;
                    block = 14; continue;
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
                    o3 = caughtError;
                case 13:
                    try {
                        api.y6.c.a(o4, o0);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o3 = caughtError;
                case 16:
                    try {
                        api.y6.c.a(o1, o0);
                        throw (Throwable) o3;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        o3 = o2;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        if (o3 != null) { block = 20; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        o1 = ((api.A.b) self).b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "File with extension not found by uri ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.n) o0).warn(o1);
                        o0 = api.A.b$c.$allocate();
                        o1 = api.A.b$b.LocalFileNotFound;
                        o3 = ((api.A.b) self).b;
                        ((api.A.b$c) o0).$init(o2, o1, o3);
                        block = 21; continue;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        o0 = api.A.b$c.$allocate();
                        o1 = api.A.b$b.AllOkay;
                        o4 = ((api.A.b) self).b;
                        ((api.A.b$c) o0).$init(o3, o1, o4);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    return o0;
                case 22:
                    o1 = api.A.b.g;
                    o3 = ((api.A.b) self).b;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "The error occurred while opening input stream by url ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.n) o1).error(o3, o0);
                    o0 = api.A.b$c.$allocate();
                    o1 = api.A.b$b.LocalFileNotAllowedToOpen;
                    o3 = ((api.A.b) self).b;
                    ((api.A.b$c) o0).$init(o2, o1, o3);
                    return o0;
                case 23:
                    o1 = ((api.A.b) self).e;
                    o3 = ((api.A.b) self).b;
                    o4 = api.A.b$d.$allocate();
                    ((api.A.b$d) o4).$init(self);
                    o1 = ((api.T2.a) o1).d(o3, o4);
                    o3 = ((api.T2.l) o1).b();
                    o4 = api.A.b$e.$allocate();
                    ((api.A.b$e) o4).$init(o1);
                    ((api.F2.n) o0).n(o3, o4);
                    o0 = ((api.T2.l) o1).b();
                    i3 = (o0 instanceof api.T2.r ? 1 : 0);
                    if (i3 == 0) { block = 25; continue; }
                case 24:
                    o0 = api.A.b$c.$allocate();
                    o1 = api.A.b$b.DownloadedFileTooLarge;
                    o3 = ((api.A.b) self).b;
                    ((api.A.b$c) o0).$init(o2, o1, o3);
                    block = 28; continue;
                case 25:
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    o0 = ((api.A.b) self).c(o1);
                    block = 28; continue;
                case 27:
                    o0 = api.A.b$c.$allocate();
                    o1 = api.A.b$b.FileNotDownloaded;
                    o3 = ((api.A.b) self).b;
                    ((api.A.b$c) o0).$init(o2, o1, o3);
                case 28:
                    return o0;
            }
        }
    }

    /** c(LT2/l;)LA/b$c; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.T2.l) arg1).a();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.A.b.g;
                    o1 = ((api.A.b) self).b;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Extension has not been downloaded by URL ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(o1);
                    o0 = api.A.b$b.FileNotDownloaded;
                    block = 3; continue;
                case 2:
                    o0 = api.A.b$b.AllOkay;
                case 3:
                    o1 = api.A.b$c.$allocate();
                    o2 = ((api.A.b) self).b;
                    ((api.A.b$c) o1).$init(arg1, o0, o2);
                    return o1;
            }
        }
    }
}
