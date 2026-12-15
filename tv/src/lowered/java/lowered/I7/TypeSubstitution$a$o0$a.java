package lowered.I7;

/** TypeSubstitution.kt (I7.o0$a) */
public final class TypeSubstitution$a$o0$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.I7.TypeSubstitution$o0) self).$init();
        return;
    }

    /** e(LI7/G;)LI7/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I7.TypeSubstitution$a$o0$a) self).i(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I7.TypeProjection.class);
        return arg1;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** i(LI7/G;)Ljava/lang/Void; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Empty TypeSubstitution";
        return o0;
    }
}
