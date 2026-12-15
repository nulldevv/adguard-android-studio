package lowered.j3;

/** CacheBox.kt (j3.a$c) */
public final class CacheBox$c {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lj3/a; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function1;Lj3/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.j3.CacheBox$c) self).e = arg1;
        ((api.j3.CacheBox$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.j3.CacheBox$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.j3.CacheBox$c) self).e;
                        o1 = ((api.j3.CacheBox$c) self).i;
                        o1 = ((api.j3.CacheBox) o1).b();
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.j3.CacheBox.g;
                    o1 = api.j3.CacheBox$b.a(o1);
                    o2 = "Error occurred while data processing";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
