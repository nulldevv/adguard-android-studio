package lowered.M2;

/** M2.x */
public final class x {
    /** LM2/x; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.M2.x.$allocate();
        ((api.M2.x) o0).$init();
        api.M2.x.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = "toString(...)";
                    i3 = 8;
                    if (i1 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.F6.c.e;
                    i4 = 15;
                    i5 = 1;
                    i3 = ((api.F6.c$a) o3).e(i5, i4);
                    i4 = 16;
                    i4 = api.V7.a.a(i4);
                    o3 = api.java.lang.Integer.$toString(i3, i4);
                    api.kotlin.jvm.internal.p.e(o3, o2);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    return o0;
            }
        }
    }
}
