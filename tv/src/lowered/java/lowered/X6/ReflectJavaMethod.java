package lowered.X6;

/** ReflectJavaMethod.kt (X6.u) */
public final class ReflectJavaMethod {
    /** Ljava/lang/reflect/Method; */
    public Object a;

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "member";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaMember$t) self).$init();
        ((api.X6.ReflectJavaMethod) self).a = arg1;
        return;
    }

    /** L()Z */
    public static int L(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h7.r) self).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** R()Ljava/lang/reflect/Member; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaMethod) self).T();
        return o0;
    }

    /** T()Ljava/lang/reflect/Method; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaMethod) self).a;
        return o0;
    }

    /** U()LX6/z; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.X6.ReflectJavaType.a;
        o1 = ((api.X6.ReflectJavaMethod) self).T();
        o1 = ((api.java.lang.reflect.Method) o1).getGenericReturnType();
        o2 = "getGenericReturnType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o0 = ((api.X6.ReflectJavaType$a) o0).a(o1);
        return o0;
    }

    /** getReturnType()Lh7/x; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaMethod) self).U();
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaMethod) self).T();
                    o0 = ((api.java.lang.reflect.Method) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.X6.ReflectJavaTypeParameter.$allocate();
                    ((api.X6.ReflectJavaTypeParameter) o5).$init(o4);
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.X6.ReflectJavaMethod) self).T();
        o0 = ((api.java.lang.reflect.Method) o0).getGenericParameterTypes();
        o1 = "getGenericParameterTypes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o1 = ((api.X6.ReflectJavaMethod) self).T();
        o1 = ((api.java.lang.reflect.Method) o1).getParameterAnnotations();
        o2 = "getParameterAnnotations(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation[][].class);
        o2 = ((api.X6.ReflectJavaMethod) self).T();
        i2 = ((api.java.lang.reflect.Method) o2).isVarArgs();
        o0 = ((api.X6.ReflectJavaMember$t) self).S(o0, o1, i2);
        return o0;
    }

    /** u()Lh7/b; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaMethod) self).T();
                    o0 = ((api.java.lang.reflect.Method) o0).getDefaultValue();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.X6.ReflectJavaAnnotationArguments$f.b;
                    o1 = ((api.X6.ReflectJavaAnnotationArguments$a) o2).a(o0, o1);
                case 2:
                    return o1;
            }
        }
    }
}
