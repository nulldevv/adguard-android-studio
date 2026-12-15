package lowered.z7;

/** inlineClassManglingRules.kt (z7.b) */
public final class b {

    /** a(LR6/e;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = api.y7.DescriptorUtils.l(arg1);
        o0 = api.O6.StandardNames.u;
        iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
        return iA0;
    }

    /** b(LI7/G;Z)Z */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i0 = (arg1 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeParameterDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    arg2 = api.u7.h.d(arg1);
                    if (arg2 != 0) { block = 9; continue; }
                case 7:
                    arg1 = api.N7.TypeUtils.j(arg1);
                    iA0 = api.z7.b.e(arg1);
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 1;
                case 9:
                    return i0;
            }
        }
    }

    /** c(LI7/G;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i2 = api.u7.h.b(o0);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i0 = api.z7.b.d(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = api.u7.h.i(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** d(LR6/m;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.u7.h.g(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    iA0 = api.z7.b.a(arg1);
                    if (iA0 != 0) { block = 3; continue; }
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

    /** e(LI7/G;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.z7.b.c(arg1);
                    i1 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.z7.b.b(arg1, i1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** f(LR6/b;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.ClassConstructorDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassConstructorDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o1 = ((api.R6.MemberDescriptor) arg1).getVisibility();
                    i1 = api.R6.DescriptorVisibilities.g(o1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = ((api.R6.ConstructorDescriptor) arg1).y();
                    o2 = "getConstructedClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i1 = api.u7.h.g(o1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    o1 = ((api.R6.ConstructorDescriptor) arg1).y();
                    i1 = api.u7.DescriptorUtils.G(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    arg1 = ((api.R6.CallableDescriptor) arg1).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    i1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 18; continue;
                case 14:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.ValueParameterDescriptor.class);
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i1 = api.z7.b.e(o1);
                    if (i1 == 0) { block = 15; continue; }
                case 17:
                    i0 = 1;
                case 18:
                    return i0;
            }
        }
    }
}
