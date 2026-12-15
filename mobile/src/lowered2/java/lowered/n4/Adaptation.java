package lowered.n4;

/** Adaptation.kt (n4.a) */
public final class Adaptation {
    /** Ln4/a$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Ln4/g; */
    public Object adapterFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n4.Adaptation$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n4.Adaptation$a) o0).$init(o1);
        api.n4.Adaptation.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.n4.Adaptation.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.n4.Adaptation.c = o0;
        return;
    }

    /** <init>(Ln4/g;)V */
    public static void initialize(Object self, Object adapterFactory) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.g(adapterFactory, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n4.Adaptation) self).adapterFactory = adapterFactory;
        return;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n4.AdaptationResult$b.a;
        return o0;
    }

    /** b()Ln4/b; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n4.AdaptationResult$b.a;
                    o1 = api.n4.Adaptation.c;
                case 1:
                    try {
                        o0 = ((api.n4.Adaptation) self).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = "Adaptation has crashed and can\'t be applied";
                    ((api.C3.Logger) o1).error(o3, o2);
                case 4:
                    return o0;
            }
        }
    }

    /** c()Ln4/g; */
    public static Object getAdapterFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.Adaptation) self).adapterFactory;
        return o0;
    }
}
