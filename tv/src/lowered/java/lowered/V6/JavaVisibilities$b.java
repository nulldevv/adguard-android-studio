package lowered.V6;

/** JavaVisibilities.kt (V6.b) */
public final class JavaVisibilities$b {
    /** LV6/b; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.V6.JavaVisibilities$b.$allocate();
        ((api.V6.JavaVisibilities$b) o0).$init();
        api.V6.JavaVisibilities$b.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "protected_and_package";
        i1 = 1;
        ((api.R6.Visibility) self).$init(o0, i1);
        return;
    }

    /** a(LR6/o0;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "visibility";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(self, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    o0 = api.R6.Visibilities$b.c;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    o0 = api.R6.Visibilities.a;
                    iA1 = ((api.R6.Visibilities) o0).b(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    iA1 = 1;
                case 6:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 8; continue;
                case 7:
                    iA1 = -1;
                    block = 6; continue;
                case 8:
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = "protected/*protected and package*/";
        return o0;
    }

    /** d()LR6/o0; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.R6.Visibilities$g.c;
        return o0;
    }
}
