package lowered.w7;

/** constantValues.kt (w7.w) */
public final class w {
    /** LI7/G; */
    public Object c;

    /** <init>(Ljava/util/List;LI7/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.w7.w$a.$allocate();
        ((api.w7.w$a) o0).$init(arg2);
        ((api.w7.b) self).$init(arg1, o0);
        ((api.w7.w) self).c = arg2;
        return;
    }

    /** c()LI7/G; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.w) self).c;
        return o0;
    }
}
