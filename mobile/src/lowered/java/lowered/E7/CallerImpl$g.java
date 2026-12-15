package lowered.E7;

/** CallerImpl.kt (E7.f$g) */
public final class CallerImpl$g {
    public boolean notNull;

    /** <init>(Ljava/lang/reflect/Field;ZZ)V */
    public static void initialize(Object self, Object field, int notNull, int requiresInstance) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = api.java.lang.Void.TYPE;
                    o0 = "TYPE";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    if (requiresInstance == 0) { block = 3; continue; }
                case 1:
                    oA3 = ((api.java.lang.reflect.Field) field).getDeclaringClass();
                case 2:
                    o3 = oA3;
                    block = 4; continue;
                case 3:
                    requiresInstance = 0;
                    oA3 = null;
                    block = 2; continue;
                case 4:
                    oA3 = ((api.java.lang.reflect.Field) field).getGenericType();
                    o0 = "getGenericType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA3, o0);
                    i0 = 1;
                    o4 = new api.java.lang.reflect.Type[i0];
                    i0 = 0;
                    o0 = null;
                    ((Object[]) o4)[i0] = oA3;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = field;
                    ((api.E7.CallerImpl) o0).$init(o1, o2, o3, o4, o5);
                    ((api.E7.CallerImpl$g) self).notNull = notNull;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Field;ZZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.E7.CallerImpl$g) self).$init(arg1, arg2, arg3);
        return;
    }

    /** b([Ljava/lang/Object;)V */
    public static void b(Object self, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(args, o0);
                    ((api.E7.CallerImpl) self).$parent$b(args);
                    i0 = ((api.E7.CallerImpl$g) self).notNull;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    args = api.f7.i.f0(args);
                    if (args == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    args = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "null is not allowed as a value for this property.";
                    ((api.java.lang.IllegalArgumentException) args).$init(o0);
                    throw (Throwable) args;
                case 4:
                    return;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(args, o0);
                    ((api.E7.CallerImpl$g) self).b(args);
                    o0 = ((api.E7.CallerImpl) self).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
                    o1 = ((api.E7.CallerImpl) self).d();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.f7.i.I(args);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    args = api.f7.i.f0(args);
                    ((api.java.lang.reflect.Field) o0).set(o1, args);
                    args = api.e7.Unit.a;
                    return args;
            }
        }
    }
}
