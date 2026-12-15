package lowered.P7;

/** modifierChecks.kt (P7.m) */
public final class m {
    /** LP7/m; */
    public static Object a;
    public static String b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P7.m.$allocate();
        ((api.P7.m) o0).$init();
        api.P7.m.a = o0;
        o0 = "should not have varargs or parameters with default values";
        api.P7.m.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/y;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.R6.CallableDescriptor) arg1).i();
                    o0 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.ValueParameterDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i2 = api.y7.DescriptorUtils.c(o0);
                    if (i2 != 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.R6.ValueParameterDescriptor) o0).g0();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    return i1;
            }
        }
    }

    /** b(LR6/y;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.P7.f$a.a(self, arg1);
        return arg1;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P7.m.b;
        return o0;
    }
}
