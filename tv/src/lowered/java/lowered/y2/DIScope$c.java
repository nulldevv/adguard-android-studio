package lowered.y2;

/** DIScope.kt (y2.l$c) */
public final class DIScope$c {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ly2/l; */
    public Object i;

    /** <init>(Ljava/lang/Object;Ly2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.y2.DIScope$c) self).e = arg1;
        ((api.y2.DIScope$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y2.d.a;
                    o0 = ((api.y2.d) o0).getRuntime();
                    o0 = ((api.y2.DIRuntime$h) o0).b();
                    o1 = ((api.y2.DIScope$c) self).e;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.y2.DIScope$c) self).i;
                    o1 = api.y2.DIScope$l.c(o1);
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o1 = ((api.y2.DIScope$c) self).i;
                    o1 = api.y2.DIScope$l.b(o1);
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.B6.Functions$a.class);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.B6.Functions$a) o1).invoke();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o2 = ((api.y2.DIScope$c) self).i;
                    o2 = api.y2.DIScope$l.c(o2);
                    ((api.java.util.Map) o2).put(o0, o1);
                    o0 = "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getSingleton";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o0);
                    return o1;
                case 4:
                    o1 = api.y2.DIDependencyNotFoundException.$allocate();
                    o2 = ((api.y2.DIScope$c) self).i;
                    o2 = ((api.y2.DIScope$l) o2).f();
                    o3 = ((api.y2.DIScope$c) self).e;
                    o3 = ((api.java.lang.Object) o3).$toString();
                    ((api.y2.DIDependencyNotFoundException) o1).$init(o2, o3, i0);
                    throw (Throwable) o1;
            }
        }
    }
}
