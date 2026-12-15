package lowered.X6;

/** ReflectJavaRecordComponent.kt (X6.a) */
public final class a {
    /** LX6/a; */
    public static Object a;
    /** LX6/a$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X6.a.$allocate();
        ((api.X6.a) o0).$init();
        api.X6.a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Object;)LX6/a$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.X6.ReflectJavaRecordComponent$a.$allocate();
                        o2 = "getType";
                        o2 = ((api.java.lang.Class) arg1).getMethod(o2, o0);
                        o3 = "getAccessor";
                        arg1 = ((api.java.lang.Class) arg1).getMethod(o3, o0);
                        ((api.X6.ReflectJavaRecordComponent$a) o1).$init(o2, arg1);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = api.X6.ReflectJavaRecordComponent$a.$allocate();
                    ((api.X6.ReflectJavaRecordComponent$a) o1).$init(o0, o0);
                case 4:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/Object;)LX6/a$a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.a.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.X6.a) self).a(arg1);
                    api.X6.a.b = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Object;)Ljava/lang/reflect/Method; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recordComponent";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.X6.a) self).b(arg1);
                    o0 = ((api.X6.ReflectJavaRecordComponent$a) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    o0 = "null cannot be cast to non-null type java.lang.reflect.Method";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Method.class);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Class; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recordComponent";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.X6.a) self).b(arg1);
                    o0 = ((api.X6.ReflectJavaRecordComponent$a) o0).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    o0 = "null cannot be cast to non-null type java.lang.Class<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    return arg1;
            }
        }
    }
}
