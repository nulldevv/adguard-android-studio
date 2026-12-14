package lowered.W6;

/** W6.m */
public final class m {
    /** LW6/m; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W6.m.$allocate();
        ((api.W6.m) o0).$init();
        api.W6.m.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/reflect/Constructor;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constructor";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.reflect.Constructor) arg1).getParameterTypes();
                    o1 = "getParameterTypes(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    api.kotlin.jvm.internal.p.c(o3);
                    o3 = api.X6.d.b(o3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ")V";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/reflect/Field;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "field";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.java.lang.reflect.Field) arg1).getType();
        o0 = "getType(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = api.X6.d.b(arg1);
        return arg1;
    }

    /** c(Ljava/lang/reflect/Method;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    o2 = "getParameterTypes(...)";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    api.kotlin.jvm.internal.p.c(o4);
                    o4 = api.X6.d.b(o4);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.reflect.Method) arg1).getReturnType();
                    o1 = "getReturnType(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    arg1 = api.X6.d.b(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }
}
