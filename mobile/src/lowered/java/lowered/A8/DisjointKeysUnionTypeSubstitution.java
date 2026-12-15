package lowered.A8;

/** DisjointKeysUnionTypeSubstitution.kt (A8.u) */
public final class DisjointKeysUnionTypeSubstitution {
    /** LA8/u$a; */
    public static Object e;
    /** LA8/o0; */
    public Object c;
    /** LA8/o0; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A8.DisjointKeysUnionTypeSubstitution$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A8.DisjointKeysUnionTypeSubstitution$a) o0).$init(o1);
        api.A8.DisjointKeysUnionTypeSubstitution.e = o0;
        return;
    }

    /** <init>(LA8/o0;LA8/o0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.A8.TypeSubstitution$o0) self).$init();
        ((api.A8.DisjointKeysUnionTypeSubstitution) self).c = arg1;
        ((api.A8.DisjointKeysUnionTypeSubstitution) self).d = arg2;
        return;
    }

    /** <init>(LA8/o0;LA8/o0;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.A8.DisjointKeysUnionTypeSubstitution) self).$init(arg1, arg2);
        return;
    }

    /** i(LA8/o0;LA8/o0;)LA8/o0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.A8.DisjointKeysUnionTypeSubstitution.e;
        arg1 = ((api.A8.DisjointKeysUnionTypeSubstitution$a) o0).a(arg1, arg2);
        return arg1;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).c;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).a();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).d;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).c;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).b();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).d;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).b();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** d(LK7/g;)LK7/g; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).d;
        o1 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).c;
        arg1 = ((api.A8.TypeSubstitution$o0) o1).d(arg1);
        arg1 = ((api.A8.TypeSubstitution$o0) o0).d(arg1);
        return arg1;
    }

    /** e(LA8/G;)LA8/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).c;
                    o0 = ((api.A8.TypeSubstitution$o0) o0).e(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).d;
                    o0 = ((api.A8.TypeSubstitution$o0) o0).e(arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** g(LA8/G;LA8/x0;)LA8/G; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "topLevelType";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "position";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).d;
        o1 = ((api.A8.DisjointKeysUnionTypeSubstitution) self).c;
        arg1 = ((api.A8.TypeSubstitution$o0) o1).g(arg1, arg2);
        arg1 = ((api.A8.TypeSubstitution$o0) o0).g(arg1, arg2);
        return arg1;
    }
}
