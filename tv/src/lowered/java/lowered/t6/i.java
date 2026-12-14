package lowered.t6;

/** t6.i */
public final class i {
    /** Lt6/i; */
    public static Object a;
    /** Lt6/i$a; */
    public static Object b;
    /** Lt6/i$a; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t6.i.$allocate();
        ((api.t6.i) o0).$init();
        api.t6.i.a = o0;
        o0 = api.t6.i$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t6.i$a) o0).$init(o1, o1, o1);
        api.t6.i.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lt6/a;)Lt6/i$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.Class.class;
                        o1 = "getModule";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        o1 = ((api.java.lang.Object) arg1).$getClass();
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        o3 = "java.lang.Module";
                        o1 = ((api.java.lang.ClassLoader) o1).loadClass(o3);
                        o3 = "getDescriptor";
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o2);
                        arg1 = ((api.java.lang.Object) arg1).$getClass();
                        arg1 = ((api.java.lang.Class) arg1).getClassLoader();
                        o3 = "java.lang.module.ModuleDescriptor";
                        arg1 = ((api.java.lang.ClassLoader) arg1).loadClass(o3);
                        o3 = "name";
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethod(o3, o2);
                        o2 = api.t6.i$a.$allocate();
                        ((api.t6.i$a) o2).$init(o0, o1, arg1);
                        api.t6.i.c = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o2;
                case 2:
                    arg1 = api.t6.i.b;
                    api.t6.i.c = arg1;
                    return arg1;
            }
        }
    }

    /** b(Lt6/a;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "continuation";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.t6.i.c;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.t6.i) self).a(arg1);
                case 2:
                    o1 = api.t6.i.b;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o1 = ((api.t6.i$a) o0).a;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                    block = 7; continue;
                case 6:
                    arg1 = o2;
                case 7:
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o1 = ((api.t6.i$a) o0).b;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                    block = 12; continue;
                case 11:
                    arg1 = o2;
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    return o2;
                case 14:
                    o0 = ((api.t6.i$a) o0).c;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o2);
                    block = 17; continue;
                case 16:
                    arg1 = o2;
                case 17:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 19:
                    return o2;
            }
        }
    }
}
