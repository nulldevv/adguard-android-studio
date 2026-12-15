package lowered.o8;

/** constantValues.kt (o8.w) */
public final class w {
    /** LA8/G; */
    public Object c;

    /** <init>(Ljava/util/List;LA8/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.o8.w$a.$allocate();
        ((api.o8.w$a) o0).$init(arg2);
        ((api.o8.b) self).$init(arg1, o0);
        ((api.o8.w) self).c = arg2;
        return;
    }

    /** c()LA8/G; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.w) self).c;
        return o0;
    }
}
