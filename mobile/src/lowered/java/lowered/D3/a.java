package lowered.D3;

/** DownloadProvider.kt (D3.a) */
public final class a {
    /** LD3/a; */
    public static Object a;
    /** LC3/n; */
    public static Object LOG;
    /** Lx5/u; */
    public static Object threader;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public static Object ids;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public static Object tasks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D3.a.$allocate();
        ((api.D3.a) o0).$init();
        api.D3.a.a = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.D3.a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.D3.a.LOG = o0;
        o0 = api.x5.ThreaderFactory.$allocate();
        ((api.x5.ThreaderFactory) o0).$init();
        o0 = ((api.x5.ThreaderFactory) o0).a();
        api.D3.a.threader = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        api.D3.a.ids = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.D3.a.tasks = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.D3.a.LOG;
        return o0;
    }

    /** b()Ljava/util/concurrent/ConcurrentHashMap; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.D3.a.tasks;
        return o0;
    }

    /** c()Lx5/u; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.D3.a.threader;
        return o0;
    }

    /** d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.D3.a) arg1).g(arg2, arg3, arg4);
        return;
    }

    /** h(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 1;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.D3.a$b.$allocate();
                    oA4 = api.D3.a.LOG;
                    ((api.D3.a$b) arg3).$init(oA4);
                case 2:
                    ((api.D3.a) arg1).g(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** e(I)V */
    public static void e(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D3.a.tasks;
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.D3.DownloadProvider$a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.D3.a.a;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = "Cancel task";
                    o1 = oA1;
                    api.D3.a.h(o0, o1, o2, o3, i4, o5);
                    ((api.D3.DownloadProvider$a) oA1).l();
                case 2:
                    return;
            }
        }
    }

    /** f(Ljava/io/File;Ljava/lang/String;LD3/b;)I */
    public static int f(Object self, Object arg1, Object url, Object listener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "file";
                        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                        o0 = "url";
                        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                        o0 = "listener";
                        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                        o0 = api.D3.a.tasks;
                        o0 = ((api.java.util.Map) o0).entrySet();
                        o0 = ((api.java.util.Set) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o1).getValue();
                        o2 = bridge.Runtime.cast(o2, api.D3.DownloadProvider$a.class);
                        o2 = ((api.D3.DownloadProvider$a) o2).getFile();
                        o2 = ((api.java.io.File) o2).getAbsolutePath();
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Map$Entry) o1).getValue();
                        o2 = bridge.Runtime.cast(o2, api.D3.DownloadProvider$a.class);
                        o2 = ((api.D3.DownloadProvider$a) o2).getUrl();
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, url);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        url = ((api.java.util.Map$Entry) o1).getValue();
                        url = bridge.Runtime.cast(url, api.D3.DownloadProvider$a.class);
                        o2 = api.D3.a.a;
                        arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                        o0 = ((api.java.util.Map$Entry) o1).getKey();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Downloading for ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = " has been requested before with id ";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        ((api.java.lang.StringBuilder) o3).append$2(o0);
                        o5 = ((api.java.lang.StringBuilder) o3).$toString();
                        i6 = 1;
                        i7 = 0;
                        o7 = null;
                        i4 = 0;
                        o4 = null;
                        o3 = url;
                        api.D3.a.h(o2, o3, o4, o5, i6, o7);
                        ((api.D3.DownloadProvider$a) url).k(listener);
                        arg1 = ((api.java.util.Map$Entry) o1).getKey();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                        iA1 = ((api.java.lang.Number) arg1).intValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    arg1 = caughtError;
                    block = 14; continue;
                case 8:
                    try {
                        o0 = api.v3.d.a;
                        o1 = api.m3.Threading.class;
                        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.v3.d) o0).f(o1, o2);
                        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
                        o6 = ((api.m3.Threading) o0).getBackground();
                        o7 = api.D3.DownloadProvider$a.$allocate();
                        o0 = api.D3.a.ids;
                        i2 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).getAndIncrement();
                        o1 = o7;
                        o3 = arg1;
                        o4 = url;
                        o5 = listener;
                        ((api.D3.DownloadProvider$a) o1).$init(i2, o3, o4, o5, o6);
                        listener = api.D3.a.tasks;
                        i0 = ((api.D3.DownloadProvider$a) o7).getId();
                        o0 = api.java.lang.Integer.valueOf(i0);
                        ((api.java.util.Map) listener).put(o0, o7);
                        arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                        listener = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) listener).$init();
                        o0 = "Created to download file from ";
                        ((api.java.lang.StringBuilder) listener).append(o0);
                        ((api.java.lang.StringBuilder) listener).append(url);
                        url = " to ";
                        ((api.java.lang.StringBuilder) listener).append(url);
                        ((api.java.lang.StringBuilder) listener).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) listener).$toString();
                        i4 = 1;
                        i5 = 0;
                        o5 = null;
                        i2 = 0;
                        o2 = null;
                        o0 = self;
                        o1 = o7;
                        api.D3.a.h(o0, o1, o2, o3, i4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        ((api.D3.DownloadProvider$a) o7).n();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        iA1 = ((api.D3.DownloadProvider$a) o7).getId();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 12:
                    arg1 = caughtError;
                case 13:
                    try {
                        url = api.D3.a.tasks;
                        iA3 = ((api.D3.DownloadProvider$a) o7).getId();
                        listener = api.java.lang.Integer.valueOf(iA3);
                        ((api.java.util.concurrent.ConcurrentHashMap) url).remove(listener);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        iA1 = ((api.D3.DownloadProvider$a) arg1).getId();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "DownloadTask #";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(iA1);
        arg1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        return;
    }
}
