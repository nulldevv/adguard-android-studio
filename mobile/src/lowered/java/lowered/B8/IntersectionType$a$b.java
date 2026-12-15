package lowered.B8;

/** IntersectionType.kt (B8.w$a$b) */
public final class IntersectionType$a$b {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.B8.IntersectionType$a) self).$init(arg1, arg2, o0);
        return;
    }

    /** c(LA8/w0;)LB8/w$a$b; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "nextType";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        return self;
    }

    /** combine(LA8/w0;)LB8/w$a; */
    public static Object combine(Object self, Object arg1) throws Throwable {
        arg1 = ((api.B8.IntersectionType$a$b) self).c(arg1);
        return arg1;
    }
}
