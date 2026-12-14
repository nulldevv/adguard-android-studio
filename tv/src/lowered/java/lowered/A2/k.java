package lowered.A2;

/** A2.k */
public final class k {

    /** a(Ljava/lang/Enum;[Ljava/lang/Enum;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "values";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    i3 = api.kotlin.jvm.internal.p.a(arg1, o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }
}
