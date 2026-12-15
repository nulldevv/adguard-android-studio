package lowered.M7;

/** AbstractTypeAliasDescriptor.kt (M7.d) */
public abstract class AbstractTypeAliasDescriptor {
    /** [LA7/k; */
    public static Object[] q;
    /** Lz8/n; */
    public Object l;
    /** LJ7/u; */
    public Object m;
    /** Lz8/i; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    /** LM7/d$d; */
    public Object p;

    /** J0()Ljava/util/List; */
    public abstract Object J0();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.M7.AbstractTypeAliasDescriptor.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "constructors";
        o3 = "getConstructors()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.A7.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.M7.AbstractTypeAliasDescriptor.q = o1;
        return;
    }

    /** <init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LJ7/b0;LJ7/u;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "containingDeclaration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "sourceElement";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = "visibilityImpl";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        ((api.M7.DeclarationDescriptorNonRootImpl) self).$init(arg2, arg3, arg4, arg5);
        ((api.M7.AbstractTypeAliasDescriptor) self).l = arg1;
        ((api.M7.AbstractTypeAliasDescriptor) self).m = arg6;
        arg2 = api.M7.AbstractTypeAliasDescriptor$b.$allocate();
        ((api.M7.AbstractTypeAliasDescriptor$b) arg2).$init(self);
        arg1 = ((api.z8.StorageManager) arg1).f(arg2);
        ((api.M7.AbstractTypeAliasDescriptor) self).n = arg1;
        arg1 = api.M7.AbstractTypeAliasDescriptor$d.$allocate();
        ((api.M7.AbstractTypeAliasDescriptor$d) arg1).$init(self);
        ((api.M7.AbstractTypeAliasDescriptor) self).p = arg1;
        return;
    }

    /** A0()LJ7/p; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).H0();
        return o0;
    }

    /** G0()LA8/O; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.TypeAliasDescriptor) self).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J7.ClassDescriptor) o0).x0();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.t8.MemberScope$b$h$b.b;
                case 3:
                    o1 = api.M7.AbstractTypeAliasDescriptor$a.$allocate();
                    ((api.M7.AbstractTypeAliasDescriptor$a) o1).$init(self);
                    o0 = api.A8.TypeUtils.v(self, o0, o1);
                    o1 = "makeUnsubstitutedType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }

    /** H0()LJ7/f0; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.DeclarationDescriptorNonRootImpl) self).$parent$A0();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.TypeAliasDescriptor.class);
        return o0;
    }

    /** I0()Ljava/util/Collection; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.TypeAliasDescriptor) self).q();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = ((api.J7.ClassDescriptor) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassConstructorDescriptor.class);
                    o3 = api.M7.TypeAliasConstructorDescriptor$J.P;
                    o4 = ((api.M7.AbstractTypeAliasDescriptor) self).l;
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    o2 = ((api.M7.TypeAliasConstructorDescriptor$a) o3).b(o4, self, o2);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.J7.TypeAliasDescriptor) self).a0();
        o1 = api.M7.AbstractTypeAliasDescriptor$c.$allocate();
        ((api.M7.AbstractTypeAliasDescriptor$c) o1).$init(self);
        i0 = api.A8.TypeUtils.c(o0, o1);
        return i0;
    }

    /** K0(Ljava/util/List;)V */
    public static void K0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "declaredTypeParameters";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.M7.AbstractTypeAliasDescriptor) self).o = arg1;
        return;
    }

    /** a()LJ7/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).H0();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).H0();
        return o0;
    }

    /** b0()Lz8/n; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).l;
        return o0;
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).m;
        return o0;
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeAliasDescriptor) self).p;
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.J7.DeclarationDescriptorVisitor) arg1).e(self, arg2);
        return arg1;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeAliasDescriptor) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "declaredTypeParametersImpl";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "typealias ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.DeclarationDescriptorImpl) self).getName();
        o1 = ((api.i8.Name) o1).d();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
