package lowered.D7;

/** KClassImpl.kt (D7.k$a$o) */
public final class KClassImpl$a$o {
    /** LD7/k$a; */
    public Object e;

    /** <init>(LD7/k$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D7.KClassImpl$a$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KClassImpl$a$o) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KClassImpl$a$o) self).e;
                    o0 = ((api.D7.KClassImpl$a) o0).n();
                    o0 = ((api.J7.ClassDescriptor) o0).m();
                    o1 = "getSealedSubclasses(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                    o3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o2 = api.D7.N.s(o2);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.D7.KClassImpl.$allocate();
                    ((api.D7.KClassImpl) o3).$init(o2);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }
}
