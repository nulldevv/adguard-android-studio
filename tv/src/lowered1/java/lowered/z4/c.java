package lowered.z4;

/** z4.c */
public final class c {
    /** Lz4/c$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lz4/a; */
    public Object a;
    /** Lz4/d; */
    public Object b;
    /** Lt4/g; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z4.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z4.c$a) o0).$init(o1);
        api.z4.c.d = o0;
        o0 = api.F2.q.a;
        o1 = api.z4.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.z4.c.e = o0;
        return;
    }

    /** <init>(Lz4/a;Lz4/d;Lt4/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "dumpDirectoryPathProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "fileRotator";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "dateStringProvider";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z4.c) self).a = arg1;
        ((api.z4.c) self).b = arg2;
        ((api.z4.c) self).c = arg3;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Environment.getExternalStorageState();
                    o1 = "mounted";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.z4.c.e;
                    o1 = "The external storage isn\'t available. Hprof data won\'t be dumped!";
                    ((api.F2.n) o0).warn(o1);
                    return;
                case 2:
                    o0 = ((api.z4.c) self).a;
                    o0 = ((api.z4.a) o0).a();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.z4.c.e;
                    o1 = "External cache dir is not available. Hprof data won\'t be dumped!";
                    ((api.F2.n) o0).warn(o1);
                    return;
                case 4:
                    try {
                        o1 = ((api.z4.c) self).b;
                        ((api.z4.d) o1).a(o0);
                        o0 = ((api.o3.c) o0).a();
                        o0 = ((api.z4.c) self).b(o0);
                        o1 = api.z4.c.e;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Dumping hprof data to ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) o1).info(o2);
                        api.android.os.Debug.dumpHprofData(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = api.z4.c.e;
                    o2 = "Failed to dump hprof data.";
                    ((api.F2.n) o1).error(o2, o0);
                case 7:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.z4.c) self).c;
        o1 = "ddMM_HHmmss";
        o0 = ((api.t4.g) o0).a(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "/adguard_dump_";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append(o0);
        arg1 = ".hprof";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        return arg1;
    }
}
