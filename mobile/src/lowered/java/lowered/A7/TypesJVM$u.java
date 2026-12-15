package lowered.A7;

/** TypesJVM.kt (A7.u) */
public final class TypesJVM$u {

    /** a(LA7/n;Z)Ljava/lang/reflect/Type; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = api.A7.TypesJVM$u.c(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/lang/reflect/Type;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = api.A7.TypesJVM$u.h(arg1);
        return arg1;
    }

    /** c(LA7/n;Z)Ljava/lang/reflect/Type; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A7.KType) arg1).e();
                    i1 = (o0 instanceof api.A7.KTypeParameter ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.A7.TypesJVM$t.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.A7.KTypeParameter.class);
                    ((api.A7.TypesJVM$t) arg1).$init(o0);
                    return arg1;
                case 2:
                    i1 = (o0 instanceof api.kotlin.reflect.KClass ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.kotlin.reflect.KClass.class);
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.s7.JvmClassMapping.c(o0);
                    block = 6; continue;
                case 5:
                    oA1 = api.s7.JvmClassMapping.b(o0);
                case 6:
                    o0 = ((api.A7.KType) arg1).getArguments();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return oA1;
                case 8:
                    i1 = ((api.java.lang.Class) oA1).isArray();
                    if (i1 == 0) { block = 26; continue; }
                case 9:
                    o1 = ((api.java.lang.Class) oA1).getComponentType();
                    i1 = ((api.java.lang.Class) o1).isPrimitive();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    return oA1;
                case 11:
                    o0 = api.f7.q.O0(o0);
                    o0 = bridge.Runtime.cast(o0, api.A7.KTypeProjection.class);
                    if (o0 == null) { block = 25; continue; }
                case 12:
                    arg1 = ((api.A7.KTypeProjection) o0).a();
                    o0 = ((api.A7.KTypeProjection) o0).b();
                    i1 = -1;
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    iA0 = i1;
                    block = 15; continue;
                case 14:
                    o2 = api.A7.TypesJVM$a$u$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o2)[iA0];
                case 15:
                    if (iA0 == i1) { block = 24; continue; }
                case 16:
                    i1 = 1;
                    if (iA0 == i1) { block = 24; continue; }
                case 17:
                    i2 = 2;
                    if (iA0 == i2) { block = 21; continue; }
                case 18:
                    i2 = 3;
                    if (iA0 != i2) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    iA0 = 0;
                    arg1 = null;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.A7.TypesJVM$u.d(o0, iA0, i1, o2);
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    oA1 = api.A7.TypesJVM$a.$allocate();
                    ((api.A7.TypesJVM$a) oA1).$init(arg1);
                case 24:
                    return oA1;
                case 25:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "kotlin.Array must have exactly one type argument: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 26:
                    arg1 = api.A7.TypesJVM$u.e(oA1, o0);
                    return arg1;
                case 27:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported type classifier: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(arg1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** d(LA7/n;ZILjava/lang/Object;)Ljava/lang/reflect/Type; */
    public static Object d(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.A7.TypesJVM$u.c(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Type; */
    public static Object e(Object jClass, Object arguments) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) jClass).getDeclaringClass();
                    i1 = 10;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arguments, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arguments = ((api.java.lang.Iterable) arguments).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arguments).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arguments).next();
                    o1 = bridge.Runtime.cast(o1, api.A7.KTypeProjection.class);
                    o1 = api.A7.TypesJVM$u.getJavaType(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 2; continue;
                case 4:
                    arguments = api.A7.TypesJVM$s.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.A7.TypesJVM$s) arguments).$init(jClass, o1, o0);
                    return arguments;
                case 5:
                    i2 = ((api.java.lang.Class) jClass).getModifiers();
                    i2 = api.java.lang.reflect.Modifier.isStatic(i2);
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arguments, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    arguments = ((api.java.lang.Iterable) arguments).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) arguments).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) arguments).next();
                    o1 = bridge.Runtime.cast(o1, api.A7.KTypeProjection.class);
                    o1 = api.A7.TypesJVM$u.getJavaType(o1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 7; continue;
                case 9:
                    arguments = api.A7.TypesJVM$s.$allocate();
                    ((api.A7.TypesJVM$s) arguments).$init(jClass, o0, o2);
                    return arguments;
                case 10:
                    o2 = ((api.java.lang.Class) jClass).getTypeParameters();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = ((api.java.util.List) arguments).size();
                    o3 = ((api.java.util.List) arguments).subList(i2, i3);
                    o0 = api.A7.TypesJVM$u.e(o0, o3);
                    i3 = 0;
                    o3 = null;
                    arguments = ((api.java.util.List) arguments).subList(i3, i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arguments, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    arguments = ((api.java.lang.Iterable) arguments).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) arguments).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) arguments).next();
                    o1 = bridge.Runtime.cast(o1, api.A7.KTypeProjection.class);
                    o1 = api.A7.TypesJVM$u.getJavaType(o1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 11; continue;
                case 13:
                    arguments = api.A7.TypesJVM$s.$allocate();
                    ((api.A7.TypesJVM$s) arguments).$init(jClass, o0, o2);
                    return arguments;
            }
        }
    }

    /** f(LA7/n;)Ljava/lang/reflect/Type; */
    public static Object getJavaType(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.kotlin.jvm.internal.KTypeBase ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.internal.KTypeBase.class);
                    o0 = ((api.kotlin.jvm.internal.KTypeBase) o0).q();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.A7.TypesJVM$u.d(arg1, i2, i0, o1);
                    return arg1;
            }
        }
    }

    /** g(LA7/p;)Ljava/lang/reflect/Type; */
    public static Object getJavaType2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A7.KTypeProjection) arg1).d();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.A7.TypesJVM$v.j;
                    arg1 = ((api.A7.TypesJVM$a$v$a) arg1).a();
                    return arg1;
                case 2:
                    arg1 = ((api.A7.KTypeProjection) arg1).c();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    o1 = api.A7.TypesJVM$a$u$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 8; continue; }
                case 3:
                    i3 = 2;
                    if (i0 == i3) { block = 7; continue; }
                case 4:
                    i3 = 3;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    o0 = api.A7.TypesJVM$v.$allocate();
                    arg1 = api.A7.TypesJVM$u.c(arg1, i2);
                    ((api.A7.TypesJVM$v) o0).$init(arg1, o1);
                    block = 9; continue;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.A7.TypesJVM$u.c(arg1, i2);
                    block = 9; continue;
                case 8:
                    o0 = api.A7.TypesJVM$v.$allocate();
                    arg1 = api.A7.TypesJVM$u.c(arg1, i2);
                    ((api.A7.TypesJVM$v) o0).$init(o1, arg1);
                case 9:
                    return o0;
            }
        }
    }

    /** h(Ljava/lang/reflect/Type;)Ljava/lang/String; */
    public static Object h(Object type) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (type instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = type;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    i1 = ((api.java.lang.Class) o0).isArray();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.A7.TypesJVM$b.e;
                    type = api.M8.k.h(type, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.M8.k.x(type);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "[]";
                    iA0 = api.M8.k.m(type);
                    type = api.N8.o.A(o1, iA0);
                    ((api.java.lang.StringBuilder) o0).append(type);
                    type = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    type = ((api.java.lang.Class) o0).getName();
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(type);
                    block = 6; continue;
                case 5:
                    type = ((api.java.lang.Object) type).$toString();
                case 6:
                    return type;
            }
        }
    }
}
