package lowered.E7;

/** CallerImpl.kt (E7.f$c) */
public final class CallerImpl$c {
    /** Ljava/lang/Object; */
    public Object boundReceiver;

    /** <init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object constructor, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i6 = 0;
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.g(constructor, o0);
        o3 = ((api.java.lang.reflect.Constructor) constructor).getDeclaringClass();
        o0 = "getDeclaringClass(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
        o5 = ((api.java.lang.reflect.Constructor) constructor).getGenericParameterTypes();
        o0 = "getGenericParameterTypes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o0);
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = constructor;
        ((api.E7.CallerImpl) o1).$init(o2, o3, o4, o5, o6);
        ((api.E7.CallerImpl$c) self).boundReceiver = boundReceiver;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        ((api.E7.CallerImpl) self).b(args);
        o0 = ((api.E7.CallerImpl) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
        o1 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i2 = 2;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).$init(i2);
        o2 = ((api.E7.CallerImpl$c) self).boundReceiver;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).b(args);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).c();
        args = new api.java.lang.Object[iA1];
        args = ((api.kotlin.jvm.internal.SpreadBuilder) o1).d(args);
        args = ((api.java.lang.reflect.Constructor) o0).newInstance(args);
        return args;
    }
}
