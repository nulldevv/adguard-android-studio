package lowered.W7;

/** LazyJavaPackageFragment.kt (W7.h) */
public final class LazyJavaPackageFragment {
    /** [LA7/k; */
    public static Object[] v;
    /** LZ7/u; */
    public Object n;
    /** LV7/g; */
    public Object o;
    /** Lh8/e; */
    public Object p;
    /** Lz8/i; */
    public Object q;
    /** LW7/d; */
    public Object r;
    /** Lz8/i; */
    public Object s;
    /** LK7/g; */
    public Object t;
    /** Lz8/i; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.W7.LazyJavaPackageFragment.class;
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
        o2 = new api.A7.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.W7.LazyJavaPackageFragment.v = o2;
        return;
    }

    /** <init>(LV7/g;LZ7/u;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outerContext";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "jPackage";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.V7.g) arg1).d();
                    o1 = ((api.Z7.u) arg2).d();
                    ((api.M7.PackageFragmentDescriptorImpl) self).$init(o0, o1);
                    ((api.W7.LazyJavaPackageFragment) self).n = arg2;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    o3 = self;
                    o0 = api.V7.a.d(o2, o3, o4, i5, i6, o7);
                    ((api.W7.LazyJavaPackageFragment) self).o = o0;
                    arg1 = ((api.V7.g) arg1).a();
                    arg1 = ((api.V7.b) arg1).b();
                    arg1 = ((api.b8.DeserializedDescriptorResolver) arg1).d();
                    arg1 = ((api.w8.k) arg1).g();
                    arg1 = api.K8.c.a(arg1);
                    ((api.W7.LazyJavaPackageFragment) self).p = arg1;
                    arg1 = ((api.V7.g) o0).e();
                    o1 = api.W7.LazyJavaPackageFragment$a.$allocate();
                    ((api.W7.LazyJavaPackageFragment$a) o1).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(o1);
                    ((api.W7.LazyJavaPackageFragment) self).q = arg1;
                    arg1 = api.W7.JvmPackageScope.$allocate();
                    ((api.W7.JvmPackageScope) arg1).$init(o0, arg2, self);
                    ((api.W7.LazyJavaPackageFragment) self).r = arg1;
                    arg1 = ((api.V7.g) o0).e();
                    o1 = api.W7.LazyJavaPackageFragment$c.$allocate();
                    ((api.W7.LazyJavaPackageFragment$c) o1).$init(self);
                    o2 = api.f7.q.m();
                    arg1 = ((api.z8.StorageManager) arg1).g(o1, o2);
                    ((api.W7.LazyJavaPackageFragment) self).s = arg1;
                    arg1 = ((api.V7.g) o0).a();
                    arg1 = ((api.V7.b) arg1).i();
                    iA1 = ((api.S7.JavaTypeEnhancementState) arg1).b();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.K7.Annotations$g.a;
                    arg1 = ((api.K7.Annotations$a$g$a) arg1).b();
                    block = 3; continue;
                case 2:
                    arg1 = api.V7.LazyJavaAnnotations$e.a(o0, arg2);
                case 3:
                    ((api.W7.LazyJavaPackageFragment) self).t = arg1;
                    arg1 = ((api.V7.g) o0).e();
                    arg2 = api.W7.LazyJavaPackageFragment$b.$allocate();
                    ((api.W7.LazyJavaPackageFragment$b) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.W7.LazyJavaPackageFragment) self).u = arg1;
                    return;
            }
        }
    }

    /** G0(LW7/h;)LV7/g; */
    public static Object G0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaPackageFragment) arg1).o;
        return arg1;
    }

    /** H0(LW7/h;)LZ7/u; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaPackageFragment) arg1).n;
        return arg1;
    }

    /** I0(LW7/h;)Lh8/e; */
    public static Object I0(Object arg1) throws Throwable {
        arg1 = ((api.W7.LazyJavaPackageFragment) arg1).p;
        return arg1;
    }

    /** J0(LZ7/g;)LJ7/e; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "jClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.W7.LazyJavaPackageFragment) self).r;
        o0 = ((api.W7.JvmPackageScope) o0).j();
        arg1 = ((api.W7.LazyJavaPackageScope) o0).P(arg1);
        return arg1;
    }

    /** K0()Ljava/util/Map; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.W7.LazyJavaPackageFragment) self).q;
        o1 = api.W7.LazyJavaPackageFragment.v;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** L0()LW7/d; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment) self).r;
        return o0;
    }

    /** M0()Ljava/util/List; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment) self).s;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment) self).t;
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.b8.KotlinJvmBinaryPackageSourceElement.$allocate();
        ((api.b8.KotlinJvmBinaryPackageSourceElement) o0).$init(self);
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment) self).L0();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Lazy Java package fragment: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.PackageFragmentDescriptorImpl) self).d();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " of module ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.W7.LazyJavaPackageFragment) self).o;
        o1 = ((api.V7.g) o1).a();
        o1 = ((api.V7.b) o1).m();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
