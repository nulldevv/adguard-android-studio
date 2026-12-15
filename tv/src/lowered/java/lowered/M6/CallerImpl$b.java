package lowered.M6;

/** CallerImpl.kt (M6.f$b) */
public final class CallerImpl$b {

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize(Object self, Object constructor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(constructor, o0);
                    o3 = ((api.java.lang.reflect.Constructor) constructor).getDeclaringClass();
                    o0 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                    o0 = ((api.java.lang.reflect.Constructor) constructor).getGenericParameterTypes();
                    o1 = "getGenericParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i4 = 1;
                    if (i1 > i4) { block = 2; continue; }
                case 1:
                    o0 = new api.java.lang.reflect.Type[i2];
                    block = 3; continue;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 - i4;
                    o0 = api.n6.i.l(o0, i2, i1);
                case 3:
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Type[].class);
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = constructor;
                    ((api.M6.CallerImpl) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.f(args, o0);
        ((api.M6.CallerImpl) self).b(args);
        o0 = ((api.M6.CallerImpl) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
        o1 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
        i2 = 2;
        ((api.kotlin.jvm.internal.SpreadBuilder) o1).$init(i2);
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
