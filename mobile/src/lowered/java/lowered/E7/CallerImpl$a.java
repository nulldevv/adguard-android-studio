package lowered.E7;

/** CallerImpl.kt (E7.f$a) */
public final class CallerImpl$a {
    /** Ljava/lang/Object; */
    public Object boundReceiver;

    /** <init>(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object constructor, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.g(constructor, o0);
                    o3 = ((api.java.lang.reflect.Constructor) constructor).getDeclaringClass();
                    o0 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = ((api.java.lang.reflect.Constructor) constructor).getGenericParameterTypes();
                    o1 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 2;
                    if (i1 > i2) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.reflect.Type[i0];
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = api.f7.i.l(o0, i2, i1);
                case 3:
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Type[].class);
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = constructor;
                    ((api.E7.CallerImpl) o1).$init(o2, o3, o4, o5, o6);
                    ((api.E7.CallerImpl$a) self).boundReceiver = boundReceiver;
                    return;
            }
        }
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
        i2 = 3;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).$init(i2);
        o2 = ((api.E7.CallerImpl$a) self).boundReceiver;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(o2);
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).b(args);
        iA1 = 0;
        args = null;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).a(args);
        iA1 = ((api.kotlin.jvm.internal.SpreadBuilder) o1).c();
        args = new api.java.lang.Object[iA1];
        args = ((api.kotlin.jvm.internal.SpreadBuilder) o1).d(args);
        args = ((api.java.lang.reflect.Constructor) o0).newInstance(args);
        return args;
    }
}
