package lowered.X7;

/** X7.x */
public final class x {
    /** Ljava/lang/Object; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.X7.x) self).a = arg1;
        ((api.X7.x) self).b = arg2;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.X7.x ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.x.class);
                    o1 = ((api.X7.x) self).a;
                    o3 = ((api.X7.x) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.X7.x) self).b;
                    arg1 = ((api.X7.x) arg1).b;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.x) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o1 = ((api.X7.x) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "CompletedWithCancellation(result=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.x) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", onCancellation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.x) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
