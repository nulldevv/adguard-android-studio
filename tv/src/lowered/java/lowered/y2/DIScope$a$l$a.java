package lowered.y2;

/** DIScope.kt (y2.l$a) */
public final class DIScope$a$l$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ly2/l; */
    public Object i;

    /** <init>(Ljava/lang/Object;Ly2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.y2.DIScope$a$l$a) self).e = arg1;
        ((api.y2.DIScope$a$l$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y2.d.a;
                    o1 = ((api.y2.d) o0).getRuntime();
                    o1 = ((api.y2.DIRuntime$h) o1).b();
                    o2 = ((api.y2.DIScope$a$l$a) self).e;
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o2 = ((api.y2.DIScope$a$l$a) self).i;
                    o2 = api.y2.DIScope$l.a(o2);
                    o3 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.B6.Functions$a.class);
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.B6.Functions$a) o2).invoke();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o2 = ((api.y2.DIScope$a$l$a) self).i;
                    o2 = api.y2.DIScope$l.b(o2);
                    o3 = api.java.lang.Integer.valueOf(i1);
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.B6.Functions$a.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.B6.Functions$a) o2).invoke();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.y2.DIScope$a$l$a) self).i;
                    o3 = api.y2.DIScope$l.a(o3);
                    o0 = ((api.y2.d) o0).getRuntime();
                    o0 = ((api.y2.DIRuntime$h) o0).c();
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    ((api.java.util.Map) o3).put(o1, o0);
                    o0 = "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getCachedFactory";
                    api.kotlin.jvm.internal.Intrinsics.d(o2, o0);
                    return o2;
                case 5:
                    o0 = api.y2.DIDependencyNotFoundException.$allocate();
                    o2 = ((api.y2.DIScope$a$l$a) self).i;
                    o2 = ((api.y2.DIScope$l) o2).f();
                    o3 = ((api.y2.DIScope$a$l$a) self).e;
                    o3 = ((api.java.lang.Object) o3).$toString();
                    ((api.y2.DIDependencyNotFoundException) o0).$init(o2, o3, i1);
                    throw (Throwable) o0;
            }
        }
    }
}
