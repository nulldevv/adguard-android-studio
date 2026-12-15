package lowered.e7;

/** LazyJavaPackageFragment.kt (e7.h) */
public final class LazyJavaPackageFragment {
    /** [LI6/k; */
    public static Object[] v;
    /** Lh7/u; */
    public Object n;
    /** Ld7/g; */
    public Object o;
    /** Lp7/e; */
    public Object p;
    /** LH7/i; */
    public Object q;
    /** Le7/d; */
    public Object r;
    /** LH7/i; */
    public Object s;
    /** LS6/g; */
    public Object t;
    /** LH7/i; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.e7.LazyJavaPackageFragment.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "binaryClasses";
        o4 = "getBinaryClasses$descriptors_jvm()Ljava/util/Map;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "partToFacade";
        o4 = "getPartToFacade()Ljava/util/HashMap;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.I6.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.e7.LazyJavaPackageFragment.v = o2;
        return;
    }

    /** <init>(Ld7/g;Lh7/u;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outerContext";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "jPackage";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.d7.g) arg1).d();
                    o1 = ((api.h7.u) arg2).d();
                    ((api.U6.PackageFragmentDescriptorImpl) self).$init(o0, o1);
                    ((api.e7.LazyJavaPackageFragment) self).n = arg2;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    o3 = self;
                    o0 = api.d7.a.d(o2, o3, o4, i5, i6, o7);
                    ((api.e7.LazyJavaPackageFragment) self).o = o0;
                    arg1 = ((api.d7.g) arg1).a();
                    arg1 = ((api.d7.b) arg1).b();
                    arg1 = ((api.j7.DeserializedDescriptorResolver) arg1).d();
                    arg1 = ((api.E7.k) arg1).g();
                    arg1 = api.S7.c.a(arg1);
                    ((api.e7.LazyJavaPackageFragment) self).p = arg1;
                    arg1 = ((api.d7.g) o0).e();
                    o1 = api.e7.LazyJavaPackageFragment$a.$allocate();
                    ((api.e7.LazyJavaPackageFragment$a) o1).$init(self);
                    arg1 = ((api.H7.StorageManager) arg1).a(o1);
                    ((api.e7.LazyJavaPackageFragment) self).q = arg1;
                    arg1 = api.e7.JvmPackageScope.$allocate();
                    ((api.e7.JvmPackageScope) arg1).$init(o0, arg2, self);
                    ((api.e7.LazyJavaPackageFragment) self).r = arg1;
                    arg1 = ((api.d7.g) o0).e();
                    o1 = api.e7.LazyJavaPackageFragment$c.$allocate();
                    ((api.e7.LazyJavaPackageFragment$c) o1).$init(self);
                    o2 = api.n6.q.m();
                    arg1 = ((api.H7.StorageManager) arg1).f(o1, o2);
                    ((api.e7.LazyJavaPackageFragment) self).s = arg1;
                    arg1 = ((api.d7.g) o0).a();
                    arg1 = ((api.d7.b) arg1).i();
                    iA1 = ((api.a7.JavaTypeEnhancementState) arg1).b();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.S6.Annotations$g.b;
                    arg1 = ((api.S6.Annotations$a$g$a) arg1).b();
                    block = 3; continue;
                case 2:
                    arg1 = api.d7.LazyJavaAnnotations$e.a(o0, arg2);
                case 3:
                    ((api.e7.LazyJavaPackageFragment) self).t = arg1;
                    arg1 = ((api.d7.g) o0).e();
                    arg2 = api.e7.LazyJavaPackageFragment$b.$allocate();
                    ((api.e7.LazyJavaPackageFragment$b) arg2).$init(self);
                    arg1 = ((api.H7.StorageManager) arg1).a(arg2);
                    ((api.e7.LazyJavaPackageFragment) self).u = arg1;
                    return;
            }
        }
    }

    /** G0(Le7/h;)Ld7/g; */
    public static Object G0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageFragment) arg1).o;
        return arg1;
    }

    /** H0(Le7/h;)Lh7/u; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageFragment) arg1).n;
        return arg1;
    }

    /** I0(Le7/h;)Lp7/e; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.e7.LazyJavaPackageFragment) arg1).p;
        return arg1;
    }

    /** J0(Lh7/g;)LR6/e; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.e7.LazyJavaPackageFragment) self).r;
        o0 = ((api.e7.JvmPackageScope) o0).j();
        arg1 = ((api.e7.LazyJavaPackageScope) o0).P(arg1);
        return arg1;
    }

    /** K0()Ljava/util/Map; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.e7.LazyJavaPackageFragment) self).q;
        o1 = api.e7.LazyJavaPackageFragment.v;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.H7.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** L0()Le7/d; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageFragment) self).r;
        return o0;
    }

    /** M0()Ljava/util/List; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageFragment) self).s;
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageFragment) self).t;
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.j7.KotlinJvmBinaryPackageSourceElement.$allocate();
        ((api.j7.KotlinJvmBinaryPackageSourceElement) o0).$init(self);
        return o0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageFragment) self).L0();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy Java package fragment: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U6.PackageFragmentDescriptorImpl) self).d();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " of module ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.e7.LazyJavaPackageFragment) self).o;
        o1 = ((api.d7.g) o1).a();
        o1 = ((api.d7.b) o1).m();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
