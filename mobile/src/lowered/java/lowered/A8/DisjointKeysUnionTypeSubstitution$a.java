package lowered.A8;

/** DisjointKeysUnionTypeSubstitution.kt (A8.u$a) */
public final class DisjointKeysUnionTypeSubstitution$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.A8.DisjointKeysUnionTypeSubstitution$a) self).$init();
        return;
    }

    /** a(LA8/o0;LA8/o0;)LA8/o0; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "first";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "second";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.A8.TypeSubstitution$o0) arg1).f();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    i0 = ((api.A8.TypeSubstitution$o0) arg2).f();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.A8.DisjointKeysUnionTypeSubstitution.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.A8.DisjointKeysUnionTypeSubstitution) o0).$init(arg1, arg2, o1);
                    return o0;
            }
        }
    }
}
