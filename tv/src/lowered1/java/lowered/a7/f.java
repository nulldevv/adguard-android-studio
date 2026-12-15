package lowered.a7;

/** specialBuiltinMembers.kt (a7.f) */
public final class f {
    /** La7/f; */
    public static Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.a7.f.$allocate();
        ((api.a7.f) o0).$init();
        api.a7.f.o = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.a7.SpecialGenericSignatures) self).$init();
        return;
    }

    /** i(La7/f;LR6/b;)Z */
    public static int i(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.a7.f) arg1).j(arg2);
        return iA0;
    }

    /** k(LR6/y;)LR6/y; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.f.o;
                    o1 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i0 = ((api.a7.f) o0).l(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.a7.f$a.e;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.y7.DescriptorUtils.f(arg1, i3, o0, i2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.FunctionDescriptor.class);
                    return arg1;
            }
        }
    }

    /** m(LR6/b;)La7/I$b; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.SpecialGenericSignatures.a;
                    o1 = ((api.a7.SpecialGenericSignatures$a) o0).d();
                    o2 = ((api.R6.Named) arg1).getName();
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o1 = api.a7.f$b.e;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    arg1 = api.y7.DescriptorUtils.f(arg1, i4, o1, i3, o2);
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    arg1 = api.j7.y.d(arg1);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.a7.SpecialGenericSignatures$a) o0).l(arg1);
                    return arg1;
                case 6:
                    return o2;
            }
        }
    }

    /** j(LR6/b;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.a7.SpecialGenericSignatures.a;
        o0 = ((api.a7.SpecialGenericSignatures$a) o0).e();
        arg1 = api.j7.y.d(arg1);
        iA1 = api.n6.q.b0(o0, arg1);
        return iA1;
    }

    /** l(Lq7/f;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.a7.SpecialGenericSignatures.a;
        o0 = ((api.a7.SpecialGenericSignatures$a) o0).d();
        iA1 = ((api.java.util.Set) o0).contains(arg1);
        return iA1;
    }
}
