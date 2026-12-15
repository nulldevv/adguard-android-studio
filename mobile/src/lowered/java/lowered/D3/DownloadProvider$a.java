package lowered.D3;

/** DownloadProvider.kt (D3.a$a) */
public final class DownloadProvider$a {
    /** LD3/a$a$a; */
    public static Object j;
    public int a;
    /** Ljava/io/File; */
    public Object file;
    public String url;
    /** Lm3/P; */
    public Object context;
    /** Ljava/util/ArrayList; */
    public Object listeners;
    /** Ljava/io/OutputStream; */
    public Object stream;
    public int fullSize;
    public int downloaded;
    /** LD3/a$a$b; */
    public Object holder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D3.DownloadProvider$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D3.DownloadProvider$a$a) o0).$init(o1);
        api.D3.DownloadProvider$a.j = o0;
        return;
    }

    /** <init>(ILjava/io/File;Ljava/lang/String;LD3/b;Lm3/P;)V */
    public static void initialize(Object self, int id, Object file, Object url, Object listener, Object context) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.g(file, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D3.DownloadProvider$a) self).a = id;
        ((api.D3.DownloadProvider$a) self).file = file;
        ((api.D3.DownloadProvider$a) self).url = url;
        ((api.D3.DownloadProvider$a) self).context = context;
        oA1 = new api.D3.DownloadProvider$b[] {(api.D3.DownloadProvider$b) listener};
        oA1 = api.f7.q.h(oA1);
        ((api.D3.DownloadProvider$a) self).listeners = oA1;
        oA1 = api.D3.DownloadProvider$a$b.$allocate();
        ((api.D3.DownloadProvider$a$b) oA1).$init(self);
        ((api.D3.DownloadProvider$a) self).holder = oA1;
        return;
    }

    /** a(LD3/a$a;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.D3.DownloadProvider$a) arg1).m();
        return;
    }

    /** b(LD3/a$a;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.D3.DownloadProvider$a) arg1).downloaded;
        return iA0;
    }

    /** c(LD3/a$a;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.D3.DownloadProvider$a) arg1).fullSize;
        return iA0;
    }

    /** d(LD3/a$a;)LD3/a$a$b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.D3.DownloadProvider$a) arg1).holder;
        return arg1;
    }

    /** e(LD3/a$a;)Ljava/util/ArrayList; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.D3.DownloadProvider$a) arg1).listeners;
        return arg1;
    }

    /** f(LD3/a$a;)Ljava/io/OutputStream; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.D3.DownloadProvider$a) arg1).stream;
        return arg1;
    }

    /** g(LD3/a$a;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.D3.DownloadProvider$a) arg1).r(arg2, arg3, arg4);
        return;
    }

    /** h(LD3/a$a;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.D3.DownloadProvider$a) arg1).downloaded = arg2;
        return;
    }

    /** i(LD3/a$a;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.D3.DownloadProvider$a) arg1).fullSize = arg2;
        return;
    }

    /** j(LD3/a$a;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.D3.DownloadProvider$a) arg1).s(arg2);
        return;
    }

    /** t(LD3/a$a;IILjava/lang/Object;)V */
    public static void t(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    ((api.D3.DownloadProvider$a) arg1).s(arg2);
                    return;
            }
        }
    }

    /** k(LD3/b;)V */
    public static void k(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        o0 = ((api.D3.DownloadProvider$a) self).listeners;
        ((api.java.util.ArrayList) o0).add(listener);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D3.DownloadProvider$a) self).holder;
        ((api.P3.Methods$e) o0).a();
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.D3.DownloadProvider$a) self).stream;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = "stream";
                        api.kotlin.jvm.internal.Intrinsics.x(o0);
                        i0 = 0;
                        o0 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.D3.a.a;
                    o1 = api.D3.DownloadProvider$a$c.$allocate();
                    o2 = api.D3.a.a();
                    ((api.D3.DownloadProvider$a$c) o1).$init(o2);
                    o2 = ((api.D3.DownloadProvider$a) self).file;
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Failed to close output stream for file ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.D3.a.d(o0, self, o1, o2);
                case 5:
                    return;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.FileOutputStream.$allocate();
                    o1 = ((api.D3.DownloadProvider$a) self).file;
                    ((api.java.io.FileOutputStream) o0).$init(o1);
                    o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, o1);
                    ((api.D3.DownloadProvider$a) self).stream = o0;
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        api.D3.DownloadProvider$a.t(self, i2, i0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    ((api.D3.DownloadProvider$a) self).m();
                    throw (Throwable) o0;
            }
        }
    }

    /** o()Ljava/io/File; */
    public static Object getFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D3.DownloadProvider$a) self).file;
        return o0;
    }

    /** p()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D3.DownloadProvider$a) self).a;
        return i0;
    }

    /** q()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D3.DownloadProvider$a) self).url;
        return o0;
    }

    /** r(Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V */
    public static void r(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.D3.DownloadProvider$b.class);
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(o0, arg3);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** s(I)V */
    public static void s(Object self, int offset) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D3.DownloadProvider$a) self).context;
        o1 = api.D3.DownloadProvider$a$d.$allocate();
        ((api.D3.DownloadProvider$a$d) o1).$init(self, offset);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
