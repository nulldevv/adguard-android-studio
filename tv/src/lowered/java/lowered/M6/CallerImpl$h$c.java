package lowered.M6;

/** CallerImpl.kt (M6.f$h$c) */
public final class CallerImpl$h$c {
    /** Ljava/lang/Object; */
    public Object boundReceiver;

    /** <init>(Ljava/lang/reflect/Method;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object method, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.f(method, o0);
                    o0 = ((api.java.lang.reflect.Method) method).getGenericParameterTypes();
                    o1 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 > i3) { block = 2; continue; }
                case 1:
                    o0 = new api.java.lang.reflect.Type[i2];
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.n6.i.l(o0, i3, i1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
                    i1 = 0;
                    o1 = null;
                    ((api.M6.CallerImpl$h) self).$init(method, i2, o0, o1);
                    ((api.M6.CallerImpl$h$c) self).boundReceiver = boundReceiver;
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.f(args, o0);
        ((api.M6.CallerImpl) self).b(args);
        o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i1 = 2;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i1);
        o1 = ((api.M6.CallerImpl$h$c) self).boundReceiver;
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(o1);
        ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(args);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
        args = new api.java.lang.Object[iA1];
        args = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(args);
        i0 = 0;
        o0 = null;
        args = ((api.M6.CallerImpl$h) self).e(o0, args);
        return args;
    }

    /** f()Ljava/lang/Object; */
    public static Object getBoundReceiver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.CallerImpl$h$c) self).boundReceiver;
        return o0;
    }
}
