package lowered.D5;

/** D5.c */
public final class c {
    /** LD5/c$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** LD5/a; */
    public Object a;
    /** LD5/d; */
    public Object b;
    /** Lx5/g; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D5.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D5.c$a) o0).$init(o1);
        api.D5.c.d = o0;
        o0 = api.C3.q.a;
        o1 = api.D5.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.D5.c.e = o0;
        return;
    }

    /** <init>(LD5/a;LD5/d;Lx5/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "dumpDirectoryPathProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fileRotator";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "dateStringProvider";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D5.c) self).a = arg1;
        ((api.D5.c) self).b = arg2;
        ((api.D5.c) self).c = arg3;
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
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.D5.c.e;
                    o1 = "The external storage isn\'t available. Hprof data won\'t be dumped!";
                    ((api.C3.n) o0).warn(o1);
                    return;
                case 2:
                    o0 = ((api.D5.c) self).a;
                    o0 = ((api.D5.a) o0).a();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.D5.c.e;
                    o1 = "External cache dir is not available. Hprof data won\'t be dumped!";
                    ((api.C3.n) o0).warn(o1);
                    return;
                case 4:
                    try {
                        o1 = ((api.D5.c) self).b;
                        ((api.D5.d) o1).a(o0);
                        o0 = ((api.l4.e) o0).a();
                        o0 = ((api.D5.c) self).b(o0);
                        o1 = api.D5.c.e;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Dumping hprof data to ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).info(o2);
                        api.android.os.Debug.dumpHprofData(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = api.D5.c.e;
                    o2 = "Failed to dump hprof data.";
                    ((api.C3.n) o1).error(o2, o0);
                case 7:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D5.c) self).c;
        o1 = "ddMM_HHmmss";
        o0 = ((api.x5.g) o0).a(o1);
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
