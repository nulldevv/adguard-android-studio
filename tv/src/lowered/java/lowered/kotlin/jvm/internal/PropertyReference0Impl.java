package lowered.kotlin.jvm.internal;

/** PropertyReference0Impl.java (kotlin.jvm.internal.z) */
public final class PropertyReference0Impl {

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.kotlin.jvm.internal.PropertyReference0) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.kotlin.jvm.internal.PropertyReference0) self).getGetter();
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Object[i1];
        o0 = ((api.I6.KCallable) o0).call(o1);
        return o0;
    }
}
