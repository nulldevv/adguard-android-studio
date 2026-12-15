package lowered.b8;

/** descriptorBasedTypeSignatureMapping.kt (b8.g) */
public final class g {

    /** a(LJ7/e;Lb8/B;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "typeMappingConfiguration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.b8.B) arg2).b(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.J7.ClassDescriptor) arg1).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.J7.Named) arg1).getName();
                    o1 = api.i8.SpecialNames.b(o1);
                    o1 = ((api.i8.Name) o1).f();
                    o2 = "getIdentifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = (o0 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.J7.PackageFragmentDescriptor.class);
                    arg1 = ((api.J7.PackageFragmentDescriptor) o0).d();
                    iA1 = ((api.i8.FqName) arg1).d();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = ((api.i8.FqName) arg1).b();
                    arg1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, arg1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 46;
                    i4 = 47;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.N8.o.D(o2, i3, i4, i5, i6, o7);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    iA0 = 47;
                    ((api.java.lang.StringBuilder) arg2).append$3(iA0);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) arg2).$toString();
                case 6:
                    return o1;
                case 7:
                    i2 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                    block = 10; continue;
                case 9:
                    i2 = 0;
                    o2 = null;
                case 10:
                    if (o2 == null) { block = 14; continue; }
                case 11:
                    arg1 = ((api.b8.B) arg2).a(o2);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    arg1 = api.b8.g.a(o2, arg2);
                case 13:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    iA0 = 36;
                    ((api.java.lang.StringBuilder) arg2).append$3(iA0);
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    return arg1;
                case 14:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected container: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = " for ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** b(LJ7/e;Lb8/B;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.b8.C.a;
                case 2:
                    arg1 = api.b8.g.a(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** c(LJ7/a;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.ConstructorDescriptor ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = api.G7.KotlinBuiltIns.C0(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i0 = api.A8.TypeUtils.l(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    iA0 = (arg1 instanceof api.J7.PropertyGetterDescriptor ? 1 : 0);
                    if (iA0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }

    /** d(LA8/G;Lb8/p;Lb8/D;Lb8/B;Lb8/m;Lt7/o;)Ljava/lang/Object; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "kotlinType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "factory";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "typeMappingConfiguration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "writeGenericType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o1 = ((api.b8.B) arg4).d(arg1);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    arg1 = api.b8.g.d(o1, o2, o3, o4, o5, o6);
                    return arg1;
                case 2:
                    i0 = api.G7.g.r(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.G7.l.a(arg1);
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    arg1 = api.b8.g.d(o1, o2, o3, o4, o5, o6);
                    return arg1;
                case 4:
                    o0 = api.B8.NewKotlinTypeChecker$q.a;
                    o1 = api.b8.E.b(o0, arg1, arg2, arg3);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    iA3 = ((api.b8.TypeMappingMode) arg3).d();
                    arg2 = api.b8.E.a(arg2, o1, iA3);
                    ((api.t7.Functions$o) arg6).invoke(arg1, arg2, arg3);
                    return arg2;
                case 6:
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    i2 = (o1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.A8.IntersectionTypeConstructor.class);
                    arg1 = ((api.A8.IntersectionTypeConstructor) o1).e();
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.A8.IntersectionTypeConstructor) o1).p();
                    arg1 = ((api.b8.B) arg4).c(arg1);
                case 9:
                    o0 = api.F8.TypeUtils.y(arg1);
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    arg1 = api.b8.g.d(o0, o1, o2, o3, o4, o5);
                    return arg1;
                case 10:
                    o1 = ((api.A8.TypeConstructor) o1).r();
                    if (o1 == null) { block = 43; continue; }
                case 11:
                    i2 = api.C8.ErrorUtils.m(o1);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    arg3 = "error/NonExistentClass";
                    arg2 = ((api.b8.p) arg2).d(arg3);
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    ((api.b8.B) arg4).f(arg1, o1);
                    return arg2;
                case 13:
                    i2 = (o1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 14:
                    i3 = api.G7.KotlinBuiltIns.c0(arg1);
                    if (i3 == 0) { block = 21; continue; }
                case 15:
                    o0 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 20; continue; }
                case 16:
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.TypeProjection.class);
                    o2 = ((api.A8.TypeProjection) arg1).getType();
                    o0 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    o0 = ((api.A8.TypeProjection) arg1).a();
                    o3 = api.A8.Variance.IN_VARIANCE;
                    if (o0 != o3) { block = 18; continue; }
                case 17:
                    arg1 = "java/lang/Object";
                    arg1 = ((api.b8.p) arg2).d(arg1);
                    block = 19; continue;
                case 18:
                    arg1 = ((api.A8.TypeProjection) arg1).a();
                    o0 = "getProjectionKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o4 = ((api.b8.TypeMappingMode) arg3).f(arg1, i1);
                    o3 = arg2;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    arg1 = api.b8.g.d(o2, o3, o4, o5, o6, o7);
                case 19:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    iA3 = 91;
                    ((api.java.lang.StringBuilder) arg3).append$3(iA3);
                    arg1 = ((api.b8.p) arg2).a(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg1 = ((api.b8.p) arg2).c(arg1);
                    return arg1;
                case 20:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "arrays must have one type argument";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 21:
                    if (i2 == 0) { block = 35; continue; }
                case 22:
                    i2 = api.m8.h.b(o1);
                    if (i2 == 0) { block = 26; continue; }
                case 23:
                    i2 = ((api.b8.TypeMappingMode) arg3).c();
                    if (i2 != 0) { block = 26; continue; }
                case 24:
                    o0 = api.A8.z.a(o0, arg1);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o4 = ((api.b8.TypeMappingMode) arg3).g();
                    o3 = arg2;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    arg1 = api.b8.g.d(o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 26:
                    iA4 = ((api.b8.TypeMappingMode) arg3).e();
                    if (iA4 == 0) { block = 29; continue; }
                case 27:
                    arg5 = o1;
                    arg5 = bridge.Runtime.cast(arg5, api.J7.ClassDescriptor.class);
                    iA4 = api.G7.KotlinBuiltIns.l0(arg5);
                    if (iA4 == 0) { block = 29; continue; }
                case 28:
                    arg2 = ((api.b8.p) arg2).f();
                    block = 34; continue;
                case 29:
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    arg5 = ((api.J7.ClassDescriptor) o1).a();
                    o0 = "getOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    arg5 = ((api.b8.B) arg4).e(arg5);
                    if (arg5 != null) { block = 33; continue; }
                case 30:
                    arg5 = ((api.J7.ClassDescriptor) o1).j();
                    o2 = api.J7.ClassKind.ENUM_ENTRY;
                    if (arg5 != o2) { block = 32; continue; }
                case 31:
                    arg5 = ((api.J7.ClassDescriptor) o1).b();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(arg5, o1);
                    o1 = arg5;
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                case 32:
                    arg5 = ((api.J7.ClassDescriptor) o1).a();
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    arg4 = api.b8.g.a(arg5, arg4);
                    arg2 = ((api.b8.p) arg2).d(arg4);
                    block = 34; continue;
                case 33:
                    arg2 = arg5;
                case 34:
                    ((api.t7.Functions$o) arg6).invoke(arg1, arg2, arg3);
                    return arg2;
                case 35:
                    i0 = (o1 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 39; continue; }
                case 36:
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeParameterDescriptor.class);
                    arg5 = api.F8.TypeUtils.j(o1);
                    iA0 = ((api.A8.KotlinType$G) arg1).K0();
                    if (iA0 == 0) { block = 38; continue; }
                case 37:
                    arg5 = api.F8.TypeUtils.w(arg5);
                case 38:
                    o0 = arg5;
                    o5 = api.K8.e.b();
                    i4 = 0;
                    o4 = null;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    arg1 = api.b8.g.d(o0, o1, o2, o3, o4, o5);
                    return arg1;
                case 39:
                    i0 = (o1 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 40:
                    i0 = ((api.b8.TypeMappingMode) arg3).b();
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeAliasDescriptor.class);
                    o2 = ((api.J7.TypeAliasDescriptor) o1).S();
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    o7 = arg6;
                    arg1 = api.b8.g.d(o2, o3, o4, o5, o6, o7);
                    return arg1;
                case 42:
                    arg2 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "Unknown type ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 43:
                    arg2 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "no descriptor for type constructor of ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(LA8/G;Lb8/p;Lb8/D;Lb8/B;Lb8/m;Lt7/o;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 32;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg6 = api.K8.e.b();
                case 2:
                    o5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    arg1 = api.b8.g.d(o0, o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }
}
