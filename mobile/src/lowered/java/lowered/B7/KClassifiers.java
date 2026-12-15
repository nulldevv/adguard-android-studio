package lowered.B7;

/** KClassifiers.kt (B7.e) */
public final class KClassifiers {

    /** a(LA8/d0;LA8/h0;Ljava/util/List;Z)LA8/O; */
    public static Object a(Object attributes, Object typeConstructor, Object arguments, int nullable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeConstructor) typeConstructor).getParameters();
                    o1 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o4 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arguments, i1);
                    ((api.java.util.ArrayList) o4).$init(i1);
                    arguments = ((api.java.lang.Iterable) arguments).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arguments).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arguments).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.A7.KTypeProjection.class);
                    o5 = ((api.A7.KTypeProjection) o2).c();
                    o5 = bridge.Runtime.cast(o5, api.D7.KTypeImpl.class);
                    if (o5 == null) { block = 6; continue; }
                case 5:
                    o5 = ((api.D7.KTypeImpl) o5).n();
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    o2 = ((api.A7.KTypeProjection) o2).d();
                    i6 = -1;
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    i2 = i6;
                    block = 10; continue;
                case 9:
                    o7 = api.B7.KClassifiers$a.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o7)[i2];
                case 10:
                    if (i2 == i6) { block = 18; continue; }
                case 11:
                    i1 = 1;
                    if (i2 == i1) { block = 17; continue; }
                case 12:
                    i1 = 2;
                    if (i2 == i1) { block = 16; continue; }
                case 13:
                    i1 = 3;
                    if (i2 != i1) { block = 15; continue; }
                case 14:
                    o1 = api.A8.TypeProjectionImpl.$allocate();
                    o2 = api.A8.Variance.OUT_VARIANCE;
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    ((api.A8.TypeProjectionImpl) o1).$init(o2, o5);
                    block = 19; continue;
                case 15:
                    attributes = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) attributes).$init();
                    throw (Throwable) attributes;
                case 16:
                    o1 = api.A8.TypeProjectionImpl.$allocate();
                    o2 = api.A8.Variance.IN_VARIANCE;
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    ((api.A8.TypeProjectionImpl) o1).$init(o2, o5);
                    block = 19; continue;
                case 17:
                    o1 = api.A8.TypeProjectionImpl.$allocate();
                    o2 = api.A8.Variance.INVARIANT;
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    ((api.A8.TypeProjectionImpl) o1).$init(o2, o5);
                    block = 19; continue;
                case 18:
                    o2 = api.A8.StarProjectionImpl$V.$allocate();
                    o1 = ((api.java.util.List) o0).get(i1);
                    o5 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeParameterDescriptor.class);
                    ((api.A8.StarProjectionImpl$V) o2).$init(o1);
                    o1 = o2;
                case 19:
                    ((api.java.util.Collection) o4).add(o1);
                    i1 = i3;
                    block = 1; continue;
                case 20:
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = attributes;
                    o3 = typeConstructor;
                    i5 = nullable;
                    attributes = api.A8.KotlinTypeFactory$H.j(o2, o3, o4, i5, o6, i7, o8);
                    return attributes;
            }
        }
    }

    /** b(LA7/d;Ljava/util/List;ZLjava/util/List;)LA7/n; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    i0 = (arg1 instanceof api.D7.KClassifierImpl ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.D7.KClassifierImpl.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 11; continue; }
                case 4:
                    o0 = ((api.D7.KClassifierImpl) o0).b();
                    if (o0 == null) { block = 11; continue; }
                case 5:
                    arg1 = ((api.J7.ClassifierDescriptor) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.A8.TypeConstructor) arg1).getParameters();
                    o2 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    i2 = ((api.java.util.List) o0).size();
                    i3 = ((api.java.util.List) arg2).size();
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    iA3 = ((api.java.util.List) arg4).isEmpty();
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    arg4 = api.A8.TypeAttributes$d0.i;
                    arg4 = ((api.A8.TypeAttributes$a) arg4).i();
                    block = 9; continue;
                case 8:
                    arg4 = api.A8.TypeAttributes$d0.i;
                    arg4 = ((api.A8.TypeAttributes$a) arg4).i();
                case 9:
                    o0 = api.D7.KTypeImpl.$allocate();
                    arg1 = api.B7.KClassifiers.a(arg4, arg1, arg2, arg3);
                    iA1 = 2;
                    ((api.D7.KTypeImpl) o0).$init(arg1, o1, iA1, o1);
                    return o0;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "Class declares ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    iA3 = ((api.java.util.List) o0).size();
                    ((api.java.lang.StringBuilder) oA2).append(iA3);
                    arg4 = " type parameters, but ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    iA1 = ((api.java.util.List) arg2).size();
                    ((api.java.lang.StringBuilder) oA2).append(iA1);
                    arg2 = " were provided.";
                    ((api.java.lang.StringBuilder) oA2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    arg2 = api.D7.KotlinReflectionInternalError.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "Cannot create type for an unsupported classifier: ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    arg4 = " (";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    iA0 = 41;
                    ((api.java.lang.StringBuilder) oA2).append$3(iA0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.D7.KotlinReflectionInternalError) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(LA7/d;Ljava/util/List;ZLjava/util/List;ILjava/lang/Object;)LA7/n; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.f7.q.m();
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA2 = null;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = api.f7.q.m();
                case 6:
                    arg1 = api.B7.KClassifiers.b(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }
}
