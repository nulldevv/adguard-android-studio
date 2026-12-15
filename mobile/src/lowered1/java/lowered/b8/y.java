package lowered.b8;

/** methodSignatureMapping.kt (b8.y) */
public final class y {

    /** a(Ljava/lang/StringBuilder;LA8/G;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        arg2 = api.b8.y.g(arg2);
        ((api.java.lang.StringBuilder) arg1).append$2(arg2);
        return;
    }

    /** b(LJ7/y;ZZ)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    if (arg3 == 0) { block = 5; continue; }
                case 1:
                    arg3 = (arg1 instanceof api.J7.ConstructorDescriptor ? 1 : 0);
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    oA2 = "<init>";
                    block = 4; continue;
                case 3:
                    oA2 = ((api.J7.Named) arg1).getName();
                    oA2 = ((api.i8.Name) oA2).d();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o1);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                case 5:
                    oA2 = "(";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.J7.CallableDescriptor) arg1).e0();
                    o1 = "getType(...)";
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.J7.ValueDescriptor) oA2).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o1);
                    api.b8.y.a(o0, oA2);
                case 7:
                    oA2 = ((api.J7.CallableDescriptor) arg1).i();
                    oA2 = ((api.java.util.List) oA2).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) oA2).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ValueParameterDescriptor.class);
                    o2 = ((api.J7.ValueDescriptor) o2).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    api.b8.y.a(o0, o2);
                    block = 8; continue;
                case 10:
                    oA2 = ")";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    if (arg2 == 0) { block = 14; continue; }
                case 11:
                    arg2 = api.b8.g.c(arg1);
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = "V";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    block = 14; continue;
                case 13:
                    arg1 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    api.b8.y.a(o0, arg1);
                case 14:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA1);
                    return arg1;
            }
        }
    }

    /** c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    i0 = 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg1 = api.b8.y.b(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** d(LJ7/a;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.b8.SignatureBuildingComponents.a;
                    i1 = api.m8.DescriptorUtils.E(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o1 = ((api.J7.DeclarationDescriptorNonRoot) arg1).b();
                    i3 = (o1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    o3 = ((api.J7.Named) o1).getName();
                    i3 = ((api.i8.Name) o3).k();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    arg1 = ((api.J7.CallableDescriptor) arg1).a();
                    i3 = (arg1 instanceof api.J7.SimpleFunctionDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.SimpleFunctionDescriptor.class);
                    block = 12; continue;
                case 11:
                    arg1 = o2;
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    return o2;
                case 14:
                    i3 = 3;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.b8.y.c(arg1, i4, i4, i3, o2);
                    arg1 = api.b8.x.a(o0, o1, arg1);
                    return arg1;
            }
        }
    }

    /** e(LJ7/a;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "f";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.FunctionDescriptor.class);
                    o2 = ((api.J7.Named) o0).getName();
                    o2 = ((api.i8.Name) o2).d();
                    o3 = "remove";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 19; continue; }
                case 3:
                    o2 = ((api.J7.CallableDescriptor) o0).i();
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 1;
                    if (i2 != i3) { block = 19; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.CallableMemberDescriptor.class);
                    iA0 = api.S7.H.h(arg1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    arg1 = ((api.J7.FunctionDescriptor) o0).a();
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    o2 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    arg1 = api.f7.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ValueParameterDescriptor.class);
                    arg1 = ((api.J7.ValueDescriptor) arg1).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    arg1 = api.b8.y.g(arg1);
                    i5 = (arg1 instanceof api.b8.o$d ? 1 : 0);
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.b8.o$d.class);
                    block = 9; continue;
                case 8:
                    arg1 = o6;
                case 9:
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o6 = ((api.b8.o$d) arg1).i();
                case 11:
                    arg1 = api.r8.JvmPrimitiveType.INT;
                    if (o6 == arg1) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    arg1 = api.S7.f.k(o0);
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    return i1;
                case 15:
                    o0 = ((api.J7.FunctionDescriptor) arg1).a();
                    o0 = ((api.J7.CallableDescriptor) o0).i();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = api.f7.q.M0(o0);
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    o0 = ((api.J7.ValueDescriptor) o0).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o0 = api.b8.y.g(o0);
                    arg1 = ((api.J7.FunctionDescriptor) arg1).b();
                    o2 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    o2 = api.G7.StandardNames$a.d0;
                    o2 = ((api.i8.FqName) o2).j();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o2);
                    if (iA0 == 0) { block = 19; continue; }
                case 16:
                    iA0 = (o0 instanceof api.b8.o$c ? 1 : 0);
                    if (iA0 == 0) { block = 19; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.b8.o$c.class);
                    arg1 = ((api.b8.o$c) o0).i();
                    o0 = "java/lang/Object";
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA0 == 0) { block = 19; continue; }
                case 18:
                    i1 = i3;
                case 19:
                    return i1;
            }
        }
    }

    /** f(LJ7/e;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.I7.JavaToKotlinClassMap.a;
                    o1 = api.q8.DescriptorUtils.l(arg1);
                    o1 = ((api.i8.FqName) o1).j();
                    o2 = "toUnsafe(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.I7.JavaToKotlinClassMap) o0).n(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.r8.JvmClassName.b(o0);
                    arg1 = ((api.r8.JvmClassName) arg1).f();
                    o0 = "getInternalName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.b8.g.b(arg1, o1, i0, o1);
                    return arg1;
            }
        }
    }

    /** g(LA8/G;)Lb8/o; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = api.b8.q.a;
        o3 = api.b8.TypeMappingMode.o;
        o4 = api.b8.C.a;
        i7 = 32;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg1;
        arg1 = api.b8.g.e(o1, o2, o3, o4, o5, o6, i7, o8);
        arg1 = bridge.Runtime.cast(arg1, api.b8.o.class);
        return arg1;
    }
}
