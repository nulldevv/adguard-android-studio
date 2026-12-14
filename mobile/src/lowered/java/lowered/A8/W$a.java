package lowered.A8;

/** A8.W$a */
public final class W$a {
    /** Ljava/util/List; */
    public Object d;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.A8.W$a) self).d = arg1;
        ((api.A8.i0) self).$init();
        return;
    }

    /** k(LA8/h0;)LA8/l0; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.A8.W$a) self).d;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.A8.h0) arg1).r();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.g0.class);
                    arg1 = api.A8.t0.s(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
