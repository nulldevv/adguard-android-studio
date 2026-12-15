package lowered.P7;

/** ReflectJavaClass.kt (P7.b) */
public final class b {
    /** LP7/b; */
    public static Object a;
    /** LP7/b$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P7.b.$allocate();
        ((api.P7.b) o0).$init();
        api.P7.b.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LP7/b$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Class.class;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.P7.ReflectJavaClass$a$b$a.$allocate();
                        o3 = "isSealed";
                        o3 = ((api.java.lang.Class) o0).getMethod(o3, o1);
                        o4 = "getPermittedSubclasses";
                        o4 = ((api.java.lang.Class) o0).getMethod(o4, o1);
                        o5 = "isRecord";
                        o5 = ((api.java.lang.Class) o0).getMethod(o5, o1);
                        o6 = "getRecordComponents";
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o1);
                        ((api.P7.ReflectJavaClass$a$b$a) o2).$init(o3, o4, o5, o0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o2 = api.P7.ReflectJavaClass$a$b$a.$allocate();
                    ((api.P7.ReflectJavaClass$a$b$a) o2).$init(o1, o1, o1, o1);
                case 4:
                    return o2;
            }
        }
    }

    /** b()LP7/b$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P7.b.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.P7.b) self).a();
                    api.P7.b.b = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Class;)[Ljava/lang/Class; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.P7.b) self).b();
                    o0 = ((api.P7.ReflectJavaClass$a$b$a) o0).a();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    o0 = "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class[].class);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Class;)[Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.P7.b) self).b();
                    o0 = ((api.P7.ReflectJavaClass$a$b$a) o0).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Class;)Ljava/lang/Boolean; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.P7.b) self).b();
                    o0 = ((api.P7.ReflectJavaClass$a$b$a) o0).c();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    o0 = "null cannot be cast to non-null type kotlin.Boolean";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Class;)Ljava/lang/Boolean; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "clazz";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.P7.b) self).b();
                    o0 = ((api.P7.ReflectJavaClass$a$b$a) o0).d();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    o0 = "null cannot be cast to non-null type kotlin.Boolean";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
            }
        }
    }
}
