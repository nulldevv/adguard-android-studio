package lowered.t7;

/** ClassifierNamePolicy.kt (t7.b$b) */
public final class ClassifierNamePolicy$b {
    /** Lt7/b$b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.t7.ClassifierNamePolicy$b.$allocate();
        ((api.t7.ClassifierNamePolicy$b) o0).$init();
        api.t7.ClassifierNamePolicy$b.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/h;Lt7/c;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classifier";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg1 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeParameterDescriptor.class);
                    arg1 = ((api.R6.Named) arg1).getName();
                    o0 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.t7.c) arg2).v(arg1, i0);
                    return arg1;
                case 2:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 3:
                    o0 = ((api.R6.Named) arg1).getName();
                    ((api.java.util.ArrayList) arg2).add(o0);
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 4:
                    arg1 = api.n6.q.T(arg2);
                    arg1 = api.t7.RenderingUtils.c(arg1);
                    return arg1;
            }
        }
    }
}
