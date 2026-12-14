package lowered.I7;

/** I7.e */
public final class e {
    /** LI7/e$b; */
    public static Object d;
    /** [LA7/k; */
    public static Object[] e;
    /** Li8/c; */
    public static Object f;
    /** Li8/f; */
    public static Object g;
    /** Li8/b; */
    public static Object h;
    /** LJ7/H; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    /** Lz8/i; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.I7.e.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = "cloneable";
        o3 = "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        i1 = 1;
        o1 = new api.A7.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.I7.e.e = o1;
        o0 = api.I7.e$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I7.e$b) o0).$init(o1);
        api.I7.e.d = o0;
        o0 = api.G7.k.y;
        api.I7.e.f = o0;
        o0 = api.G7.k$a.d;
        o1 = ((api.i8.d) o0).i();
        o2 = "shortName(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        api.I7.e.g = o1;
        o0 = ((api.i8.d) o0).l();
        o0 = api.i8.b.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        api.I7.e.h = o0;
        return;
    }

    /** <init>(Lz8/n;LJ7/H;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "moduleDescriptor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "computeContainingDeclaration";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I7.e) self).a = arg2;
        ((api.I7.e) self).b = arg3;
        arg2 = api.I7.e$c.$allocate();
        ((api.I7.e$c) arg2).$init(self, arg1);
        arg1 = ((api.z8.n) arg1).f(arg2);
        ((api.I7.e) self).c = arg1;
        return;
    }

    /** <init>(Lz8/n;LJ7/H;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.I7.e$a.e;
                case 2:
                    ((api.I7.e) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** d()Li8/b; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.I7.e.h;
        return o0;
    }

    /** e()Li8/f; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.I7.e.g;
        return o0;
    }

    /** f(LI7/e;)Lkotlin/jvm/functions/Function1; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I7.e) arg1).b;
        return arg1;
    }

    /** g()Li8/c; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.I7.e.f;
        return o0;
    }

    /** h(LI7/e;)LJ7/H; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I7.e) arg1).a;
        return arg1;
    }

    /** a(Li8/c;)Ljava/util/Collection; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageFqName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.I7.e.f;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.e) self).i();
                    arg1 = api.f7.V.c(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.f7.V.d();
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Li8/c;Li8/f;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "packageFqName";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.I7.e.g;
                    iA2 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    arg2 = api.I7.e.f;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** c(Li8/b;)LJ7/e; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.I7.e.h;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.e) self).i();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** i()LM7/h; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.I7.e) self).c;
        o1 = api.I7.e.e;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.M7.h.class);
        return o0;
    }
}
