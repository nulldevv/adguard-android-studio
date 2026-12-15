package lowered.P7;

/** ReflectJavaConstructor.kt (P7.o) */
public final class ReflectJavaConstructor {
    /** Ljava/lang/reflect/Constructor; */
    public Object a;

    /** <init>(Ljava/lang/reflect/Constructor;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "member";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.P7.ReflectJavaMember$t) self).$init();
        ((api.P7.ReflectJavaConstructor) self).a = arg1;
        return;
    }

    /** R()Ljava/lang/reflect/Member; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaConstructor) self).T();
        return o0;
    }

    /** T()Ljava/lang/reflect/Constructor; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaConstructor) self).a;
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
                    o0 = ((api.P7.ReflectJavaConstructor) self).T();
                    o0 = ((api.java.lang.reflect.Constructor) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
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
                    o5 = api.P7.ReflectJavaTypeParameter.$allocate();
                    ((api.P7.ReflectJavaTypeParameter) o5).$init(o4);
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
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaConstructor) self).T();
                    o0 = ((api.java.lang.reflect.Constructor) o0).getGenericParameterTypes();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o1 = ((api.P7.ReflectJavaConstructor) self).T();
                    o1 = ((api.java.lang.reflect.Constructor) o1).getDeclaringClass();
                    o2 = ((api.java.lang.Class) o1).getDeclaringClass();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.lang.Class) o1).getModifiers();
                    i1 = api.java.lang.reflect.Modifier.isStatic(i1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.f7.i.l(o0, i1, i2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type[].class);
                case 5:
                    o1 = ((api.P7.ReflectJavaConstructor) self).T();
                    o1 = ((api.java.lang.reflect.Constructor) o1).getParameterAnnotations();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 < i3) { block = 9; continue; }
                case 6:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= i3) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i3;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.f7.i.l(o1, i2, i3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation[][].class);
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o2 = ((api.P7.ReflectJavaConstructor) self).T();
                    i2 = ((api.java.lang.reflect.Constructor) o2).isVarArgs();
                    o0 = ((api.P7.ReflectJavaMember$t) self).S(o0, o1, i2);
                    return o0;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal generic signature: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.P7.ReflectJavaConstructor) self).T();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
