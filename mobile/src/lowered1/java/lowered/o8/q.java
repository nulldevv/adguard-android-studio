package lowered.o8;

/** constantValues.kt (o8.q) */
public final class q {
    /** Lo8/q$a; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o8.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o8.q$a) o0).$init(o1);
        api.o8.q.b = o0;
        return;
    }

    /** <init>(Li8/b;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.o8.ClassLiteralValue.$allocate();
        ((api.o8.ClassLiteralValue) o0).$init(arg1, arg2);
        ((api.o8.q) self).$init(o0);
        return;
    }

    /** <init>(Lo8/f;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.o8.q$b$b.$allocate();
        ((api.o8.q$b$b) o0).$init(arg1);
        ((api.o8.q) self).$init$2(o0);
        return;
    }

    /** <init>(Lo8/q$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.o8.g) self).$init(arg1);
        return;
    }

    /** a(LJ7/H;)LA8/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.A8.TypeAttributes$d0.i;
        o0 = ((api.A8.TypeAttributes$a) o0).i();
        o1 = ((api.J7.ModuleDescriptor) arg1).o();
        o1 = ((api.G7.KotlinBuiltIns) o1).E();
        o2 = "getKClass(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.A8.TypeProjectionImpl.$allocate();
        arg1 = ((api.o8.q) self).c(arg1);
        ((api.A8.TypeProjectionImpl) o2).$init(arg1);
        arg1 = api.f7.q.e(o2);
        arg1 = api.A8.KotlinTypeFactory$H.g(o0, o1, arg1);
        return arg1;
    }

    /** c(LJ7/H;)LA8/G; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.o8.g) self).b();
                    o0 = bridge.Runtime.cast(o0, api.o8.q$b.class);
                    i1 = (o0 instanceof api.o8.q$b$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.o8.g) self).b();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q$b$a.class);
                    arg1 = ((api.o8.q$b$a) arg1).a();
                    return arg1;
                case 2:
                    i0 = (o0 instanceof api.o8.q$b$b ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.o8.g) self).b();
                    o0 = bridge.Runtime.cast(o0, api.o8.q$b$b.class);
                    o0 = ((api.o8.q$b$b) o0).c();
                    o1 = ((api.o8.ClassLiteralValue) o0).a();
                    i0 = ((api.o8.ClassLiteralValue) o0).b();
                    o2 = api.J7.x.a(arg1, o1);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.C8.ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
                    o1 = ((api.i8.ClassId) o1).$toString();
                    o2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = api.java.lang.String.valueOf(i0);
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o0};
                    arg1 = api.C8.ErrorUtils.d(arg1, o0);
                    return arg1;
                case 5:
                    o1 = ((api.J7.ClassDescriptor) o2).r();
                    o2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.F8.TypeUtils.y(o1);
                    i2 = 0;
                    o2 = null;
                case 6:
                    if (i2 >= i0) { block = 8; continue; }
                case 7:
                    o3 = ((api.J7.ModuleDescriptor) arg1).o();
                    o4 = api.A8.Variance.INVARIANT;
                    o1 = ((api.G7.KotlinBuiltIns) o3).l(o4, o1);
                    o3 = "getArrayType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    i2 = i2 + 1;
                    block = 6; continue;
                case 8:
                    return o1;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
