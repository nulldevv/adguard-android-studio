package lowered.s2;

/** s2.r$e */
public final class r$e {
    /** Ls2/x; */
    public Object i;

    /** <init>(Ls2/x;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "variant";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.s2.r$b.UnlockFeaturesArgKey;
        i1 = 0;
        o1 = null;
        ((api.s2.r) self).$init(o0, o1);
        ((api.s2.r$e) self).i = arg1;
        return;
    }

    /** b()Ls2/x; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.r$e) self).i;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.s2.r$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.s2.r$e.class);
                    o1 = ((api.s2.r$e) self).i;
                    arg1 = ((api.s2.r$e) arg1).i;
                    if (o1 == arg1) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s2.r$e) self).i;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.s2.r$e) self).i;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "UnlockFeatures(variant=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
