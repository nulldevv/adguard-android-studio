package lowered.kotlin.jvm.internal;

/** PropertyReference1.java (kotlin.jvm.internal.A) */
public final class PropertyReference1 {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.kotlin.jvm.internal.PropertyReference) self).$init();
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlin.jvm.internal.PropertyReference) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.kotlin.jvm.internal.PropertyReference) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** computeReflected()LI6/c; */
    public static Object computeReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.h(self);
        return o0;
    }

    /** getDelegate(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getDelegate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.I6.KProperty$m.class);
        arg1 = ((api.I6.KProperty$m) o0).getDelegate(arg1);
        return arg1;
    }

    /** getGetter()LI6/k$b; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference1) self).getGetter();
        return o0;
    }

    /** getGetter()LI6/m$a; */
    public static Object getGetter$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        o0 = bridge.Runtime.cast(o0, api.I6.KProperty$m.class);
        o0 = ((api.I6.KProperty$m) o0).getGetter();
        return o0;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I6.KProperty$m) self).get(arg1);
        return arg1;
    }
}
