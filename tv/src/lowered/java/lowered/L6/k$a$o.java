package lowered.L6;

/** L6.k$a$o */
public final class k$a$o {
    /** LL6/k$a; */
    public Object e;

    /** <init>(LL6/k$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L6.k$a$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.k$a$o) self).invoke();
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
                    o0 = ((api.L6.k$a$o) self).e;
                    o0 = ((api.L6.k$a) o0).n();
                    o0 = ((api.R6.e) o0).l();
                    o1 = "getSealedSubclasses(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.e.class);
                    o3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.p.d(o2, o3);
                    o2 = api.L6.N.s(o2);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.L6.k.$allocate();
                    ((api.L6.k) o3).$init(o2);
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
