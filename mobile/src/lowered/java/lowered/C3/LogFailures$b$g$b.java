package lowered.C3;

/** LogFailures.kt (C3.g$b) */
public final class LogFailures$b$g$b {
    /** LC3/g$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C3.LogFailures$b$g$b.$allocate();
        ((api.C3.LogFailures$b$g$b) o0).$init();
        api.C3.LogFailures$b$g$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.C3.LogFailures$g.a;
                    arg1 = ((api.C3.LogFailures$g) o0).g(arg1);
                    o0 = ((api.C3.LogFailures$g) o0).getPlatformLogEntry();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.C3.LogFailures$b$g$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
