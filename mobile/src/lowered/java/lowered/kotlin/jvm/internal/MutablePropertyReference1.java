package lowered.kotlin.jvm.internal;

/** MutablePropertyReference1.java (kotlin.jvm.internal.u) */
public final class MutablePropertyReference1 {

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
        o0 = api.kotlin.jvm.internal.Reflection.f(self);
        return o0;
    }

    /** getDelegate(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$i.class);
        arg1 = ((api.A7.KProperty$m) o0).getDelegate(arg1);
        return arg1;
    }

    /** getGetter()LA7/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference1) self).getGetter();
        return o0;
    }

    /** getGetter()LA7/m$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$i.class);
        o0 = ((api.A7.KProperty$m) o0).getGetter();
        return o0;
    }

    /** getSetter()LA7/g$a; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference1) self).getSetter();
        return o0;
    }

    /** getSetter()LA7/i$a; */
    public static Object getSetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KProperty$i.class);
        o0 = ((api.A7.KProperty$i) o0).getSetter();
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = ((api.A7.KProperty$m) self).get(arg1);
        return arg1;
    }
}
