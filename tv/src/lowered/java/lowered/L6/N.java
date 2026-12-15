package lowered.L6;

/** util.kt (L6.N) */
public final class N {
    /** Lq7/c; */
    public static Object JVM_STATIC;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q7.FqName.$allocate();
        o1 = "kotlin.jvm.JvmStatic";
        ((api.q7.FqName) o0).$init(o1);
        api.L6.N.JVM_STATIC = o0;
        return;
    }

    /** a(Lw7/b;Ljava/lang/ClassLoader;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.w7.w ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.w7.w.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 61; continue; }
                case 4:
                    o0 = ((api.w7.w) o0).c();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 61; continue;
                case 6:
                    o2 = ((api.w7.g) arg1).b();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.w7.g.class);
                    o4 = api.L6.N.u(o4, arg2);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 7; continue;
                case 9:
                    o2 = api.O6.KotlinBuiltIns.N(o0);
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = -1;
                    block = 12; continue;
                case 11:
                    o4 = api.L6.N$a.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o4)[i2];
                case 12:
                    i4 = 0;
                    o4 = null;
                    switch (i2) {
                        case -1: block = 38; continue;
                        case 0: block = 13; continue;
                        case 1: block = 35; continue;
                        case 2: block = 32; continue;
                        case 3: block = 29; continue;
                        case 4: block = 26; continue;
                        case 5: block = 23; continue;
                        case 6: block = 20; continue;
                        case 7: block = 17; continue;
                        case 8: block = 14; continue;
                    }
                case 13:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new double[iA0];
                case 15:
                    if (i4 >= iA0) { block = 57; continue; }
                case 16:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Double";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Double.class);
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Double) o0).doubleValue());
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l0);
                    i4 = i4 + 1;
                    block = 15; continue;
                case 17:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new long[iA0];
                case 18:
                    if (i4 >= iA0) { block = 57; continue; }
                case 19:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Long";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                    l0 = ((api.java.lang.Long) o0).longValue();
                    ((long[]) arg2)[i4] = l0;
                    i4 = i4 + 1;
                    block = 18; continue;
                case 20:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new float[iA0];
                case 21:
                    if (i4 >= iA0) { block = 57; continue; }
                case 22:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    ((float[]) arg2)[i4] = Float.intBitsToFloat(i0);
                    i4 = i4 + 1;
                    block = 21; continue;
                case 23:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new int[iA0];
                case 24:
                    if (i4 >= iA0) { block = 57; continue; }
                case 25:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Int";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((int[]) arg2)[i4] = i0;
                    i4 = i4 + 1;
                    block = 24; continue;
                case 26:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new short[iA0];
                case 27:
                    if (i4 >= iA0) { block = 57; continue; }
                case 28:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Short";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Short.class);
                    i0 = ((api.java.lang.Short) o0).shortValue();
                    ((short[]) arg2)[i4] = (short) i0;
                    i4 = i4 + 1;
                    block = 27; continue;
                case 29:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new byte[iA0];
                case 30:
                    if (i4 >= iA0) { block = 57; continue; }
                case 31:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Byte";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Byte.class);
                    i0 = ((api.java.lang.Byte) o0).byteValue();
                    ((byte[]) arg2)[i4] = (byte) i0;
                    i4 = i4 + 1;
                    block = 30; continue;
                case 32:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new char[iA0];
                case 33:
                    if (i4 >= iA0) { block = 57; continue; }
                case 34:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Char";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Character.class);
                    i0 = ((api.java.lang.Character) o0).charValue();
                    ((char[]) arg2)[i4] = (char) i0;
                    i4 = i4 + 1;
                    block = 33; continue;
                case 35:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new boolean[iA0];
                case 36:
                    if (i4 >= iA0) { block = 57; continue; }
                case 37:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.Boolean";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((byte[]) arg2)[i4] = (byte) i0;
                    i4 = i4 + 1;
                    block = 36; continue;
                case 38:
                    i2 = api.O6.KotlinBuiltIns.c0(o0);
                    if (i2 == 0) { block = 60; continue; }
                case 39:
                    o0 = ((api.I7.KotlinType$G) o0).H0();
                    o0 = api.n6.q.M0(o0);
                    o0 = bridge.Runtime.cast(o0, api.I7.TypeProjection.class);
                    o0 = ((api.I7.TypeProjection) o0).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o2 = ((api.I7.KotlinType$G) o0).J0();
                    o2 = ((api.I7.TypeConstructor) o2).q();
                    i5 = (o2 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i5 == 0) { block = 41; continue; }
                case 40:
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassDescriptor.class);
                    block = 42; continue;
                case 41:
                    o2 = o1;
                case 42:
                    if (o2 == null) { block = 59; continue; }
                case 43:
                    i0 = api.O6.KotlinBuiltIns.v0(o0);
                    if (i0 == 0) { block = 47; continue; }
                case 44:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new api.java.lang.String[iA0];
                case 45:
                    if (i4 >= iA0) { block = 57; continue; }
                case 46:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    ((Object[]) arg2)[i4] = o0;
                    i4 = i4 + 1;
                    block = 45; continue;
                case 47:
                    i0 = api.O6.KotlinBuiltIns.l0(o2);
                    if (i0 == 0) { block = 51; continue; }
                case 48:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = new api.java.lang.Class[iA0];
                case 49:
                    if (i4 >= iA0) { block = 57; continue; }
                case 50:
                    o0 = ((api.java.util.List) o3).get(i4);
                    o1 = "null cannot be cast to non-null type java.lang.Class<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    ((Object[]) arg2)[i4] = o0;
                    i4 = i4 + 1;
                    block = 49; continue;
                case 51:
                    o0 = api.y7.DescriptorUtils.k(o2);
                    if (o0 == null) { block = 58; continue; }
                case 52:
                    i2 = 4;
                    arg2 = api.L6.N.q(arg2, o0, i4, i2, o1);
                    if (arg2 != null) { block = 54; continue; }
                case 53:
                    block = 58; continue;
                case 54:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    iA0 = ((api.java.util.List) arg1).size();
                    arg1 = api.java.lang.reflect.Array.newInstance(arg2, iA0);
                    arg2 = "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, arg2);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                    iA0 = ((api.java.util.List) o3).size();
                case 55:
                    if (i4 >= iA0) { block = 57; continue; }
                case 56:
                    o0 = ((api.java.util.List) o3).get(i4);
                    ((Object[]) arg2)[i4] = o0;
                    i4 = i4 + 1;
                    block = 55; continue;
                case 57:
                    return arg2;
                case 58:
                    return o1;
                case 59:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Not a class type: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 60:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Not an array type: ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 61:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/Object;)LL6/j; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.L6.KCallableImpl ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.L6.KCallableImpl.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    o0 = api.L6.N.c(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.L6.N.d(arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Object;)LL6/o; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.L6.KFunctionImpl ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.L6.KFunctionImpl.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 12; continue; }
                case 4:
                    i0 = (arg1 instanceof api.kotlin.jvm.internal.FunctionReference ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.internal.FunctionReference.class);
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.kotlin.jvm.internal.CallableReference) arg1).compute();
                    block = 10; continue;
                case 9:
                    arg1 = o1;
                case 10:
                    i0 = (arg1 instanceof api.L6.KFunctionImpl ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.L6.KFunctionImpl.class);
                    block = 13; continue;
                case 12:
                    o1 = o0;
                case 13:
                    return o1;
            }
        }
    }

    /** d(Ljava/lang/Object;)LL6/A; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.L6.KPropertyImpl$A ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.L6.KPropertyImpl$A.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 12; continue; }
                case 4:
                    i0 = (arg1 instanceof api.kotlin.jvm.internal.PropertyReference ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.internal.PropertyReference.class);
                    block = 7; continue;
                case 6:
                    arg1 = o1;
                case 7:
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.kotlin.jvm.internal.PropertyReference) arg1).compute();
                    block = 10; continue;
                case 9:
                    arg1 = o1;
                case 10:
                    i0 = (arg1 instanceof api.L6.KPropertyImpl$A ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.L6.KPropertyImpl$A.class);
                    block = 13; continue;
                case 12:
                    o1 = o0;
                case 13:
                    return o1;
            }
        }
    }

    /** e(LS6/a;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.S6.Annotations$a) arg1).getAnnotations();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.S6.AnnotationDescriptor.class);
                    o2 = ((api.S6.AnnotationDescriptor) o1).getSource();
                    i3 = (o2 instanceof api.W6.ReflectAnnotationSource ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.W6.ReflectAnnotationSource.class);
                    o1 = ((api.W6.ReflectAnnotationSource) o2).d();
                    block = 12; continue;
                case 4:
                    i3 = (o2 instanceof api.W6.RuntimeSourceElementFactory$a ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.W6.RuntimeSourceElementFactory$a.class);
                    o1 = ((api.W6.RuntimeSourceElementFactory$a) o2).d();
                    i2 = (o1 instanceof api.X6.ReflectJavaAnnotation ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.X6.ReflectJavaAnnotation.class);
                    block = 8; continue;
                case 7:
                    o1 = o3;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.X6.ReflectJavaAnnotation) o1).Q();
                    block = 12; continue;
                case 10:
                    o1 = o3;
                    block = 12; continue;
                case 11:
                    o1 = api.L6.N.r(o1);
                case 12:
                    if (o1 == null) { block = 1; continue; }
                case 13:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 14:
                    arg1 = api.L6.N.v(o0);
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        return arg1;
    }

    /** g(Ljava/lang/reflect/Type;)Ljava/lang/Object; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    i0 = ((api.java.lang.Class) o0).isPrimitive();
                    if (i0 == 0) { block = 21; continue; }
                case 2:
                    o0 = api.java.lang.Boolean.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.FALSE;
                    block = 22; continue;
                case 4:
                    o0 = api.java.lang.Character.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Character.valueOf(i1);
                    block = 22; continue;
                case 6:
                    o0 = api.java.lang.Byte.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.Byte.valueOf(i1);
                    block = 22; continue;
                case 8:
                    o0 = api.java.lang.Short.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.lang.Short.valueOf(i1);
                    block = 22; continue;
                case 10:
                    o0 = api.java.lang.Integer.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.lang.Integer.valueOf(i1);
                    block = 22; continue;
                case 12:
                    o0 = api.java.lang.Float.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
                    block = 22; continue;
                case 14:
                    o0 = api.java.lang.Long.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    l0 = 0L;
                    arg1 = api.java.lang.Long.valueOf(l0);
                    block = 22; continue;
                case 16:
                    o0 = api.java.lang.Double.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    l0 = 0L;
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    block = 22; continue;
                case 18:
                    o0 = api.java.lang.Void.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Parameter with void type is illegal";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 20:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown primitive: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 21:
                    iA0 = 0;
                    arg1 = null;
                case 22:
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/Class;Ls7/q;Ln7/c;Ln7/g;Ln7/a;Lkotlin/jvm/functions/Function2;)LR6/a; */
    public static Object h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i3 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg6;
                    o2 = "moduleAnchor";
                    o3 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o2 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o2);
                    o2 = "nameResolver";
                    o5 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o2);
                    o2 = "typeTable";
                    o7 = arg4;
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o2);
                    o2 = "metadataVersion";
                    o9 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o2);
                    o2 = "createDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.L6.G.a(arg1);
                    i3 = (o0 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$i.class);
                    o3 = ((api.l7.ProtoBuf$i) o3).m0();
                case 2:
                    o12 = o3;
                    block = 5; continue;
                case 3:
                    i3 = (o0 instanceof api.l7.ProtoBuf$n ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$n.class);
                    o3 = ((api.l7.ProtoBuf$n) o3).n0();
                    block = 2; continue;
                case 5:
                    o13 = api.E7.m.$allocate();
                    o4 = ((api.W6.RuntimeModuleData) o2).a();
                    o6 = ((api.W6.RuntimeModuleData) o2).b();
                    o2 = api.n7.VersionRequirement.b;
                    o8 = ((api.n7.VersionRequirement$a) o2).b();
                    api.kotlin.jvm.internal.Intrinsics.c(o12);
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o3 = o13;
                    o5 = arg3;
                    o7 = arg4;
                    o9 = arg5;
                    ((api.E7.m) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    o2 = api.E7.MemberDeserializer.$allocate();
                    ((api.E7.MemberDeserializer) o2).$init(o13);
                    o0 = ((api.kotlin.jvm.functions.Function2) o1).invoke(o2, arg2);
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableDescriptor.class);
                    return o0;
                case 6:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unsupported message: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** i(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                case 1:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredField(arg2);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** j(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "parameterTypes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        i0 = java.lang.reflect.Array.getLength(arg3);
                        arg3 = api.java.util.Arrays.copyOf$2(arg3, i0);
                        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class[].class);
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethod(arg2, arg3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** k(LR6/a;)LR6/Y; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.CallableDescriptor) arg1).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).F0();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** l()Lq7/c; */
    public static Object l() throws Throwable {
        Object o0 = null;
        o0 = api.L6.N.JVM_STATIC;
        return o0;
    }

    /** m(LI6/n;)Z */
    public static int getNeedsMultiFieldValueClassFlattening(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.L6.KTypeImpl ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.L6.KTypeImpl.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.L6.KTypeImpl) arg1).n();
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    iA0 = api.u7.h.i(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    return i0;
            }
        }
    }

    /** n(LI6/n;)Z */
    public static int isInlineClassType(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.L6.KTypeImpl ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.L6.KTypeImpl.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.L6.KTypeImpl) arg1).n();
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    iA0 = api.u7.h.c(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    return i0;
            }
        }
    }

    /** o(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class; */
    public static Object o(Object classLoader, Object packageName, Object className, int arrayDimensions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlin";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(packageName, o0);
                    if (i0 == 0) { block = 30; continue; }
                case 1:
                    i0 = ((api.java.lang.String) className).$hashCode();
                    switch (i0) {
                        case -901856463: block = 27; continue;
                        case -763279523: block = 24; continue;
                        case -755911549: block = 21; continue;
                        case -74930671: block = 18; continue;
                        case 22374632: block = 15; continue;
                        case 63537721: block = 12; continue;
                        case 601811914: block = 9; continue;
                        case 948852093: block = 6; continue;
                        case 2104330525: block = 3; continue;
                    }
                case 2:
                    block = 30; continue;
                case 3:
                    o0 = "LongArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 30; continue;
                case 5:
                    classLoader = long[].class;
                    return classLoader;
                case 6:
                    o0 = "FloatArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 30; continue;
                case 8:
                    classLoader = float[].class;
                    return classLoader;
                case 9:
                    o0 = "IntArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 30; continue;
                case 11:
                    classLoader = int[].class;
                    return classLoader;
                case 12:
                    o0 = "Array";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 30; continue;
                case 14:
                    classLoader = api.java.lang.Object[].class;
                    return classLoader;
                case 15:
                    o0 = "DoubleArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 30; continue;
                case 17:
                    classLoader = double[].class;
                    return classLoader;
                case 18:
                    o0 = "ByteArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 30; continue;
                case 20:
                    classLoader = byte[].class;
                    return classLoader;
                case 21:
                    o0 = "CharArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 30; continue;
                case 23:
                    classLoader = char[].class;
                    return classLoader;
                case 24:
                    o0 = "ShortArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 30; continue;
                case 26:
                    classLoader = short[].class;
                    return classLoader;
                case 27:
                    o0 = "BooleanArray";
                    i0 = ((api.java.lang.String) className).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    classLoader = boolean[].class;
                    return classLoader;
                case 30:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    if (arrayDimensions <= 0) { block = 35; continue; }
                case 31:
                    i1 = 0;
                    o1 = null;
                case 32:
                    if (i1 >= arrayDimensions) { block = 34; continue; }
                case 33:
                    o2 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i1 = i1 + 1;
                    block = 32; continue;
                case 34:
                    o1 = "L";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 35:
                    i1 = ((api.java.lang.CharSequence) packageName).length();
                    if (i1 <= 0) { block = 37; continue; }
                case 36:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(packageName);
                    iA1 = 46;
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    packageName = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(packageName);
                case 37:
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 46;
                    i3 = 36;
                    i4 = 0;
                    o4 = null;
                    o1 = className;
                    packageName = api.V7.o.D(o1, i2, i3, i4, i5, o6);
                    ((api.java.lang.StringBuilder) o0).append(packageName);
                    if (arrayDimensions <= 0) { block = 39; continue; }
                case 38:
                    packageName = ";";
                    ((api.java.lang.StringBuilder) o0).append(packageName);
                case 39:
                    packageName = ((api.java.lang.StringBuilder) o0).$toString();
                    className = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(packageName, className);
                    classLoader = api.W6.ReflectJavaClassFinder$e.a(classLoader, packageName);
                    return classLoader;
            }
        }
    }

    /** p(Ljava/lang/ClassLoader;Lq7/b;I)Ljava/lang/Class; */
    public static Object p(Object classLoader, Object kotlinClassId, int arrayDimensions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Q6.JavaToKotlinClassMap.a;
                    o1 = ((api.q7.ClassId) kotlinClassId).b();
                    o1 = ((api.q7.FqName) o1).j();
                    o2 = "toUnsafe(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.Q6.JavaToKotlinClassMap) o0).n(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    kotlinClassId = o0;
                case 3:
                    o0 = ((api.q7.ClassId) kotlinClassId).h();
                    o0 = ((api.q7.FqName) o0).b();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    kotlinClassId = ((api.q7.ClassId) kotlinClassId).i();
                    kotlinClassId = ((api.q7.FqName) kotlinClassId).b();
                    api.kotlin.jvm.internal.Intrinsics.e(kotlinClassId, o1);
                    classLoader = api.L6.N.o(classLoader, o0, kotlinClassId, arrayDimensions);
                    return classLoader;
            }
        }
    }

    /** q(Ljava/lang/ClassLoader;Lq7/b;IILjava/lang/Object;)Ljava/lang/Class; */
    public static Object q(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = api.L6.N.p(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** r(LS6/c;)Ljava/lang/annotation/Annotation; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y7.DescriptorUtils.i(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.L6.N.s(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.java.lang.Class ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    arg1 = ((api.S6.AnnotationDescriptor) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.q7.Name.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.w7.g.class);
                    o5 = ((api.java.lang.Class) o0).getClassLoader();
                    o6 = "getClassLoader(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o3 = api.L6.N.u(o3, o5);
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    o4 = ((api.q7.Name) o4).e();
                    o3 = api.m6.Tuples$t.a(o4, o3);
                    block = 13; continue;
                case 12:
                    o3 = o1;
                case 13:
                    if (o3 == null) { block = 9; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 15:
                    arg1 = api.n6.L.s(o2);
                    i2 = 4;
                    arg1 = api.M6.AnnotationConstructorCaller$c.e(o0, arg1, o1, i2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.annotation.Annotation.class);
                    return arg1;
            }
        }
    }

    /** s(LR6/e;)Ljava/lang/Class; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    o1 = "getSource(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.j7.KotlinJvmBinarySourceElement ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.j7.KotlinJvmBinarySourceElement.class);
                    arg1 = ((api.j7.KotlinJvmBinarySourceElement) o0).d();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.W6.ReflectKotlinClass$f.class);
                    arg1 = ((api.W6.ReflectKotlinClass$f) arg1).d();
                    block = 7; continue;
                case 2:
                    i1 = (o0 instanceof api.W6.RuntimeSourceElementFactory$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.W6.RuntimeSourceElementFactory$a.class);
                    arg1 = ((api.W6.RuntimeSourceElementFactory$a) o0).d();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.X6.ReflectJavaClass$l.class);
                    arg1 = ((api.X6.ReflectJavaClass$l) arg1).S();
                    block = 7; continue;
                case 4:
                    o0 = api.y7.DescriptorUtils.k(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.X6.d.e(arg1);
                    i1 = 0;
                    o1 = null;
                    arg1 = api.L6.N.p(arg1, o0, i1);
                case 7:
                    return arg1;
            }
        }
    }

    /** t(LR6/u;)LI6/r; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.R6.DescriptorVisibilities.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I6.KVisibility.PUBLIC;
                    block = 11; continue;
                case 2:
                    o0 = api.R6.DescriptorVisibilities.c;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I6.KVisibility.PROTECTED;
                    block = 11; continue;
                case 4:
                    o0 = api.R6.DescriptorVisibilities.d;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.I6.KVisibility.INTERNAL;
                    block = 11; continue;
                case 6:
                    o0 = api.R6.DescriptorVisibilities.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = api.R6.DescriptorVisibilities.b;
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.I6.KVisibility.PRIVATE;
                    block = 11; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                case 11:
                    return arg1;
            }
        }
    }

    /** u(Lw7/g;Ljava/lang/ClassLoader;)Ljava/lang/Object; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.w7.a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.a.class);
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
                    arg1 = api.L6.N.r(arg1);
                    block = 23; continue;
                case 2:
                    i0 = (arg1 instanceof api.w7.b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.b.class);
                    arg1 = api.L6.N.a(arg1, arg2);
                    block = 23; continue;
                case 4:
                    i0 = (arg1 instanceof api.w7.j ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.j.class);
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.m6.Tuples$n.class);
                    o0 = ((api.m6.Tuples$n) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.q7.ClassId.class);
                    arg1 = ((api.m6.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.q7.Name.class);
                    i2 = 0;
                    o2 = null;
                    i3 = 4;
                    arg2 = api.L6.N.q(arg2, o0, i2, i3, o1);
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.q7.Name) arg1).e();
                    arg1 = api.L6.Util.a(arg2, arg1);
                    block = 23; continue;
                case 7:
                    arg1 = o1;
                    block = 23; continue;
                case 8:
                    i0 = (arg1 instanceof api.w7.q ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.q.class);
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.w7.q$b.class);
                    i0 = (arg1 instanceof api.w7.q$b$b ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.q$b$b.class);
                    o0 = ((api.w7.q$b$b) arg1).b();
                    iA0 = ((api.w7.q$b$b) arg1).a();
                    arg1 = api.L6.N.p(arg2, o0, iA0);
                    block = 23; continue;
                case 11:
                    iA1 = (arg1 instanceof api.w7.q$b$a ? 1 : 0);
                    if (iA1 == 0) { block = 17; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.q$b$a.class);
                    arg1 = ((api.w7.q$b$a) arg1).a();
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    iA1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 15; continue;
                case 14:
                    arg1 = o1;
                case 15:
                    if (arg1 == null) { block = 7; continue; }
                case 16:
                    arg1 = api.L6.N.s(arg1);
                    block = 23; continue;
                case 17:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    iA1 = (arg1 instanceof api.w7.k ? 1 : 0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    iA1 = (arg1 instanceof api.w7.s ? 1 : 0);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    block = 7; continue;
                case 22:
                    arg1 = ((api.w7.g) arg1).b();
                case 23:
                    return arg1;
            }
        }
    }

    /** v(Ljava/util/List;)Ljava/util/List; */
    public static Object v(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation.class);
                    o1 = api.A6.JvmClassMapping.a(o1);
                    o1 = api.A6.JvmClassMapping.b(o1);
                    o1 = ((api.java.lang.Class) o1).getSimpleName();
                    o2 = "Container";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation.class);
                    o3 = api.A6.JvmClassMapping.a(o1);
                    o3 = api.A6.JvmClassMapping.b(o3);
                    o4 = ((api.java.lang.Class) o3).getSimpleName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o2);
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o4 = api.kotlin.jvm.internal.RepeatableContainer.class;
                    o4 = ((api.java.lang.Class) o3).getAnnotation(o4);
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    o4 = "value";
                    i5 = 0;
                    o5 = null;
                    o3 = ((api.java.lang.Class) o3).getDeclaredMethod(o4, o5);
                    o1 = ((api.java.lang.reflect.Method) o3).invoke(o1, o5);
                    o3 = "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation[].class);
                    o1 = api.n6.i.f(o1);
                    block = 12; continue;
                case 11:
                    o1 = api.n6.q.e(o1);
                case 12:
                    api.n6.q.C(o0, o1);
                    block = 7; continue;
                case 13:
                    arg1 = o0;
                case 14:
                    return arg1;
            }
        }
    }
}
