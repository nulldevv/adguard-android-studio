package lowered.U6;

/** LazyPackageViewDescriptorImpl.kt (U6.r) */
public final class LazyPackageViewDescriptorImpl {
    /** [LI6/k; */
    public static Object[] o;
    /** LU6/x; */
    public Object j;
    /** Lq7/c; */
    public Object k;
    /** LH7/i; */
    public Object l;
    /** LH7/i; */
    public Object m;
    /** LB7/h; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.U6.LazyPackageViewDescriptorImpl.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "fragments";
        o4 = "getFragments()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "empty";
        o4 = "getEmpty()Z";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.I6.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.U6.LazyPackageViewDescriptorImpl.o = o2;
        return;
    }

    /** <init>(LU6/x;Lq7/c;LH7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.S6.Annotations$g.b;
        o0 = ((api.S6.Annotations$a$g$a) o0).b();
        o1 = ((api.q7.FqName) arg2).h();
        ((api.U6.DeclarationDescriptorImpl) self).$init(o0, o1);
        ((api.U6.LazyPackageViewDescriptorImpl) self).j = arg1;
        ((api.U6.LazyPackageViewDescriptorImpl) self).k = arg2;
        arg1 = api.U6.LazyPackageViewDescriptorImpl$b.$allocate();
        ((api.U6.LazyPackageViewDescriptorImpl$b) arg1).$init(self);
        arg1 = ((api.H7.StorageManager) arg3).a(arg1);
        ((api.U6.LazyPackageViewDescriptorImpl) self).l = arg1;
        arg1 = api.U6.LazyPackageViewDescriptorImpl$a.$allocate();
        ((api.U6.LazyPackageViewDescriptorImpl$a) arg1).$init(self);
        arg1 = ((api.H7.StorageManager) arg3).a(arg1);
        ((api.U6.LazyPackageViewDescriptorImpl) self).m = arg1;
        arg1 = api.B7.LazyScopeAdapter.$allocate();
        arg2 = api.U6.LazyPackageViewDescriptorImpl$c.$allocate();
        ((api.U6.LazyPackageViewDescriptorImpl$c) arg2).$init(self);
        ((api.B7.LazyScopeAdapter) arg1).$init(arg3, arg2);
        ((api.U6.LazyPackageViewDescriptorImpl) self).n = arg1;
        return;
    }

    /** F()Ljava/util/List; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).l;
        o1 = api.U6.LazyPackageViewDescriptorImpl.o;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** G0()Z */
    public static int G0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).m;
        o1 = api.U6.LazyPackageViewDescriptorImpl.o;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** H0()LU6/x; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).j;
        return o0;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).c(self, arg2);
        return arg1;
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).y0();
        return o0;
    }

    /** d()Lq7/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.PackageViewDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageViewDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    o1 = ((api.U6.LazyPackageViewDescriptorImpl) self).d();
                    o2 = ((api.R6.PackageViewDescriptor) arg1).d();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.U6.LazyPackageViewDescriptorImpl) self).H0();
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).s0();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).H0();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.U6.LazyPackageViewDescriptorImpl) self).d();
        i1 = ((api.q7.FqName) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.LazyPackageViewDescriptorImpl) self).G0();
        return i0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).n;
        return o0;
    }

    /** s0()LR6/H; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).H0();
        return o0;
    }

    /** y0()LR6/Q; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).d();
                    i0 = ((api.q7.FqName) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.U6.LazyPackageViewDescriptorImpl) self).H0();
                    o1 = ((api.U6.LazyPackageViewDescriptorImpl) self).d();
                    o1 = ((api.q7.FqName) o1).e();
                    o2 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.U6.ModuleDescriptorImpl$x) o0).r0(o1);
                case 3:
                    return o0;
            }
        }
    }
}
