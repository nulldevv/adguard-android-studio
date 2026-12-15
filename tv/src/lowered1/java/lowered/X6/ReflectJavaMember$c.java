package lowered.X6;

/** ReflectJavaMember.kt (X6.c) */
public final class ReflectJavaMember$c {
    /** LX6/c; */
    public static Object a;
    /** LX6/c$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X6.ReflectJavaMember$c.$allocate();
        ((api.X6.ReflectJavaMember$c) o0).$init();
        api.X6.ReflectJavaMember$c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/reflect/Member;)LX6/c$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "member";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "getParameters";
                        o1 = ((api.java.lang.Class) arg1).getMethod(o1, o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = api.X6.d.e(arg1);
                    o2 = "java.lang.reflect.Parameter";
                    arg1 = ((api.java.lang.ClassLoader) arg1).loadClass(o2);
                    o2 = api.X6.ReflectJavaMember$a.$allocate();
                    o3 = "getName";
                    arg1 = ((api.java.lang.Class) arg1).getMethod(o3, o0);
                    ((api.X6.ReflectJavaMember$a) o2).$init(o1, arg1);
                    return o2;
                case 3:
                    arg1 = api.X6.ReflectJavaMember$a.$allocate();
                    ((api.X6.ReflectJavaMember$a) arg1).$init(o0, o0);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/reflect/Member;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "member";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.X6.ReflectJavaMember$c.b;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = api.X6.ReflectJavaMember$c.b;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o0 = api.X6.ReflectJavaMember$c.a;
                        o0 = ((api.X6.ReflectJavaMember$c) o0).a(arg1);
                        api.X6.ReflectJavaMember$c.b = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    bridge.Runtime.unlock(self);
                    block = 8; continue;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
                case 8:
                    o1 = ((api.X6.ReflectJavaMember$a) o0).b();
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    return o2;
                case 10:
                    o0 = ((api.X6.ReflectJavaMember$a) o0).a();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    return o2;
                case 12:
                    arg1 = ((api.java.lang.reflect.Method) o1).invoke(arg1, o2);
                    o1 = "null cannot be cast to non-null type kotlin.Array<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 0;
                    o4 = null;
                case 13:
                    if (i4 >= i3) { block = 15; continue; }
                case 14:
                    o5 = ((Object[]) arg1)[i4];
                    o5 = ((api.java.lang.reflect.Method) o0).invoke(o5, o2);
                    o6 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.d(o5, o6);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    ((api.java.util.Collection) o1).add(o5);
                    i4 = i4 + 1;
                    block = 13; continue;
                case 15:
                    return o1;
            }
        }
    }
}
