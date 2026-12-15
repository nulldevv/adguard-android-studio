package lowered.P7;

/** modifierChecks.kt (P7.p$b) */
public final class p$b {
    /** LP7/p$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P7.p$b.$allocate();
        ((api.P7.p$b) o0).$init();
        api.P7.p$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** b(LR6/m;)Z */
    public static int b(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    iA0 = api.O6.KotlinBuiltIns.a0(arg1);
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

    /** a(LR6/y;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$$receiver";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.P7.p.a;
                    o0 = ((api.R6.FunctionDescriptor) arg1).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = api.P7.p$b.b(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.R6.FunctionDescriptor) arg1).e();
                    o2 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.FunctionDescriptor.class);
                    o2 = ((api.R6.FunctionDescriptor) o2).b();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
                    i2 = api.P7.p$b.b(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    i0 = api.R6.s.c(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                    block = 11; continue;
                case 10:
                    i0 = 1;
                case 11:
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "must override \'\'equals()\'\' in Any";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.R6.FunctionDescriptor) arg1).b();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o1);
                    i1 = api.u7.h.g(o2);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.t7.c.i;
                    arg1 = ((api.R6.FunctionDescriptor) arg1).b();
                    o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                    o2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    arg1 = api.N7.TypeUtils.y(arg1);
                    arg1 = ((api.t7.c) o1).w(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " or define \'\'equals(other: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "): Boolean\'\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 14:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    block = 16; continue;
                case 15:
                    iA1 = 0;
                    arg1 = null;
                case 16:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R6.FunctionDescriptor.class);
        arg1 = ((api.P7.p$b) self).a(arg1);
        return arg1;
    }
}
