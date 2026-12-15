package lowered.B8;

/** IntersectionType.kt (B8.w$a$d) */
public final class IntersectionType$a$d {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.B8.IntersectionType$a) self).$init(arg1, arg2, o0);
        return;
    }

    /** combine(LA8/w0;)LB8/w$a; */
    public static Object combine(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "nextType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.B8.IntersectionType$a) self).getResultNullability(arg1);
                    o0 = api.B8.IntersectionType$a.ACCEPT_NULL;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = self;
                case 2:
                    return arg1;
            }
        }
    }
}
