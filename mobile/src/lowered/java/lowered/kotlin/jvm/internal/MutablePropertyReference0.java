package lowered.kotlin.jvm.internal;

/** MutablePropertyReference0.java (kotlin.jvm.internal.s) */
public final class MutablePropertyReference0 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.kotlin.jvm.internal.MutablePropertyReference) self).$init();
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlin.jvm.internal.MutablePropertyReference) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.kotlin.jvm.internal.MutablePropertyReference) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** computeReflected()LA7/c; */
    public static Object computeReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.e(self);
        return o0;
    }

    /** getDelegate()Ljava/lang/Object; */
    public static Object getDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$h.class);
        o0 = ((api.A7.KProperty$l) o0).getDelegate();
        return o0;
    }

    /** getGetter()LA7/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference0) self).getGetter();
        return o0;
    }

    /** getGetter()LA7/l$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$h.class);
        o0 = ((api.A7.KProperty$l) o0).getGetter();
        return o0;
    }

    /** getSetter()LA7/g$a; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference0) self).getSetter();
        return o0;
    }

    /** getSetter()LA7/h$a; */
    public static Object getSetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$h.class);
        o0 = ((api.A7.KProperty$h) o0).getSetter();
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A7.KProperty$l) self).get();
        return o0;
    }
}
