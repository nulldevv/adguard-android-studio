package lowered.J7;

/** IntersectionType.kt (J7.w$a$b) */
public final class IntersectionType$a$b {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.J7.IntersectionType$a) self).$init(arg1, arg2, o0);
        return;
    }

    /** combine(LI7/w0;)LJ7/w$a; */
    public static Object combine(Object self, Object arg1) throws Throwable {
        arg1 = ((api.J7.IntersectionType$a$b) self).d(arg1);
        return arg1;
    }

    /** d(LI7/w0;)LJ7/w$a$b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "nextType";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return self;
    }
}
