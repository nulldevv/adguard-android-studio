package lowered.kotlin.jvm.internal;

/** MutablePropertyReference1Impl.java (kotlin.jvm.internal.v) */
public final class MutablePropertyReference1Impl {

    /** <init>(LA7/e;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0, iA1 = 0;
        o1 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        o0 = arg1;
        o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.internal.ClassBasedDeclarationContainer.class);
        o2 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) o0).k();
        iA1 = (arg1 instanceof api.kotlin.reflect.KClass ? 1 : 0);
        i5 = iA1 ^ 1;
        o0 = self;
        o3 = arg2;
        o4 = arg3;
        ((api.kotlin.jvm.internal.MutablePropertyReference1) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0;
        o1 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        o0 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        ((api.kotlin.jvm.internal.MutablePropertyReference1) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.kotlin.jvm.internal.MutablePropertyReference1) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference1) self).getGetter();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.A7.KCallable) o0).call(arg1);
        return arg1;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.MutablePropertyReference1) self).getSetter();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        ((api.A7.KCallable) o0).call(arg1);
        return;
    }
}
