package lowered.w7;

/** constantValues.kt (w7.q) */
public final class q {
    /** Lw7/q$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w7.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w7.q$a) o0).$init(o1);
        api.w7.q.b = o0;
        return;
    }

    /** <init>(Lq7/b;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.w7.ClassLiteralValue.$allocate();
        ((api.w7.ClassLiteralValue) o0).$init(arg1, arg2);
        ((api.w7.q) self).$init(o0);
        return;
    }

    /** <init>(Lw7/f;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.w7.q$b$b.$allocate();
        ((api.w7.q$b$b) o0).$init(arg1);
        ((api.w7.q) self).$init$2(o0);
        return;
    }

    /** <init>(Lw7/q$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.w7.g) self).$init(arg1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.I7.TypeAttributes$d0.i;
        o0 = ((api.I7.TypeAttributes$a) o0).i();
        o1 = ((api.R6.ModuleDescriptor) arg1).n();
        o1 = ((api.O6.KotlinBuiltIns) o1).E();
        o2 = "getKClass(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o2 = api.I7.TypeProjectionImpl.$allocate();
        arg1 = ((api.w7.q) self).c(arg1);
        ((api.I7.TypeProjectionImpl) o2).$init(arg1);
        arg1 = api.n6.q.e(o2);
        arg1 = api.I7.KotlinTypeFactory$H.g(o0, o1, arg1);
        return arg1;
    }

    /** c(LR6/H;)LI7/G; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.w7.g) self).b();
                    o0 = bridge.Runtime.cast(o0, api.w7.q$b.class);
                    i1 = (o0 instanceof api.w7.q$b$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.w7.g) self).b();
                    arg1 = bridge.Runtime.cast(arg1, api.w7.q$b$a.class);
                    arg1 = ((api.w7.q$b$a) arg1).a();
                    return arg1;
                case 2:
                    i0 = (o0 instanceof api.w7.q$b$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.w7.g) self).b();
                    o0 = bridge.Runtime.cast(o0, api.w7.q$b$b.class);
                    o0 = ((api.w7.q$b$b) o0).c();
                    o1 = ((api.w7.ClassLiteralValue) o0).a();
                    i0 = ((api.w7.ClassLiteralValue) o0).b();
                    o2 = api.R6.x.a(arg1, o1);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.K7.ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
                    o1 = ((api.q7.ClassId) o1).$toString();
                    o2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = api.java.lang.String.valueOf$2(i0);
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o0};
                    arg1 = api.K7.ErrorUtils.d(arg1, o0);
                    return arg1;
                case 5:
                    o1 = ((api.R6.ClassDescriptor) o2).r();
                    o2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = api.N7.TypeUtils.y(o1);
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i0) { block = 8; continue; }
                case 7:
                    o3 = ((api.R6.ModuleDescriptor) arg1).n();
                    o4 = api.I7.Variance.INVARIANT;
                    o1 = ((api.O6.KotlinBuiltIns) o3).l(o4, o1);
                    o3 = "getArrayType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    return o1;
                case 9:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
