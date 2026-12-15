package lowered.l8;

/** ClassifierNamePolicy.kt (l8.b$b) */
public final class ClassifierNamePolicy$b {
    /** Ll8/b$b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.l8.ClassifierNamePolicy$b.$allocate();
        ((api.l8.ClassifierNamePolicy$b) o0).$init();
        api.l8.ClassifierNamePolicy$b.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LJ7/h;Ll8/c;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classifier";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeParameterDescriptor.class);
                    arg1 = ((api.J7.Named) arg1).getName();
                    o0 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.l8.c) arg2).v(arg1, i0);
                    return arg1;
                case 2:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                case 3:
                    o0 = ((api.J7.Named) arg1).getName();
                    ((api.java.util.ArrayList) arg2).add(o0);
                    arg1 = ((api.J7.DeclarationDescriptor) arg1).b();
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 4:
                    arg1 = api.f7.q.T(arg2);
                    arg1 = api.l8.RenderingUtils.c(arg1);
                    return arg1;
            }
        }
    }
}
