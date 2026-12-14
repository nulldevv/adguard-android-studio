package lowered.G2;

/** G2.a */
public final class a {
    /** LG2/a; */
    public static Object a;
    /** LF2/n; */
    public static Object b;
    /** Lt4/t; */
    public static Object c;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public static Object d;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G2.a.$allocate();
        ((api.G2.a) o0).$init();
        api.G2.a.a = o0;
        o0 = api.F2.q.a;
        o1 = api.G2.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.G2.a.b = o0;
        o0 = api.t4.u.$allocate();
        ((api.t4.u) o0).$init();
        o0 = ((api.t4.u) o0).a();
        api.G2.a.c = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        api.G2.a.d = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.G2.a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.G2.a.b;
        return o0;
    }

    /** b()Ljava/util/concurrent/ConcurrentHashMap; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.G2.a.e;
        return o0;
    }

    /** c()Lt4/t; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.G2.a.c;
        return o0;
    }

    /** d(LG2/a;LG2/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G2.a) arg1).f(arg2, arg3, arg4);
        return;
    }

    /** g(LG2/a;LG2/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ILjava/lang/Object;)V */
    public static void g(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 1;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.G2.a$b.$allocate();
                    oA4 = api.G2.a.b;
                    ((api.G2.a$b) arg3).$init(oA4);
                case 2:
                    ((api.G2.a) arg1).f(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** e(Ljava/io/File;Ljava/lang/String;LG2/b;)I */
    public static int e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                        api.kotlin.jvm.internal.p.f(arg1, o0);
                        o0 = "url";
                        api.kotlin.jvm.internal.p.f(arg2, o0);
                        o0 = "listener";
                        api.kotlin.jvm.internal.p.f(arg3, o0);
                        o0 = api.G2.a.e;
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
                        o2 = bridge.Runtime.cast(o2, api.G2.a$a.class);
                        o2 = ((api.G2.a$a) o2).n();
                        o2 = ((api.java.io.File) o2).getAbsolutePath();
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Map$Entry) o1).getValue();
                        o2 = bridge.Runtime.cast(o2, api.G2.a$a.class);
                        o2 = ((api.G2.a$a) o2).p();
                        i2 = api.kotlin.jvm.internal.p.a(o2, arg2);
                        if (i2 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg2 = ((api.java.util.Map$Entry) o1).getValue();
                        arg2 = bridge.Runtime.cast(arg2, api.G2.a$a.class);
                        o2 = api.G2.a.a;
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
                        o3 = arg2;
                        api.G2.a.g(o2, o3, o4, o5, i6, o7);
                        ((api.G2.a$a) arg2).k(arg3);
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
                        o0 = api.y2.d.a;
                        o1 = api.p2.M.class;
                        o1 = api.kotlin.jvm.internal.G.b(o1);
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.y2.d) o0).f(o1, o2);
                        o0 = bridge.Runtime.cast(o0, api.p2.M.class);
                        o6 = ((api.p2.M) o0).getBackground();
                        o7 = api.G2.a$a.$allocate();
                        o0 = api.G2.a.d;
                        i2 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).getAndIncrement();
                        o1 = o7;
                        o3 = arg1;
                        o4 = arg2;
                        o5 = arg3;
                        ((api.G2.a$a) o1).$init(i2, o3, o4, o5, o6);
                        arg3 = api.G2.a.e;
                        i0 = ((api.G2.a$a) o7).o();
                        o0 = api.java.lang.Integer.valueOf(i0);
                        ((api.java.util.Map) arg3).put(o0, o7);
                        arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                        arg3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg3).$init();
                        o0 = "Created to download file from ";
                        ((api.java.lang.StringBuilder) arg3).append(o0);
                        ((api.java.lang.StringBuilder) arg3).append(arg2);
                        arg2 = " to ";
                        ((api.java.lang.StringBuilder) arg3).append(arg2);
                        ((api.java.lang.StringBuilder) arg3).append(arg1);
                        o3 = ((api.java.lang.StringBuilder) arg3).$toString();
                        i4 = 1;
                        i5 = 0;
                        o5 = null;
                        i2 = 0;
                        o2 = null;
                        o0 = self;
                        o1 = o7;
                        api.G2.a.g(o0, o1, o2, o3, i4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        ((api.G2.a$a) o7).m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        iA1 = ((api.G2.a$a) o7).o();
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
                        arg2 = api.G2.a.e;
                        iA3 = ((api.G2.a$a) o7).o();
                        arg3 = api.java.lang.Integer.valueOf(iA3);
                        ((api.java.util.concurrent.ConcurrentHashMap) arg2).remove(arg3);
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

    /** f(LG2/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        iA1 = ((api.G2.a$a) arg1).o();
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
