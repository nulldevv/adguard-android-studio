package lowered.M6;

/** M6.f$f */
public final class f$f {

    /** <init>(Ljava/lang/reflect/Field;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.java.lang.reflect.Field) arg1).getGenericType();
                    o0 = "getGenericType(...)";
                    api.kotlin.jvm.internal.p.e(o2, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    oA2 = ((api.java.lang.reflect.Field) arg1).getDeclaringClass();
                case 2:
                    o3 = oA2;
                    block = 4; continue;
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    block = 2; continue;
                case 4:
                    arg2 = 0;
                    oA2 = null;
                    o4 = new api.java.lang.reflect.Type[arg2];
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    ((api.M6.f) o0).$init(o1, o2, o3, o4, o5);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/reflect/Field;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.M6.f$f) self).$init(arg1, arg2);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.M6.f) self).b(arg1);
                    o0 = ((api.M6.f) self).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
                    o1 = ((api.M6.f) self).d();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.i.I(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    return arg1;
            }
        }
    }
}
