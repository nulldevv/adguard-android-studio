package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.y */
public final class y {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.kotlin.jvm.internal.C) self).$init();
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.kotlin.jvm.internal.C) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** computeReflected()LI6/c; */
    public static Object computeReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.G.g(self);
        return o0;
    }

    /** getGetter()LI6/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.y) self).getGetter();
        return o0;
    }

    /** getGetter()LI6/l$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.C) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.I6.l.class);
        o0 = ((api.I6.l) o0).getGetter();
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I6.l) self).get();
        return o0;
    }
}
