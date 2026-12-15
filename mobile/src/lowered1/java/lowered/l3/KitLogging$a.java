package lowered.l3;

/** KitLogging.kt (l3.e$a) */
public final class KitLogging$a {
    /** Ll3/e$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.l3.KitLogging$a.$allocate();
        ((api.l3.KitLogging$a) o0).$init();
        api.l3.KitLogging$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a()LA7/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.v3.d.a;
                        o2 = api.m3.Threading.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        o1 = ((api.v3.d) o1).f(o2, o0);
                        o1 = bridge.Runtime.cast(o1, api.m3.Threading.class);
                    } catch (caught.v3.DIDependencyNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.v3.DIRuntimeNotInstalledException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.l3.KitLogging$a$a.$allocate();
                    o2 = "async-logger";
                    o1 = ((api.m3.Threading) o1).b(o2);
                    ((api.l3.KitLogging$a$a) o0).$init(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.KitLogging$a) self).a();
        return o0;
    }
}
