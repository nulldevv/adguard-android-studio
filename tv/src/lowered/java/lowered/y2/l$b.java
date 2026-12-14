package lowered.y2;

/** y2.l$b */
public final class l$b {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ly2/l; */
    public Object i;

    /** <init>(Ljava/lang/Object;Ly2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.y2.l$b) self).e = arg1;
        ((api.y2.l$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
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
                    o0 = ((api.y2.d) o0).d();
                    o0 = ((api.y2.h) o0).b();
                    o1 = ((api.y2.l$b) self).e;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.y2.l$b) self).i;
                    o1 = api.y2.l.b(o1);
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.B6.a.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.B6.a) o1).invoke();
                    o1 = "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getFactory";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    return o0;
                case 2:
                    o1 = api.y2.f.$allocate();
                    o2 = ((api.y2.l$b) self).i;
                    o2 = ((api.y2.l) o2).f();
                    o3 = ((api.y2.l$b) self).e;
                    o3 = ((api.java.lang.Object) o3).$toString();
                    ((api.y2.f) o1).$init(o2, o3, i0);
                    throw (Throwable) o1;
            }
        }
    }
}
