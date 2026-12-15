package lowered.L6;

/** KCallableImpl.kt (L6.j$e) */
public final class KCallableImpl$e {
    /** LL6/j; */
    public Object e;

    /** <init>(LL6/j;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L6.KCallableImpl$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KCallableImpl$e) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KCallableImpl$e) self).e;
                    o0 = ((api.L6.KCallableImpl) o0).F();
                    o0 = ((api.R6.CallableDescriptor) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.L6.KCallableImpl$e) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.TypeParameterDescriptor.class);
                    o4 = api.L6.KTypeParameterImpl.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.L6.KTypeParameterImpl) o4).$init(o1, o3);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }
}
