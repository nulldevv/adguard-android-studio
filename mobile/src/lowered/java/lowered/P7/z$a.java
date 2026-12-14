package lowered.P7;

/** P7.z$a */
public final class z$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.P7.z$a) self).$init();
        return;
    }

    /** a(Ljava/lang/reflect/Type;)LP7/z; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    i2 = ((api.java.lang.Class) o1).isPrimitive();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.P7.x.$allocate();
                    ((api.P7.x) arg1).$init(o1);
                    block = 12; continue;
                case 3:
                    i1 = (arg1 instanceof api.java.lang.reflect.GenericArrayType ? 1 : 0);
                    if (i1 != 0) { block = 11; continue; }
                case 4:
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    i0 = (arg1 instanceof api.java.lang.reflect.WildcardType ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = api.P7.C.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.WildcardType.class);
                    ((api.P7.C) o0).$init(arg1);
                case 9:
                    arg1 = o0;
                    block = 12; continue;
                case 10:
                    o0 = api.P7.n.$allocate();
                    ((api.P7.n) o0).$init(arg1);
                    block = 9; continue;
                case 11:
                    o0 = api.P7.k.$allocate();
                    ((api.P7.k) o0).$init(arg1);
                    block = 9; continue;
                case 12:
                    return arg1;
            }
        }
    }
}
