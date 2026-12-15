package lowered.v6;

/** PlatformImplementations.kt (v6.a) */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V */
    public static void a(Object self, Object cause, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cause";
                    api.kotlin.jvm.internal.Intrinsics.f(cause, o0);
                    o0 = "exception";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.v6.PlatformImplementations$a.addSuppressed;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    ((api.java.lang.reflect.Method) o0).invoke(cause, arg2);
                case 2:
                    return;
            }
        }
    }

    /** b()LF6/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F6.PlatformRandom$b.$allocate();
        ((api.F6.PlatformRandom$b) o0).$init();
        return o0;
    }
}
