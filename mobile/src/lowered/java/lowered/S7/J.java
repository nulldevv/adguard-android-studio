package lowered.S7;

/** utils.kt (S7.J) */
public final class J {

    /** a(LV7/g;LZ7/C;)LK7/c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "wildcardType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.Z7.C) arg2).D();
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = api.V7.LazyJavaAnnotations$d.$allocate();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.V7.LazyJavaAnnotations$d) o1).$init(o2, o3, i4, i5, o6);
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 8; continue; }
                case 3:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.K7.AnnotationDescriptor.class);
                    o1 = api.S7.JavaNullabilityAnnotationSettings$v.f();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 >= i2) { block = 2; continue; }
                case 5:
                    o4 = ((Object[]) o1)[i3];
                    o5 = ((api.K7.AnnotationDescriptor) o0).d();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o5, o4);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 8:
                    iA1 = 0;
                    arg2 = null;
                case 9:
                    arg2 = bridge.Runtime.cast(arg2, api.K7.AnnotationDescriptor.class);
                    return arg2;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Nullability annotations on unbounded wildcards aren\'t supported";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LJ7/b;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "memberDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.U7.JavaMethodDescriptor.O;
                    arg1 = ((api.J7.CallableDescriptor) arg1).v(o0);
                    o0 = api.java.lang.Boolean.TRUE;
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** c(LS7/x;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "javaTypeEnhancementState";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.S7.JavaTypeEnhancementState) arg1).c();
                    o0 = api.S7.JavaNullabilityAnnotationSettings$v.e();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    o0 = api.S7.ReportLevel.STRICT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** d(LJ7/o0;)LJ7/u; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.S7.JavaDescriptorVisibilities.g(arg1);
        o0 = "toDescriptorVisibility(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }
}
