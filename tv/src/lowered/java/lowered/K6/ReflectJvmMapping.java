package lowered.K6;

/** ReflectJvmMapping.kt (K6.c) */
public final class ReflectJvmMapping {

    /** a(Ljava/util/Collection;Ljava/lang/reflect/Method;)LI6/f; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.KCallable.class);
                    i2 = (o1 instanceof api.I6.KFunction ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.I6.KCallable) o1).getName();
                    o3 = ((api.java.lang.reflect.Method) arg2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.I6.KFunction.class);
                    o2 = api.K6.ReflectJvmMapping.getJavaMethod(o1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg2);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I6.KCallable.class);
                    i1 = (o0 instanceof api.I6.KFunction ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    o1 = ((api.I6.KCallable) o0).getName();
                    o2 = ((api.java.lang.reflect.Method) arg2).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 7; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.I6.KFunction.class);
                    o1 = api.K6.ReflectJvmMapping.getJavaMethod(o0);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 11:
                    return o0;
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/Collection;Ljava/lang/reflect/Field;)LI6/k; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I6.KCallable.class);
                    i2 = (o1 instanceof api.I6.KProperty$k ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.I6.KCallable) o1).getName();
                    o3 = ((api.java.lang.reflect.Field) arg2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.I6.KProperty$k.class);
                    o2 = api.K6.ReflectJvmMapping.getJavaField(o1);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg2);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    return o1;
                case 6:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I6.KCallable.class);
                    i1 = (o0 instanceof api.I6.KProperty$k ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 9:
                    o1 = ((api.I6.KCallable) o0).getName();
                    o2 = ((api.java.lang.reflect.Field) arg2).getName();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 7; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.I6.KProperty$k.class);
                    o1 = api.K6.ReflectJvmMapping.getJavaField(o0);
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 11:
                    return o0;
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c(LI6/f;)Ljava/lang/reflect/Constructor; */
    public static Object getJavaConstructor(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.L6.N.b(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.L6.KCallableImpl) arg1).getCaller();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.M6.Caller$e) arg1).getMember();
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    i1 = (arg1 instanceof api.java.lang.reflect.Constructor ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                case 6:
                    return o0;
            }
        }
    }

    /** d(LI6/k;)Ljava/lang/reflect/Field; */
    public static Object getJavaField(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.L6.N.d(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.L6.KPropertyImpl$A) arg1).getJavaField();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** e(LI6/k;)Ljava/lang/reflect/Method; */
    public static Object getJavaGetter(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.I6.KProperty$k) arg1).getGetter();
        arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
        return arg1;
    }

    /** f(LI6/f;)Ljava/lang/reflect/Method; */
    public static Object getJavaMethod(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.L6.N.b(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.L6.KCallableImpl) arg1).getCaller();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.M6.Caller$e) arg1).getMember();
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    i1 = (arg1 instanceof api.java.lang.reflect.Method ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                case 6:
                    return o0;
            }
        }
    }

    /** g(LI6/g;)Ljava/lang/reflect/Method; */
    public static Object getJavaSetter(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.I6.KProperty$g) arg1).getSetter();
        arg1 = api.K6.ReflectJvmMapping.getJavaMethod(arg1);
        return arg1;
    }

    /** h(LI6/n;)Ljava/lang/reflect/Type; */
    public static Object getJavaType(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.L6.KTypeImpl.class);
                    o0 = ((api.L6.KTypeImpl) o0).getJavaType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.I6.TypesJVM$u.getJavaType2(arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** i(Ljava/lang/reflect/Member;)LI6/e; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W6.ReflectKotlinClass$f.c;
                    o1 = ((api.java.lang.reflect.Member) arg1).getDeclaringClass();
                    o2 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.W6.ReflectKotlinClass$a) o0).a(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W6.ReflectKotlinClass$f) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.k7.KotlinClassHeader) o0).c();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = -1;
                    block = 7; continue;
                case 6:
                    o3 = api.K6.ReflectJvmMapping$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o3)[i0];
                case 7:
                    i3 = 1;
                    if (i0 == i3) { block = 11; continue; }
                case 8:
                    i3 = 2;
                    if (i0 == i3) { block = 11; continue; }
                case 9:
                    i3 = 3;
                    if (i0 == i3) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.L6.KPackageImpl.$allocate();
                    arg1 = ((api.java.lang.reflect.Member) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    ((api.L6.KPackageImpl) o1).$init(arg1);
                case 12:
                    return o1;
            }
        }
    }

    /** j(Ljava/lang/reflect/Constructor;)LI6/f; */
    public static Object getKotlinFunction(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.java.lang.reflect.Constructor) arg1).getDeclaringClass();
                    o1 = "getDeclaringClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o0 = ((api.kotlin.reflect.KClass) o0).getConstructors();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I6.KFunction.class);
                    o2 = api.K6.ReflectJvmMapping.getJavaConstructor(o2);
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I6.KFunction.class);
                    return o1;
            }
        }
    }

    /** k(Ljava/lang/reflect/Method;)LI6/f; */
    public static Object getKotlinFunction2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    o1 = "getDeclaringClass(...)";
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = api.K6.ReflectJvmMapping.i(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.I6.KDeclarationContainer) o0).getMembers();
                    arg1 = api.K6.ReflectJvmMapping.a(o0, arg1);
                    return arg1;
                case 3:
                    o0 = ((api.java.lang.reflect.Method) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o0 = api.J6.KClasses.getCompanionObject(o0);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o2 = api.A6.JvmClassMapping.b(o0);
                    o3 = ((api.java.lang.reflect.Method) arg1).getName();
                    o4 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o4 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    o5 = "getParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    i5 = java.lang.reflect.Array.getLength(o4);
                    o4 = api.java.util.Arrays.copyOf$2(o4, i5);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class[].class);
                    o2 = api.L6.N.j(o2, o3, o4);
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    o0 = api.J6.KClasses.getFunctions(o0);
                    o0 = api.K6.ReflectJvmMapping.a(o0, o2);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.java.lang.reflect.Method) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o0 = api.J6.KClasses.getFunctions(o0);
                    arg1 = api.K6.ReflectJvmMapping.a(o0, arg1);
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/reflect/Field;)LI6/k; */
    public static Object getKotlinProperty(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.reflect.Field) arg1).isSynthetic();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.reflect.Field) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    o1 = "getDeclaringClass(...)";
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = api.K6.ReflectJvmMapping.i(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.I6.KDeclarationContainer) o0).getMembers();
                    arg1 = api.K6.ReflectJvmMapping.b(o0, arg1);
                    return arg1;
                case 5:
                    o0 = ((api.java.lang.reflect.Field) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o0 = api.J6.KClasses.getCompanionObject(o0);
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.lang.reflect.Field) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
                    o3 = ((api.java.lang.reflect.Field) arg1).getName();
                    o4 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o2 = api.L6.N.i(o2, o3);
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    o0 = api.J6.KClasses.getMemberProperties(o0);
                    o0 = api.K6.ReflectJvmMapping.b(o0, o2);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    o0 = ((api.java.lang.reflect.Field) arg1).getDeclaringClass();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.A6.JvmClassMapping.e(o0);
                    o0 = api.J6.KClasses.getMemberProperties(o0);
                    arg1 = api.K6.ReflectJvmMapping.b(o0, arg1);
                    return arg1;
            }
        }
    }
}
