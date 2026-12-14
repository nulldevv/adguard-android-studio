package lowered.n7;

/** n7.a$a */
public final class a$a {
    /** Ln7/a$a; */
    public static Object a;
    /** Ljava/lang/reflect/Method; */
    public static Object b;
    /** Ljava/lang/reflect/Method; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n7.a$a.$allocate();
                    ((api.n7.a$a) o0).$init();
                    api.n7.a$a.a = o0;
                    o0 = api.java.lang.Throwable.class;
                    o1 = ((api.java.lang.Class) o0).getMethods();
                    api.kotlin.jvm.internal.p.d(o1);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = 0;
                    o5 = null;
                    if (i4 >= i2) { block = 6; continue; }
                case 2:
                    o6 = ((Object[]) o1)[i4];
                    o7 = ((api.java.lang.reflect.Method) o6).getName();
                    o8 = "addSuppressed";
                    i7 = api.kotlin.jvm.internal.p.b(o7, o8);
                    if (i7 == 0) { block = 5; continue; }
                case 3:
                    o7 = ((api.java.lang.reflect.Method) o6).getParameterTypes();
                    o8 = "getParameterTypes(...)";
                    api.kotlin.jvm.internal.p.f(o7, o8);
                    o7 = api.f7.i.l0(o7);
                    i7 = api.kotlin.jvm.internal.p.b(o7, o0);
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 6:
                    o6 = o5;
                case 7:
                    api.n7.a$a.b = o6;
                    i0 = java.lang.reflect.Array.getLength(o1);
                case 8:
                    if (i3 >= i0) { block = 12; continue; }
                case 9:
                    o2 = ((Object[]) o1)[i3];
                    o4 = ((api.java.lang.reflect.Method) o2).getName();
                    o6 = "getSuppressed";
                    i4 = api.kotlin.jvm.internal.p.b(o4, o6);
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o5 = o2;
                    block = 12; continue;
                case 11:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 12:
                    api.n7.a$a.c = o5;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }
}
