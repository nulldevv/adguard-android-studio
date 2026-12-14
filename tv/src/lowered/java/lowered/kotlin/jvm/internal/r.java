package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.r */
public final class r {
    public int arity;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlin.jvm.internal.r) self).arity = arg1;
        return;
    }

    /** getArity()I */
    public static int getArity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlin.jvm.internal.r) self).arity;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlin.jvm.internal.G.j(self);
        o1 = "renderLambdaToString(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }
}
