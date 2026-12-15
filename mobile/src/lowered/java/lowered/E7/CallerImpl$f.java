package lowered.E7;

/** CallerImpl.kt (E7.f$f) */
public final class CallerImpl$f {

    /** <init>(Ljava/lang/reflect/Field;Z)V */
    public static void initialize(Object self, Object field, int requiresInstance) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.java.lang.reflect.Field) field).getGenericType();
                    o0 = "getGenericType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    if (requiresInstance == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.java.lang.reflect.Field) field).getDeclaringClass();
                case 2:
                    o3 = oA2;
                    block = 4; continue;
                case 3:
                    requiresInstance = 0;
                    oA2 = null;
                    block = 2; continue;
                case 4:
                    requiresInstance = 0;
                    oA2 = null;
                    o4 = new api.java.lang.reflect.Type[requiresInstance];
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = field;
                    ((api.E7.CallerImpl) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Field;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.E7.CallerImpl$f) self).$init(arg1, arg2);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(args, o0);
                    ((api.E7.CallerImpl) self).b(args);
                    o0 = ((api.E7.CallerImpl) self).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
                    o1 = ((api.E7.CallerImpl) self).d();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    args = api.f7.i.I(args);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    args = null;
                case 3:
                    args = ((api.java.lang.reflect.Field) o0).get(args);
                    return args;
            }
        }
    }
}
