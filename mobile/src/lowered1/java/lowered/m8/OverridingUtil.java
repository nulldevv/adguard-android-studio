package lowered.m8;

/** OverridingUtil.java (m8.l) */
public final class OverridingUtil {
    /** Ljava/util/List; */
    public static Object e;
    /** Lm8/l; */
    public static Object f;
    /** LB8/e$a; */
    public static Object g;
    /** LB8/g; */
    public Object a;
    /** LB8/f; */
    public Object b;
    /** LB8/e$a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function2; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        o0 = api.m8.ExternalOverridabilityCondition.class;
        o1 = ((api.java.lang.Class) o0).getClassLoader();
        o0 = api.java.util.ServiceLoader.load(o0, o1);
        o0 = api.f7.q.Z0(o0);
        api.m8.OverridingUtil.e = o0;
        o0 = api.m8.OverridingUtil$a.$allocate();
        ((api.m8.OverridingUtil$a) o0).$init();
        api.m8.OverridingUtil.g = o0;
        o1 = api.m8.OverridingUtil.$allocate();
        o2 = api.B8.KotlinTypeRefiner$a$g$a.a;
        o3 = api.B8.KotlinTypePreparator$a.a;
        i4 = 0;
        o4 = null;
        ((api.m8.OverridingUtil) o1).$init(o0, o2, o3, o4);
        api.m8.OverridingUtil.f = o1;
        return;
    }

    /** <init>(LB8/e$a;LB8/g;LB8/f;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 6;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 7;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    ((api.java.lang.Object) self).$init();
                    ((api.m8.OverridingUtil) self).c = arg1;
                    ((api.m8.OverridingUtil) self).a = arg2;
                    ((api.m8.OverridingUtil) self).b = arg3;
                    ((api.m8.OverridingUtil) self).d = arg4;
                    return;
            }
        }
    }

    /** A(LJ7/U;LJ7/U;)Z */
    public static int A(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = api.m8.OverridingUtil.H(arg1, arg2);
                    return iA0;
                case 4:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** B(LJ7/a;LJ7/a;)Z */
    public static int B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 67;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 68;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    o1 = ((api.J7.CallableDescriptor) arg2).getReturnType();
                    i2 = api.m8.OverridingUtil.H(arg1, arg2);
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    o2 = api.m8.OverridingUtil.f;
                    o4 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    o5 = ((api.J7.CallableDescriptor) arg2).getTypeParameters();
                    o2 = ((api.m8.OverridingUtil) o2).l(o4, o5);
                    i4 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    iA0 = api.m8.OverridingUtil.G(arg1, o0, arg2, o1, o2);
                    return iA0;
                case 8:
                    i4 = (arg1 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 19; continue; }
                case 9:
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.J7.PropertyDescriptor.class);
                    o5 = arg2;
                    o5 = bridge.Runtime.cast(o5, api.J7.PropertyDescriptor.class);
                    o6 = ((api.J7.PropertyDescriptor) o4).getSetter();
                    o7 = ((api.J7.PropertyDescriptor) o5).getSetter();
                    i6 = api.m8.OverridingUtil.A(o6, o7);
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    i6 = ((api.J7.VariableDescriptor) o4).c0();
                    if (i6 == 0) { block = 14; continue; }
                case 12:
                    i6 = ((api.J7.VariableDescriptor) o5).c0();
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.A8.AbstractTypeChecker$f.a;
                    arg2 = ((api.A8.KotlinType$G) o0).M0();
                    o0 = ((api.A8.KotlinType$G) o1).M0();
                    iA0 = ((api.A8.AbstractTypeChecker$f) arg1).k(o2, arg2, o0);
                    return iA0;
                case 14:
                    i4 = ((api.J7.VariableDescriptor) o4).c0();
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    i4 = ((api.J7.VariableDescriptor) o5).c0();
                    if (i4 != 0) { block = 18; continue; }
                case 16:
                    iA0 = api.m8.OverridingUtil.G(arg1, o0, arg2, o1, o2);
                    if (iA0 == 0) { block = 18; continue; }
                case 17:
                    i3 = 1;
                case 18:
                    return i3;
                case 19:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected callable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** C(LJ7/a;Ljava/util/Collection;)Z */
    public static int C(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 71;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 72;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableDescriptor.class);
                    i0 = api.m8.OverridingUtil.B(arg1, o0);
                    if (i0 != 0) { block = 5; continue; }
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 8:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** G(LJ7/a;LA8/G;LJ7/a;LA8/G;LA8/g0;)Z */
    public static int G(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 73;
                    api.m8.OverridingUtil.a(iA0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA0 = 74;
                    api.m8.OverridingUtil.a(iA0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    iA0 = 75;
                    api.m8.OverridingUtil.a(iA0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    iA0 = 76;
                    api.m8.OverridingUtil.a(iA0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    iA0 = 77;
                    api.m8.OverridingUtil.a(iA0);
                case 10:
                    arg1 = api.A8.AbstractTypeChecker$f.a;
                    arg2 = ((api.A8.KotlinType$G) arg2).M0();
                    arg3 = ((api.A8.KotlinType$G) arg4).M0();
                    iA0 = ((api.A8.AbstractTypeChecker$f) arg1).r(arg5, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** H(LJ7/q;LJ7/q;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 69;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 70;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    arg1 = ((api.J7.DeclarationDescriptorWithVisibility) arg1).getVisibility();
                    arg2 = ((api.J7.DeclarationDescriptorWithVisibility) arg2).getVisibility();
                    arg1 = api.J7.DescriptorVisibilities.d(arg1, arg2);
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    if (iA0 < 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 8:
                    iA0 = 1;
                case 9:
                    return iA0;
            }
        }
    }

    /** I(LJ7/D;LJ7/D;Z)Z */
    public static int I(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 57;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 58;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = ((api.J7.MemberDescriptor) arg2).getVisibility();
                    i0 = api.J7.DescriptorVisibilities.g(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    iA0 = api.J7.DescriptorVisibilities.h(arg2, arg1, arg3);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }

    /** J(LJ7/a;LJ7/a;ZZ)Z */
    public static int J(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 13;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 14;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    i1 = 1;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = api.m8.DescriptorEquivalenceForOverrides.a;
                    o2 = ((api.J7.CallableDescriptor) arg1).a();
                    o3 = ((api.J7.CallableDescriptor) arg2).a();
                    i0 = ((api.m8.DescriptorEquivalenceForOverrides) o0).f(o2, o3, arg3, arg4);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg2 = ((api.J7.CallableDescriptor) arg2).a();
                    arg1 = api.m8.DescriptorUtils.d(arg1);
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableDescriptor.class);
                    o2 = api.m8.DescriptorEquivalenceForOverrides.a;
                    i0 = ((api.m8.DescriptorEquivalenceForOverrides) o2).f(arg2, o0, arg3, arg4);
                    if (i0 == 0) { block = 8; continue; }
                case 10:
                    return i1;
                case 11:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** K(LJ7/b;Lkotlin/jvm/functions/Function1;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 107;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.CallableMemberDescriptor.class);
                    o2 = ((api.J7.MemberDescriptor) o1).getVisibility();
                    o3 = api.J7.DescriptorVisibilities.g;
                    if (o2 != o3) { block = 3; continue; }
                case 5:
                    api.m8.OverridingUtil.K(o1, arg2);
                    block = 3; continue;
                case 6:
                    o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
                    o1 = api.J7.DescriptorVisibilities.g;
                    if (o0 == o1) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = api.m8.OverridingUtil.h(arg1);
                    if (o0 != null) { block = 12; continue; }
                case 9:
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                case 11:
                    o1 = api.J7.DescriptorVisibilities.e;
                    block = 13; continue;
                case 12:
                    o1 = o0;
                case 13:
                    i2 = (arg1 instanceof api.M7.PropertyDescriptorImpl ? 1 : 0);
                    if (i2 == 0) { block = 20; continue; }
                case 14:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.M7.PropertyDescriptorImpl.class);
                    ((api.M7.PropertyDescriptorImpl) o2).Z0(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PropertyDescriptor.class);
                    arg1 = ((api.J7.PropertyDescriptor) arg1).u();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.PropertyAccessorDescriptor.class);
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    i2 = 0;
                    o2 = null;
                    block = 19; continue;
                case 18:
                    o2 = arg2;
                case 19:
                    api.m8.OverridingUtil.K(o1, o2);
                    block = 15; continue;
                case 20:
                    iA1 = (arg1 instanceof api.M7.FunctionDescriptorImpl ? 1 : 0);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.FunctionDescriptorImpl.class);
                    ((api.M7.FunctionDescriptorImpl) arg1).g1(o1);
                    block = 24; continue;
                case 22:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.PropertyAccessorDescriptorImpl.class);
                    ((api.M7.PropertyAccessorDescriptorImpl) arg1).L0(o1);
                    arg2 = ((api.M7.PropertyAccessorDescriptorImpl) arg1).v0();
                    arg2 = ((api.J7.MemberDescriptor) arg2).getVisibility();
                    if (o1 == arg2) { block = 24; continue; }
                case 23:
                    iA1 = 0;
                    arg2 = null;
                    ((api.M7.PropertyAccessorDescriptorImpl) arg1).J0(iA1);
                case 24:
                    return;
            }
        }
    }

    /** L(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 78;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 79;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = 1;
                    if (i0 != i1) { block = 8; continue; }
                case 5:
                    arg1 = api.f7.q.k0(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA1 = 80;
                    api.m8.OverridingUtil.a(iA1);
                case 7:
                    return arg1;
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 2;
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = api.f7.q.z0(arg1, arg2);
                    o3 = api.f7.q.k0(arg1);
                    o4 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o3);
                    o4 = bridge.Runtime.cast(o4, api.J7.CallableDescriptor.class);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 15; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o6 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o5);
                    o6 = bridge.Runtime.cast(o6, api.J7.CallableDescriptor.class);
                    i7 = api.m8.OverridingUtil.C(o6, o2);
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    ((api.java.util.Collection) o0).add(o5);
                case 12:
                    i7 = api.m8.OverridingUtil.B(o6, o4);
                    if (i7 == 0) { block = 9; continue; }
                case 13:
                    i6 = api.m8.OverridingUtil.B(o4, o6);
                    if (i6 != 0) { block = 9; continue; }
                case 14:
                    o3 = o5;
                    block = 9; continue;
                case 15:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    if (iA0 == 0) { block = 19; continue; }
                case 16:
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    iA0 = 81;
                    api.m8.OverridingUtil.a(iA0);
                case 18:
                    return o3;
                case 19:
                    iA0 = ((api.java.util.Collection) o0).size();
                    if (iA0 != i1) { block = 23; continue; }
                case 20:
                    arg1 = api.f7.q.k0(o0);
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    iA1 = 82;
                    api.m8.OverridingUtil.a(iA1);
                case 22:
                    return arg1;
                case 23:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                case 24:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 25:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                    o2 = bridge.Runtime.cast(o2, api.J7.CallableDescriptor.class);
                    o2 = ((api.J7.CallableDescriptor) o2).getReturnType();
                    i2 = api.A8.D.b(o2);
                    if (i2 != 0) { block = 24; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i1 = 0;
                    o1 = null;
                case 28:
                    if (o1 == null) { block = 30; continue; }
                case 29:
                    return o1;
                case 30:
                    arg1 = api.f7.q.k0(o0);
                    if (arg1 != null) { block = 32; continue; }
                case 31:
                    iA1 = 84;
                    api.m8.OverridingUtil.a(iA1);
                case 32:
                    return arg1;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i14 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 45;
                    i2 = 44;
                    i3 = 103;
                    i4 = 98;
                    i5 = 95;
                    i6 = 21;
                    i7 = 16;
                    i8 = 12;
                    i9 = 11;
                    if (i0 == i9) { block = 14; continue; }
                case 1:
                    if (i0 == i8) { block = 14; continue; }
                case 2:
                    if (i0 == i7) { block = 14; continue; }
                case 3:
                    if (i0 == i6) { block = 14; continue; }
                case 4:
                    if (i0 == i5) { block = 14; continue; }
                case 5:
                    if (i0 == i4) { block = 14; continue; }
                case 6:
                    if (i0 == i3) { block = 14; continue; }
                case 7:
                    if (i0 == i2) { block = 14; continue; }
                case 8:
                    if (i0 == i1) { block = 14; continue; }
                case 9:
                    switch (i0) {
                        case 24: block = 14; continue;
                        case 25: block = 14; continue;
                        case 26: block = 14; continue;
                        case 27: block = 14; continue;
                        case 28: block = 14; continue;
                        case 29: block = 14; continue;
                    }
                case 10:
                    switch (i0) {
                        case 32: block = 14; continue;
                        case 33: block = 14; continue;
                        case 34: block = 14; continue;
                        case 35: block = 14; continue;
                        case 36: block = 14; continue;
                        case 37: block = 14; continue;
                        case 38: block = 14; continue;
                        case 39: block = 14; continue;
                    }
                case 11:
                    switch (i0) {
                        case 80: block = 14; continue;
                        case 81: block = 14; continue;
                        case 82: block = 14; continue;
                        case 83: block = 14; continue;
                        case 84: block = 14; continue;
                    }
                case 12:
                    switch (i0) {
                        case 90: block = 14; continue;
                        case 91: block = 14; continue;
                        case 92: block = 14; continue;
                    }
                case 13:
                    o10 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 15; continue;
                case 14:
                    o10 = "@NotNull method %s.%s must not return null";
                case 15:
                    i11 = 2;
                    if (i0 == i9) { block = 29; continue; }
                case 16:
                    if (i0 == i8) { block = 29; continue; }
                case 17:
                    if (i0 == i7) { block = 29; continue; }
                case 18:
                    if (i0 == i6) { block = 29; continue; }
                case 19:
                    if (i0 == i5) { block = 29; continue; }
                case 20:
                    if (i0 == i4) { block = 29; continue; }
                case 21:
                    if (i0 == i3) { block = 29; continue; }
                case 22:
                    if (i0 == i2) { block = 29; continue; }
                case 23:
                    if (i0 == i1) { block = 29; continue; }
                case 24:
                    switch (i0) {
                        case 24: block = 29; continue;
                        case 25: block = 29; continue;
                        case 26: block = 29; continue;
                        case 27: block = 29; continue;
                        case 28: block = 29; continue;
                        case 29: block = 29; continue;
                    }
                case 25:
                    switch (i0) {
                        case 32: block = 29; continue;
                        case 33: block = 29; continue;
                        case 34: block = 29; continue;
                        case 35: block = 29; continue;
                        case 36: block = 29; continue;
                        case 37: block = 29; continue;
                        case 38: block = 29; continue;
                        case 39: block = 29; continue;
                    }
                case 26:
                    switch (i0) {
                        case 80: block = 29; continue;
                        case 81: block = 29; continue;
                        case 82: block = 29; continue;
                        case 83: block = 29; continue;
                        case 84: block = 29; continue;
                    }
                case 27:
                    switch (i0) {
                        case 90: block = 29; continue;
                        case 91: block = 29; continue;
                        case 92: block = 29; continue;
                    }
                case 28:
                    i12 = 3;
                    block = 30; continue;
                case 29:
                    i12 = i11;
                case 30:
                    o12 = new api.java.lang.Object[i12];
                    o13 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                    i14 = 0;
                    o14 = null;
                    switch (i0) {
                        case 1: block = 75; continue;
                        case 2: block = 74; continue;
                        case 3: block = 31; continue;
                        case 4: block = 73; continue;
                        case 5: block = 72; continue;
                        case 6: block = 31; continue;
                        case 7: block = 75; continue;
                        case 8: block = 71; continue;
                        case 9: block = 71; continue;
                        case 10: block = 70; continue;
                        case 11: block = 69; continue;
                        case 12: block = 69; continue;
                        case 13: block = 68; continue;
                        case 14: block = 67; continue;
                        case 15: block = 66; continue;
                        case 16: block = 69; continue;
                        case 17: block = 66; continue;
                        case 18: block = 65; continue;
                        case 19: block = 64; continue;
                        case 20: block = 63; continue;
                        case 21: block = 69; continue;
                        case 22: block = 64; continue;
                        case 23: block = 63; continue;
                        case 24: block = 69; continue;
                        case 25: block = 69; continue;
                        case 26: block = 69; continue;
                        case 27: block = 69; continue;
                        case 28: block = 69; continue;
                        case 29: block = 69; continue;
                        case 30: block = 64; continue;
                        case 31: block = 63; continue;
                        case 32: block = 69; continue;
                        case 33: block = 69; continue;
                        case 34: block = 69; continue;
                        case 35: block = 69; continue;
                        case 36: block = 69; continue;
                        case 37: block = 69; continue;
                        case 38: block = 69; continue;
                        case 39: block = 69; continue;
                        case 40: block = 64; continue;
                        case 41: block = 63; continue;
                        case 42: block = 62; continue;
                        case 43: block = 61; continue;
                        case 44: block = 69; continue;
                        case 45: block = 69; continue;
                        case 46: block = 60; continue;
                        case 47: block = 59; continue;
                        case 48: block = 58; continue;
                        case 49: block = 57; continue;
                        case 50: block = 56; continue;
                        case 51: block = 58; continue;
                        case 52: block = 55; continue;
                        case 53: block = 54; continue;
                        case 54: block = 53; continue;
                        case 55: block = 52; continue;
                        case 56: block = 51; continue;
                        case 57: block = 50; continue;
                        case 58: block = 49; continue;
                        case 59: block = 48; continue;
                        case 60: block = 47; continue;
                        case 61: block = 52; continue;
                        case 62: block = 51; continue;
                        case 63: block = 46; continue;
                        case 64: block = 52; continue;
                        case 65: block = 46; continue;
                        case 66: block = 51; continue;
                        case 67: block = 45; continue;
                        case 68: block = 44; continue;
                        case 69: block = 45; continue;
                        case 70: block = 44; continue;
                        case 71: block = 43; continue;
                        case 72: block = 42; continue;
                        case 73: block = 45; continue;
                        case 74: block = 41; continue;
                        case 75: block = 44; continue;
                        case 76: block = 40; continue;
                        case 77: block = 58; continue;
                        case 78: block = 39; continue;
                        case 79: block = 38; continue;
                        case 80: block = 69; continue;
                        case 81: block = 69; continue;
                        case 82: block = 69; continue;
                        case 83: block = 69; continue;
                        case 84: block = 69; continue;
                        case 85: block = 39; continue;
                        case 86: block = 52; continue;
                        case 87: block = 51; continue;
                        case 88: block = 42; continue;
                        case 89: block = 52; continue;
                        case 90: block = 69; continue;
                        case 91: block = 69; continue;
                        case 92: block = 69; continue;
                        case 93: block = 42; continue;
                        case 94: block = 37; continue;
                        case 95: block = 69; continue;
                        case 96: block = 52; continue;
                        case 97: block = 36; continue;
                        case 98: block = 69; continue;
                        case 99: block = 35; continue;
                        case 100: block = 34; continue;
                        case 101: block = 38; continue;
                        case 102: block = 33; continue;
                        case 103: block = 69; continue;
                        case 104: block = 35; continue;
                        case 105: block = 34; continue;
                        case 106: block = 51; continue;
                        case 107: block = 32; continue;
                        case 108: block = 32; continue;
                        case 109: block = 42; continue;
                    }
                case 31:
                    o15 = "kotlinTypeRefiner";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 32:
                    o15 = "memberDescriptor";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 33:
                    o15 = "onConflict";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 34:
                    o15 = "extractFrom";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 35:
                    o15 = "overrider";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 36:
                    o15 = "toFilter";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 37:
                    o15 = "classModality";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 38:
                    o15 = "descriptorByHandle";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 39:
                    o15 = "overridables";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 40:
                    o15 = "bReturnType";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 41:
                    o15 = "aReturnType";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 42:
                    o15 = "descriptors";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 43:
                    o15 = "candidate";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 44:
                    o15 = "b";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 45:
                    o15 = "a";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 46:
                    o15 = "notOverridden";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 47:
                    o15 = "descriptorsFromSuper";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 48:
                    o15 = "fromCurrent";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 49:
                    o15 = "fromSuper";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 50:
                    o15 = "overriding";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 51:
                    o15 = "strategy";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 52:
                    o15 = "current";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 53:
                    o15 = "membersFromCurrent";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 54:
                    o15 = "membersFromSupertypes";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 55:
                    o15 = "name";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 56:
                    o15 = "subTypeParameter";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 57:
                    o15 = "superTypeParameter";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 58:
                    o15 = "typeCheckerState";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 59:
                    o15 = "typeInSub";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 60:
                    o15 = "typeInSuper";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 61:
                    o15 = "secondParameters";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 62:
                    o15 = "firstParameters";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 63:
                    o15 = "subDescriptor";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 64:
                    o15 = "superDescriptor";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 65:
                    o15 = "result";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 66:
                    o15 = "descriptor";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 67:
                    o15 = "g";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 68:
                    o15 = "f";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 69:
                    ((Object[]) o12)[i14] = o13;
                    block = 76; continue;
                case 70:
                    o15 = "transformFirst";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 71:
                    o15 = "candidateSet";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 72:
                    o15 = "axioms";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 73:
                    o15 = "equalityAxioms";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 74:
                    o15 = "customSubtype";
                    ((Object[]) o12)[i14] = o15;
                    block = 76; continue;
                case 75:
                    o15 = "kotlinTypePreparator";
                    ((Object[]) o12)[i14] = o15;
                case 76:
                    o14 = "getOverriddenDeclarations";
                    o15 = "isOverridableBy";
                    o16 = "isOverridableByWithoutExternalConditions";
                    o17 = "createTypeCheckerState";
                    o18 = "selectMostSpecificMember";
                    o19 = "determineModalityForFakeOverride";
                    o20 = "getMinimalModality";
                    o21 = "filterVisibleFakeOverrides";
                    o22 = "extractMembersOverridableInBothWays";
                    i23 = 1;
                    if (i0 == i9) { block = 99; continue; }
                case 77:
                    if (i0 == i8) { block = 99; continue; }
                case 78:
                    if (i0 == i7) { block = 98; continue; }
                case 79:
                    if (i0 == i6) { block = 97; continue; }
                case 80:
                    if (i0 == i5) { block = 96; continue; }
                case 81:
                    if (i0 == i4) { block = 95; continue; }
                case 82:
                    if (i0 == i3) { block = 94; continue; }
                case 83:
                    if (i0 == i2) { block = 93; continue; }
                case 84:
                    if (i0 == i1) { block = 93; continue; }
                case 85:
                    switch (i0) {
                        case 24: block = 97; continue;
                        case 25: block = 97; continue;
                        case 26: block = 97; continue;
                        case 27: block = 97; continue;
                        case 28: block = 97; continue;
                        case 29: block = 97; continue;
                    }
                case 86:
                    switch (i0) {
                        case 32: block = 92; continue;
                        case 33: block = 92; continue;
                        case 34: block = 92; continue;
                        case 35: block = 92; continue;
                        case 36: block = 92; continue;
                        case 37: block = 92; continue;
                        case 38: block = 92; continue;
                        case 39: block = 92; continue;
                    }
                case 87:
                    switch (i0) {
                        case 80: block = 91; continue;
                        case 81: block = 91; continue;
                        case 82: block = 91; continue;
                        case 83: block = 91; continue;
                        case 84: block = 91; continue;
                    }
                case 88:
                    switch (i0) {
                        case 90: block = 90; continue;
                        case 91: block = 90; continue;
                        case 92: block = 90; continue;
                    }
                case 89:
                    ((Object[]) o12)[i23] = o13;
                    block = 100; continue;
                case 90:
                    ((Object[]) o12)[i23] = o19;
                    block = 100; continue;
                case 91:
                    ((Object[]) o12)[i23] = o18;
                    block = 100; continue;
                case 92:
                    ((Object[]) o12)[i23] = o16;
                    block = 100; continue;
                case 93:
                    ((Object[]) o12)[i23] = o17;
                    block = 100; continue;
                case 94:
                    ((Object[]) o12)[i23] = o22;
                    block = 100; continue;
                case 95:
                    ((Object[]) o12)[i23] = o21;
                    block = 100; continue;
                case 96:
                    ((Object[]) o12)[i23] = o20;
                    block = 100; continue;
                case 97:
                    ((Object[]) o12)[i23] = o15;
                    block = 100; continue;
                case 98:
                    ((Object[]) o12)[i23] = o14;
                    block = 100; continue;
                case 99:
                    o13 = "filterOverrides";
                    ((Object[]) o12)[i23] = o13;
                case 100:
                    switch (i0) {
                        case 1: block = 133; continue;
                        case 2: block = 133; continue;
                        case 3: block = 132; continue;
                        case 4: block = 132; continue;
                        case 5: block = 131; continue;
                        case 6: block = 131; continue;
                        case 7: block = 131; continue;
                        case 8: block = 130; continue;
                        case 9: block = 129; continue;
                        case 10: block = 129; continue;
                        case 11: block = 134; continue;
                        case 12: block = 134; continue;
                        case 13: block = 128; continue;
                        case 14: block = 128; continue;
                        case 15: block = 127; continue;
                        case 16: block = 134; continue;
                        case 17: block = 126; continue;
                        case 18: block = 126; continue;
                        case 19: block = 125; continue;
                        case 20: block = 125; continue;
                        case 21: block = 134; continue;
                        case 22: block = 125; continue;
                        case 23: block = 125; continue;
                        case 24: block = 134; continue;
                        case 25: block = 134; continue;
                        case 26: block = 134; continue;
                        case 27: block = 134; continue;
                        case 28: block = 134; continue;
                        case 29: block = 134; continue;
                        case 30: block = 124; continue;
                        case 31: block = 124; continue;
                        case 32: block = 134; continue;
                        case 33: block = 134; continue;
                        case 34: block = 134; continue;
                        case 35: block = 134; continue;
                        case 36: block = 134; continue;
                        case 37: block = 134; continue;
                        case 38: block = 134; continue;
                        case 39: block = 134; continue;
                        case 40: block = 123; continue;
                        case 41: block = 123; continue;
                        case 42: block = 122; continue;
                        case 43: block = 122; continue;
                        case 44: block = 134; continue;
                        case 45: block = 134; continue;
                        case 46: block = 121; continue;
                        case 47: block = 121; continue;
                        case 48: block = 121; continue;
                        case 49: block = 120; continue;
                        case 50: block = 120; continue;
                        case 51: block = 120; continue;
                        case 52: block = 119; continue;
                        case 53: block = 119; continue;
                        case 54: block = 119; continue;
                        case 55: block = 119; continue;
                        case 56: block = 119; continue;
                        case 57: block = 118; continue;
                        case 58: block = 118; continue;
                        case 59: block = 117; continue;
                        case 60: block = 117; continue;
                        case 61: block = 117; continue;
                        case 62: block = 117; continue;
                        case 63: block = 116; continue;
                        case 64: block = 115; continue;
                        case 65: block = 115; continue;
                        case 66: block = 115; continue;
                        case 67: block = 114; continue;
                        case 68: block = 114; continue;
                        case 69: block = 113; continue;
                        case 70: block = 113; continue;
                        case 71: block = 112; continue;
                        case 72: block = 112; continue;
                        case 73: block = 111; continue;
                        case 74: block = 111; continue;
                        case 75: block = 111; continue;
                        case 76: block = 111; continue;
                        case 77: block = 111; continue;
                        case 78: block = 110; continue;
                        case 79: block = 110; continue;
                        case 80: block = 134; continue;
                        case 81: block = 134; continue;
                        case 82: block = 134; continue;
                        case 83: block = 134; continue;
                        case 84: block = 134; continue;
                        case 85: block = 109; continue;
                        case 86: block = 109; continue;
                        case 87: block = 109; continue;
                        case 88: block = 108; continue;
                        case 89: block = 108; continue;
                        case 90: block = 134; continue;
                        case 91: block = 134; continue;
                        case 92: block = 134; continue;
                        case 93: block = 107; continue;
                        case 94: block = 107; continue;
                        case 95: block = 134; continue;
                        case 96: block = 106; continue;
                        case 97: block = 106; continue;
                        case 98: block = 134; continue;
                        case 99: block = 105; continue;
                        case 100: block = 105; continue;
                        case 101: block = 105; continue;
                        case 102: block = 105; continue;
                        case 103: block = 134; continue;
                        case 104: block = 105; continue;
                        case 105: block = 105; continue;
                        case 106: block = 105; continue;
                        case 107: block = 104; continue;
                        case 108: block = 103; continue;
                        case 109: block = 102; continue;
                    }
                case 101:
                    o13 = "createWithTypeRefiner";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 102:
                    o13 = "findMaxVisibility";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 103:
                    o13 = "computeVisibilityToInherit";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 104:
                    o13 = "resolveUnknownVisibilityForMember";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 105:
                    ((Object[]) o12)[i11] = o22;
                    block = 134; continue;
                case 106:
                    ((Object[]) o12)[i11] = o21;
                    block = 134; continue;
                case 107:
                    ((Object[]) o12)[i11] = o20;
                    block = 134; continue;
                case 108:
                    ((Object[]) o12)[i11] = o19;
                    block = 134; continue;
                case 109:
                    o13 = "createAndBindFakeOverride";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 110:
                    ((Object[]) o12)[i11] = o18;
                    block = 134; continue;
                case 111:
                    o13 = "isReturnTypeMoreSpecific";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 112:
                    o13 = "isMoreSpecificThenAllOf";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 113:
                    o13 = "isVisibilityMoreSpecific";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 114:
                    o13 = "isMoreSpecific";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 115:
                    o13 = "createAndBindFakeOverrides";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 116:
                    o13 = "allHasSameContainingDeclaration";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 117:
                    o13 = "extractAndBindOverridesForMember";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 118:
                    o13 = "isVisibleForOverride";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 119:
                    o13 = "generateOverridesInFunctionGroup";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 120:
                    o13 = "areTypeParametersEquivalent";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 121:
                    o13 = "areTypesEquivalent";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 122:
                    ((Object[]) o12)[i11] = o17;
                    block = 134; continue;
                case 123:
                    o13 = "getBasicOverridabilityProblem";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 124:
                    ((Object[]) o12)[i11] = o16;
                    block = 134; continue;
                case 125:
                    ((Object[]) o12)[i11] = o15;
                    block = 134; continue;
                case 126:
                    o13 = "collectOverriddenDeclarations";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 127:
                    ((Object[]) o12)[i11] = o14;
                    block = 134; continue;
                case 128:
                    o13 = "overrides";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 129:
                    o13 = "filterOverrides";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 130:
                    o13 = "filterOutOverridden";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 131:
                    o13 = "<init>";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 132:
                    o13 = "create";
                    ((Object[]) o12)[i11] = o13;
                    block = 134; continue;
                case 133:
                    o13 = "createWithTypePreparatorAndCustomSubtype";
                    ((Object[]) o12)[i11] = o13;
                case 134:
                    o10 = api.java.lang.String.format(o10, o12);
                    if (i0 == i9) { block = 148; continue; }
                case 135:
                    if (i0 == i8) { block = 148; continue; }
                case 136:
                    if (i0 == i7) { block = 148; continue; }
                case 137:
                    if (i0 == i6) { block = 148; continue; }
                case 138:
                    if (i0 == i5) { block = 148; continue; }
                case 139:
                    if (i0 == i4) { block = 148; continue; }
                case 140:
                    if (i0 == i3) { block = 148; continue; }
                case 141:
                    if (i0 == i2) { block = 148; continue; }
                case 142:
                    if (i0 == i1) { block = 148; continue; }
                case 143:
                    switch (i0) {
                        case 24: block = 148; continue;
                        case 25: block = 148; continue;
                        case 26: block = 148; continue;
                        case 27: block = 148; continue;
                        case 28: block = 148; continue;
                        case 29: block = 148; continue;
                    }
                case 144:
                    switch (i0) {
                        case 32: block = 148; continue;
                        case 33: block = 148; continue;
                        case 34: block = 148; continue;
                        case 35: block = 148; continue;
                        case 36: block = 148; continue;
                        case 37: block = 148; continue;
                        case 38: block = 148; continue;
                        case 39: block = 148; continue;
                    }
                case 145:
                    switch (i0) {
                        case 80: block = 148; continue;
                        case 81: block = 148; continue;
                        case 82: block = 148; continue;
                        case 83: block = 148; continue;
                        case 84: block = 148; continue;
                    }
                case 146:
                    switch (i0) {
                        case 90: block = 148; continue;
                        case 91: block = 148; continue;
                        case 92: block = 148; continue;
                    }
                case 147:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o10);
                    block = 149; continue;
                case 148:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(o10);
                case 149:
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/util/Collection;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 63;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = 2;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = ((api.J7.DeclarationDescriptorNonRoot) o0).b();
                    o1 = api.m8.OverridingUtil$c.$allocate();
                    ((api.m8.OverridingUtil$c) o1).$init(o0);
                    iA0 = api.f7.q.Y(arg1, o1);
                    return iA0;
            }
        }
    }

    /** c(LJ7/g0;LJ7/g0;LA8/g0;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 49;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 50;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 51;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).getUpperBounds();
                    o0 = api.java.util.ArrayList.$allocate();
                    arg2 = ((api.J7.TypeParameterDescriptor) arg2).getUpperBounds();
                    ((api.java.util.ArrayList) o0).$init(arg2);
                    iA1 = ((api.java.util.List) arg1).size();
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                    if (iA1 == i1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 9:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 15; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$G.class);
                    o1 = ((api.java.util.List) o0).listIterator();
                case 11:
                    i3 = ((api.java.util.ListIterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 12:
                    o3 = ((api.java.util.ListIterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
                    i3 = api.m8.OverridingUtil.d(arg2, o3, arg3);
                    if (i3 == 0) { block = 11; continue; }
                case 13:
                    ((api.java.util.ListIterator) o1).remove();
                    block = 9; continue;
                case 14:
                    return i2;
                case 15:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** d(LA8/G;LA8/G;LA8/g0;)Z */
    public static int d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 46;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 47;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 48;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    i0 = api.A8.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = api.A8.KotlinType$I.a(arg2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    iA0 = 1;
                    return iA0;
                case 9:
                    o0 = api.A8.AbstractTypeChecker$f.a;
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    arg2 = ((api.A8.KotlinType$G) arg2).M0();
                    iA0 = ((api.A8.AbstractTypeChecker$f) o0).k(arg3, arg1, arg2);
                    return iA0;
            }
        }
    }

    /** e(LJ7/a;LJ7/a;)Lm8/l$i; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.CallableDescriptor) arg1).e0();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o3 = ((api.J7.CallableDescriptor) arg2).e0();
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    arg1 = "Receiver presence mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    return arg1;
                case 7:
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    iA0 = ((api.java.util.List) arg1).size();
                    arg2 = ((api.J7.CallableDescriptor) arg2).i();
                    iA1 = ((api.java.util.List) arg2).size();
                    if (iA0 == iA1) { block = 9; continue; }
                case 8:
                    arg1 = "Value parameter number mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    return arg1;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** f(LJ7/b;Ljava/util/Set;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 18;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    i0 = ((api.J7.CallableMemberDescriptor$a) o0).isReal();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.Set) arg2).add(arg1);
                    block = 10; continue;
                case 6:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    arg1 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    api.m8.OverridingUtil.f(o0, arg2);
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No overridden descriptors found for (fake override) ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** g(LJ7/a;)Ljava/util/List; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.CallableDescriptor) arg1).e0();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J7.ValueDescriptor) o0).getType();
                    ((api.java.util.List) o1).add(o0);
                case 2:
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    o0 = ((api.J7.ValueDescriptor) o0).getType();
                    ((api.java.util.List) o1).add(o0);
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** h(LJ7/b;)LJ7/u; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 108;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    o1 = api.m8.OverridingUtil.u(o0);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    arg1 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    o3 = api.J7.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    if (arg1 != o3) { block = 11; continue; }
                case 5:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o3 = ((api.J7.MemberDescriptor) o0).k();
                    o4 = api.J7.Modality.ABSTRACT;
                    if (o3 == o4) { block = 6; continue; }
                case 8:
                    o0 = ((api.J7.MemberDescriptor) o0).getVisibility();
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 6; continue; }
                case 9:
                    return o2;
                case 10:
                    return o1;
                case 11:
                    arg1 = ((api.J7.DescriptorVisibility$u) o1).f();
                    return arg1;
            }
        }
    }

    /** i(LB8/g;LB8/e$a;)Lm8/l; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = api.m8.OverridingUtil.$allocate();
                    o1 = api.B8.KotlinTypePreparator$a.a;
                    i2 = 0;
                    o2 = null;
                    ((api.m8.OverridingUtil) o0).$init(arg2, arg1, o1, o2);
                    return o0;
            }
        }
    }

    /** j(Ljava/util/Collection;LJ7/e;Lm8/k;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 85;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 86;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 87;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    o0 = api.m8.OverridingUtil.t(arg2, arg1);
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    o4 = api.m8.OverridingUtil.n(arg1, arg2);
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o0 = api.J7.DescriptorVisibilities.h;
                case 11:
                    o5 = o0;
                    block = 13; continue;
                case 12:
                    o0 = api.J7.DescriptorVisibilities.g;
                    block = 11; continue;
                case 13:
                    o0 = api.m8.OverridingUtil$d.$allocate();
                    ((api.m8.OverridingUtil$d) o0).$init();
                    o0 = api.m8.OverridingUtil.L(arg1, o0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.J7.CallableMemberDescriptor.class);
                    o6 = api.J7.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    i7 = 0;
                    o7 = null;
                    o3 = arg2;
                    arg2 = ((api.J7.CallableMemberDescriptor) o2).C0(o3, o4, o5, o6, i7);
                    ((api.m8.OverridingStrategy$k) arg3).d(arg2, arg1);
                    ((api.m8.OverridingStrategy$k) arg3).a(arg2);
                    return;
            }
        }
    }

    /** k(LJ7/e;Ljava/util/Collection;Lm8/k;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 64;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 65;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 66;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    i0 = api.m8.OverridingUtil.b(arg2);
                    if (i0 == 0) { block = 11; continue; }
                case 7:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = api.java.util.Collections.singleton(o0);
                    api.m8.OverridingUtil.j(o0, arg1, arg3);
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init(arg2);
                case 12:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    arg2 = api.m8.VisibilityUtil.a(o0);
                    arg2 = api.m8.OverridingUtil.p(arg2, o0, arg3);
                    api.m8.OverridingUtil.j(arg2, arg1, arg3);
                    block = 12; continue;
                case 14:
                    return;
            }
        }
    }

    /** m(LB8/g;)Lm8/l; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    o0 = api.m8.OverridingUtil.$allocate();
                    o1 = api.m8.OverridingUtil.g;
                    o2 = api.B8.KotlinTypePreparator$a.a;
                    i3 = 0;
                    o3 = null;
                    ((api.m8.OverridingUtil) o0).$init(o1, arg1, o2, o3);
                    return o0;
            }
        }
    }

    /** n(Ljava/util/Collection;LJ7/e;)LJ7/E; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 88;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 89;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 5:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    i5 = 1;
                    if (i4 == 0) { block = 17; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.CallableMemberDescriptor.class);
                    o6 = api.m8.OverridingUtil$h.c;
                    o7 = ((api.J7.MemberDescriptor) o4).k();
                    i7 = ((api.java.lang.Enum) o7).ordinal();
                    i6 = ((int[]) o6)[i7];
                    if (i6 == i5) { block = 14; continue; }
                case 7:
                    i7 = 2;
                    if (i6 == i7) { block = 13; continue; }
                case 8:
                    i4 = 3;
                    if (i6 == i4) { block = 12; continue; }
                case 9:
                    i4 = 4;
                    if (i6 == i4) { block = 11; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    i3 = i5;
                    block = 5; continue;
                case 12:
                    i2 = i5;
                    block = 5; continue;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Member cannot have SEALED modality: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o4);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = api.J7.Modality.FINAL;
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    iA1 = 90;
                    api.m8.OverridingUtil.a(iA1);
                case 16:
                    return arg1;
                case 17:
                    i0 = ((api.J7.MemberDescriptor) arg2).J();
                    if (i0 == 0) { block = 21; continue; }
                case 18:
                    o0 = ((api.J7.ClassDescriptor) arg2).k();
                    o4 = api.J7.Modality.ABSTRACT;
                    if (o0 == o4) { block = 21; continue; }
                case 19:
                    o0 = ((api.J7.ClassDescriptor) arg2).k();
                    o4 = api.J7.Modality.SEALED;
                    if (o0 == o4) { block = 21; continue; }
                case 20:
                    i1 = i5;
                case 21:
                    if (i2 == 0) { block = 26; continue; }
                case 22:
                    if (i3 != 0) { block = 26; continue; }
                case 23:
                    arg1 = api.J7.Modality.OPEN;
                    if (arg1 != null) { block = 25; continue; }
                case 24:
                    iA1 = 91;
                    api.m8.OverridingUtil.a(iA1);
                case 25:
                    return arg1;
                case 26:
                    if (i2 != 0) { block = 34; continue; }
                case 27:
                    if (i3 == 0) { block = 34; continue; }
                case 28:
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.J7.ClassDescriptor) arg2).k();
                    block = 31; continue;
                case 30:
                    arg1 = api.J7.Modality.ABSTRACT;
                case 31:
                    if (arg1 != null) { block = 33; continue; }
                case 32:
                    iA1 = 92;
                    api.m8.OverridingUtil.a(iA1);
                case 33:
                    return arg1;
                case 34:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 35:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 37; continue; }
                case 36:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.CallableMemberDescriptor.class);
                    o2 = api.m8.OverridingUtil.z(o2);
                    ((api.java.util.Set) o0).addAll(o2);
                    block = 35; continue;
                case 37:
                    arg1 = api.m8.OverridingUtil.r(o0);
                    arg2 = ((api.J7.ClassDescriptor) arg2).k();
                    arg1 = api.m8.OverridingUtil.y(arg1, i1, arg2);
                    return arg1;
            }
        }
    }

    /** p(LJ7/b;Ljava/util/Queue;Lm8/k;)Ljava/util/Collection; */
    public static Object p(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 104;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 105;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 106;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    o0 = api.m8.OverridingUtil$f.$allocate();
                    ((api.m8.OverridingUtil$f) o0).$init();
                    o1 = api.m8.OverridingUtil$g.$allocate();
                    ((api.m8.OverridingUtil$g) o1).$init(arg3, arg1);
                    arg1 = api.m8.OverridingUtil.q(arg1, arg2, o0, o1);
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/Object;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object q(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 99;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 100;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 101;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 102;
                    api.m8.OverridingUtil.a(i0);
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.java.util.Collection) o0).add(arg1);
                    o1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    o1 = bridge.Runtime.cast(o1, api.J7.CallableDescriptor.class);
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 16; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.J7.CallableDescriptor.class);
                    if (arg1 != o2) { block = 12; continue; }
                case 11:
                    ((api.java.util.Iterator) arg2).remove();
                    block = 9; continue;
                case 12:
                    o3 = api.m8.OverridingUtil.x(o1, o3);
                    o4 = api.m8.OverridingUtil$i$a.OVERRIDABLE;
                    if (o3 != o4) { block = 14; continue; }
                case 13:
                    ((api.java.util.Collection) o0).add(o2);
                    ((api.java.util.Iterator) arg2).remove();
                    block = 9; continue;
                case 14:
                    o4 = api.m8.OverridingUtil$i$a.CONFLICT;
                    if (o3 != o4) { block = 9; continue; }
                case 15:
                    ((api.kotlin.jvm.functions.Function1) arg4).invoke(o2);
                    ((api.java.util.Iterator) arg2).remove();
                    block = 9; continue;
                case 16:
                    return o0;
            }
        }
    }

    /** r(Ljava/util/Set;)Ljava/util/Set; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.Set) arg1).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.DeclarationDescriptor.class);
                    o0 = api.q8.DescriptorUtils.p(o0);
                    i0 = api.q8.DescriptorUtils.v(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o1 = api.m8.OverridingUtil$b.$allocate();
                    ((api.m8.OverridingUtil$b) o1).$init();
                    i2 = 0;
                    o2 = null;
                    arg1 = api.m8.OverridingUtil.s(arg1, i0, o2, o1);
                    return arg1;
            }
        }
    }

    /** s(Ljava/util/Set;ZLt7/a;Lkotlin/jvm/functions/Function2;)Ljava/util/Set; */
    public static Object s(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 10;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = ((api.java.util.Set) arg1).size();
                    i1 = 1;
                    if (i0 > i1) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    ((api.t7.Functions$a) arg3).invoke();
                case 10:
                    o3 = ((api.java.util.Set) o0).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = ((api.kotlin.jvm.functions.Function2) arg4).invoke(o2, o4);
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.J7.CallableDescriptor.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.J7.CallableDescriptor.class);
                    i6 = api.m8.OverridingUtil.J(o5, o4, arg2, i1);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    ((api.java.util.Iterator) o3).remove();
                    block = 11; continue;
                case 14:
                    i4 = api.m8.OverridingUtil.J(o4, o5, arg2, i1);
                    if (i4 == 0) { block = 11; continue; }
                case 15:
                    block = 7; continue;
                case 16:
                    ((api.java.util.Set) o0).add(o2);
                    block = 7; continue;
                case 17:
                    return o0;
            }
        }
    }

    /** t(LJ7/e;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 96;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 97;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = api.m8.OverridingUtil$e.$allocate();
                    ((api.m8.OverridingUtil$e) o0).$init(arg1);
                    arg1 = api.f7.q.h0(arg2, o0);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = 98;
                    api.m8.OverridingUtil.a(iA1);
                case 6:
                    return arg1;
            }
        }
    }

    /** u(Ljava/util/Collection;)LJ7/u; */
    public static Object u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 109;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.J7.DescriptorVisibilities.l;
                    return arg1;
                case 4:
                    o0 = ((api.java.util.Collection) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = o1;
                case 6:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.CallableMemberDescriptor.class);
                    o3 = ((api.J7.MemberDescriptor) o3).getVisibility();
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = o3;
                    block = 6; continue;
                case 9:
                    o4 = api.J7.DescriptorVisibilities.d(o3, o2);
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    if (i4 <= 0) { block = 6; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    if (o2 != null) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 16:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = ((api.J7.MemberDescriptor) o0).getVisibility();
                    o0 = api.J7.DescriptorVisibilities.d(o2, o0);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 >= 0) { block = 16; continue; }
                case 19:
                    return o1;
                case 20:
                    return o2;
            }
        }
    }

    /** w(LJ7/a;LJ7/a;)Lm8/l$i; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 40;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 41;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i1 = (arg2 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    i1 = (arg1 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i2 = (arg2 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    arg1 = "Member kind mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    return arg1;
                case 9:
                    if (i0 != 0) { block = 13; continue; }
                case 10:
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "This type of CallableDescriptor cannot be checked for overridability: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 13:
                    o0 = ((api.J7.Named) arg1).getName();
                    o1 = ((api.J7.Named) arg2).getName();
                    i0 = ((api.i8.Name) o0).$equals(o1);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    arg1 = "Name mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    return arg1;
                case 15:
                    arg1 = api.m8.OverridingUtil.e(arg1, arg2);
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    return arg1;
                case 17:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** x(LJ7/a;LJ7/a;)Lm8/l$i$a; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m8.OverridingUtil.f;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.m8.OverridingUtil) o0).D(arg2, arg1, o1);
                    o2 = ((api.m8.OverridingUtil$i) o2).c();
                    arg1 = ((api.m8.OverridingUtil) o0).D(arg1, arg2, o1);
                    arg1 = ((api.m8.OverridingUtil$i) arg1).c();
                    arg2 = api.m8.OverridingUtil$i$a.OVERRIDABLE;
                    if (o2 != arg2) { block = 3; continue; }
                case 1:
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg2 = api.m8.OverridingUtil$i$a.CONFLICT;
                    if (o2 == arg2) { block = 7; continue; }
                case 4:
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = api.m8.OverridingUtil$i$a.INCOMPATIBLE;
                case 7:
                    return arg2;
            }
        }
    }

    /** y(Ljava/util/Collection;ZLJ7/E;)LJ7/E; */
    public static Object y(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 93;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 94;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = api.J7.Modality.ABSTRACT;
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.CallableMemberDescriptor.class);
                    if (arg2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.J7.MemberDescriptor) o1).k();
                    o3 = api.J7.Modality.ABSTRACT;
                    if (o2 != o3) { block = 9; continue; }
                case 8:
                    o1 = arg3;
                    block = 10; continue;
                case 9:
                    o1 = ((api.J7.MemberDescriptor) o1).k();
                case 10:
                    i2 = ((api.java.lang.Enum) o1).compareTo(o0);
                    if (i2 >= 0) { block = 5; continue; }
                case 11:
                    o0 = o1;
                    block = 5; continue;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    iA0 = 95;
                    api.m8.OverridingUtil.a(iA0);
                case 14:
                    return o0;
            }
        }
    }

    /** z(LJ7/b;)Ljava/util/Set; */
    public static Object z(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    api.m8.OverridingUtil.f(arg1, o0);
                    return o0;
            }
        }
    }

    /** D(LJ7/a;LJ7/a;LJ7/e;)Lm8/l$i; */
    public static Object D(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.m8.OverridingUtil) self).E(arg1, arg2, arg3, i0);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA2 = 21;
                    api.m8.OverridingUtil.a(iA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** E(LJ7/a;LJ7/a;LJ7/e;Z)Lm8/l$i; */
    public static Object E(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 22;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 23;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    oA4 = ((api.m8.OverridingUtil) self).F(arg1, arg2, arg4);
                    o0 = ((api.m8.OverridingUtil$i) oA4).c();
                    o1 = api.m8.OverridingUtil$i$a.OVERRIDABLE;
                    i2 = 1;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    i0 = i2;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = api.m8.OverridingUtil.e;
                    o1 = ((api.java.util.List) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    o4 = "External condition failed";
                    o5 = "External condition";
                    i6 = 3;
                    i7 = 2;
                    if (i3 == 0) { block = 25; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.m8.ExternalOverridabilityCondition.class);
                    o8 = ((api.m8.ExternalOverridabilityCondition) o3).a();
                    o9 = api.m8.ExternalOverridabilityCondition$a.CONFLICTS_ONLY;
                    if (o8 != o9) { block = 11; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o8 = ((api.m8.ExternalOverridabilityCondition) o3).a();
                    o9 = api.m8.ExternalOverridabilityCondition$a.SUCCESS_ONLY;
                    if (o8 != o9) { block = 14; continue; }
                case 13:
                    block = 8; continue;
                case 14:
                    o3 = ((api.m8.ExternalOverridabilityCondition) o3).b(arg1, arg2, arg3);
                    o8 = api.m8.OverridingUtil$h.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o8)[i3];
                    if (i3 == i2) { block = 24; continue; }
                case 15:
                    if (i3 == i7) { block = 21; continue; }
                case 16:
                    if (i3 == i6) { block = 18; continue; }
                case 17:
                    block = 8; continue;
                case 18:
                    arg1 = api.m8.OverridingUtil$i.d(o5);
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    iA2 = 25;
                    api.m8.OverridingUtil.a(iA2);
                case 20:
                    return arg1;
                case 21:
                    arg1 = api.m8.OverridingUtil$i.b(o4);
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    iA2 = 24;
                    api.m8.OverridingUtil.a(iA2);
                case 23:
                    return arg1;
                case 24:
                    i0 = i2;
                    block = 8; continue;
                case 25:
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    return oA4;
                case 27:
                    oA4 = api.m8.OverridingUtil.e;
                    oA4 = ((api.java.util.List) oA4).iterator();
                case 28:
                    i0 = ((api.java.util.Iterator) oA4).hasNext();
                    if (i0 == 0) { block = 42; continue; }
                case 29:
                    o0 = ((api.java.util.Iterator) oA4).next();
                    o0 = bridge.Runtime.cast(o0, api.m8.ExternalOverridabilityCondition.class);
                    o1 = ((api.m8.ExternalOverridabilityCondition) o0).a();
                    o3 = api.m8.ExternalOverridabilityCondition$a.CONFLICTS_ONLY;
                    if (o1 == o3) { block = 31; continue; }
                case 30:
                    block = 28; continue;
                case 31:
                    o1 = ((api.m8.ExternalOverridabilityCondition) o0).b(arg1, arg2, arg3);
                    o3 = api.m8.OverridingUtil$h.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                    if (i1 == i2) { block = 41; continue; }
                case 32:
                    if (i1 == i7) { block = 38; continue; }
                case 33:
                    if (i1 == i6) { block = 35; continue; }
                case 34:
                    block = 28; continue;
                case 35:
                    arg1 = api.m8.OverridingUtil$i.d(o5);
                    if (arg1 != null) { block = 37; continue; }
                case 36:
                    iA2 = 28;
                    api.m8.OverridingUtil.a(iA2);
                case 37:
                    return arg1;
                case 38:
                    arg1 = api.m8.OverridingUtil$i.b(o4);
                    if (arg1 != null) { block = 40; continue; }
                case 39:
                    iA2 = 27;
                    api.m8.OverridingUtil.a(iA2);
                case 40:
                    return arg1;
                case 41:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Contract violation in ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.java.lang.Object) o0).$getClass();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " condition. It\'s not supposed to end with success";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 42:
                    arg1 = api.m8.OverridingUtil$i.e();
                    if (arg1 != null) { block = 44; continue; }
                case 43:
                    iA2 = 29;
                    api.m8.OverridingUtil.a(iA2);
                case 44:
                    return arg1;
            }
        }
    }

    /** F(LJ7/a;LJ7/a;Z)Lm8/l$i; */
    public static Object F(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 30;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 31;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    o0 = api.m8.OverridingUtil.w(arg1, arg2);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = api.m8.OverridingUtil.g(arg1);
                    o1 = api.m8.OverridingUtil.g(arg2);
                    o2 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    o3 = ((api.J7.CallableDescriptor) arg2).getTypeParameters();
                    i4 = ((api.java.util.List) o2).size();
                    i5 = ((api.java.util.List) o3).size();
                    i6 = 0;
                    o6 = null;
                    if (i4 == i5) { block = 16; continue; }
                case 7:
                    iA1 = ((api.java.util.List) o0).size();
                    arg2 = "Type parameter number mismatch";
                    if (i6 >= iA1) { block = 13; continue; }
                case 8:
                    arg1 = api.B8.KotlinTypeChecker.a;
                    oA3 = ((api.java.util.List) o0).get(i6);
                    oA3 = bridge.Runtime.cast(oA3, api.A8.KotlinType$G.class);
                    o2 = ((api.java.util.List) o1).get(i6);
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    iA1 = ((api.B8.KotlinTypeChecker) arg1).c(oA3, o2);
                    if (iA1 != 0) { block = 12; continue; }
                case 9:
                    arg1 = api.m8.OverridingUtil$i.d(arg2);
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    iA2 = 33;
                    api.m8.OverridingUtil.a(iA2);
                case 11:
                    return arg1;
                case 12:
                    i6 = i6 + 1;
                    block = 7; continue;
                case 13:
                    arg1 = api.m8.OverridingUtil$i.b(arg2);
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    iA2 = 34;
                    api.m8.OverridingUtil.a(iA2);
                case 15:
                    return arg1;
                case 16:
                    o4 = ((api.m8.OverridingUtil) self).l(o2, o3);
                    i5 = i6;
                case 17:
                    i7 = ((api.java.util.List) o2).size();
                    if (i5 >= i7) { block = 23; continue; }
                case 18:
                    o7 = ((api.java.util.List) o2).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.J7.TypeParameterDescriptor.class);
                    o8 = ((api.java.util.List) o3).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.J7.TypeParameterDescriptor.class);
                    i7 = api.m8.OverridingUtil.c(o7, o8, o4);
                    if (i7 != 0) { block = 22; continue; }
                case 19:
                    arg1 = "Type parameter bounds mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    if (arg1 != null) { block = 21; continue; }
                case 20:
                    iA2 = 35;
                    api.m8.OverridingUtil.a(iA2);
                case 21:
                    return arg1;
                case 22:
                    i5 = i5 + 1;
                    block = 17; continue;
                case 23:
                    i2 = ((api.java.util.List) o0).size();
                    if (i6 >= i2) { block = 29; continue; }
                case 24:
                    o2 = ((api.java.util.List) o0).get(i6);
                    o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
                    o3 = ((api.java.util.List) o1).get(i6);
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
                    i2 = api.m8.OverridingUtil.d(o2, o3, o4);
                    if (i2 != 0) { block = 28; continue; }
                case 25:
                    arg1 = "Value parameter type mismatch";
                    arg1 = api.m8.OverridingUtil$i.d(arg1);
                    if (arg1 != null) { block = 27; continue; }
                case 26:
                    iA2 = 36;
                    api.m8.OverridingUtil.a(iA2);
                case 27:
                    return arg1;
                case 28:
                    i6 = i6 + 1;
                    block = 23; continue;
                case 29:
                    i0 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 35; continue; }
                case 30:
                    i0 = (arg2 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 35; continue; }
                case 31:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.FunctionDescriptor.class);
                    i0 = ((api.J7.FunctionDescriptor) o0).isSuspend();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.J7.FunctionDescriptor.class);
                    i1 = ((api.J7.FunctionDescriptor) o1).isSuspend();
                    if (i0 == i1) { block = 35; continue; }
                case 32:
                    arg1 = "Incompatible suspendability";
                    arg1 = api.m8.OverridingUtil$i.b(arg1);
                    if (arg1 != null) { block = 34; continue; }
                case 33:
                    iA2 = 37;
                    api.m8.OverridingUtil.a(iA2);
                case 34:
                    return arg1;
                case 35:
                    if (arg3 == 0) { block = 45; continue; }
                case 36:
                    arg1 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    arg2 = ((api.J7.CallableDescriptor) arg2).getReturnType();
                    if (arg1 == null) { block = 45; continue; }
                case 37:
                    if (arg2 == null) { block = 45; continue; }
                case 38:
                    arg3 = api.A8.KotlinType$I.a(arg2);
                    if (arg3 == 0) { block = 41; continue; }
                case 39:
                    arg3 = api.A8.KotlinType$I.a(arg1);
                    if (arg3 == 0) { block = 41; continue; }
                case 40:
                    block = 45; continue;
                case 41:
                    oA3 = api.A8.AbstractTypeChecker$f.a;
                    arg2 = ((api.A8.KotlinType$G) arg2).M0();
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    iA1 = ((api.A8.AbstractTypeChecker$f) oA3).r(o4, arg2, arg1);
                    if (iA1 != 0) { block = 45; continue; }
                case 42:
                    arg1 = "Return type mismatch";
                    arg1 = api.m8.OverridingUtil$i.b(arg1);
                    if (arg1 != null) { block = 44; continue; }
                case 43:
                    iA2 = 38;
                    api.m8.OverridingUtil.a(iA2);
                case 44:
                    return arg1;
                case 45:
                    arg1 = api.m8.OverridingUtil$i.e();
                    if (arg1 != null) { block = 47; continue; }
                case 46:
                    iA2 = 39;
                    api.m8.OverridingUtil.a(iA2);
                case 47:
                    return arg1;
            }
        }
    }

    /** l(Ljava/util/List;Ljava/util/List;)LA8/g0; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 42;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 43;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = api.m8.OverridingUtilTypeSystemContext.$allocate();
                    o4 = ((api.m8.OverridingUtil) self).c;
                    o5 = ((api.m8.OverridingUtil) self).a;
                    o6 = ((api.m8.OverridingUtil) self).b;
                    o7 = ((api.m8.OverridingUtil) self).d;
                    i3 = 0;
                    o3 = null;
                    o2 = arg1;
                    ((api.m8.OverridingUtilTypeSystemContext) o2).$init(o3, o4, o5, o6, o7);
                    arg1 = ((api.m8.OverridingUtilTypeSystemContext) arg1).I0(i1, i1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA2 = 44;
                    api.m8.OverridingUtil.a(iA2);
                case 7:
                    return arg1;
                case 8:
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    i0 = 0;
                    o0 = null;
                case 9:
                    i2 = ((api.java.util.List) arg1).size();
                    if (i0 >= i2) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.List) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.J7.TypeParameterDescriptor.class);
                    o2 = ((api.J7.TypeParameterDescriptor) o2).h();
                    o4 = ((api.java.util.List) arg2).get(i0);
                    o4 = bridge.Runtime.cast(o4, api.J7.TypeParameterDescriptor.class);
                    o4 = ((api.J7.TypeParameterDescriptor) o4).h();
                    ((api.java.util.Map) o3).put(o2, o4);
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    arg1 = api.m8.OverridingUtilTypeSystemContext.$allocate();
                    o4 = ((api.m8.OverridingUtil) self).c;
                    o5 = ((api.m8.OverridingUtil) self).a;
                    o6 = ((api.m8.OverridingUtil) self).b;
                    o7 = ((api.m8.OverridingUtil) self).d;
                    o2 = arg1;
                    ((api.m8.OverridingUtilTypeSystemContext) o2).$init(o3, o4, o5, o6, o7);
                    arg1 = ((api.m8.OverridingUtilTypeSystemContext) arg1).I0(i1, i1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    iA2 = 45;
                    api.m8.OverridingUtil.a(iA2);
                case 13:
                    return arg1;
            }
        }
    }

    /** o(LJ7/b;Ljava/util/Collection;LJ7/e;Lm8/k;)Ljava/util/Collection; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 59;
                    api.m8.OverridingUtil.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 60;
                    api.m8.OverridingUtil.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 61;
                    api.m8.OverridingUtil.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 62;
                    api.m8.OverridingUtil.a(i0);
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg2).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = api.K8.SmartSet.a();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 19; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.CallableMemberDescriptor.class);
                    o3 = ((api.m8.OverridingUtil) self).D(o2, arg1, arg3);
                    o3 = ((api.m8.OverridingUtil$i) o3).c();
                    i4 = 0;
                    o4 = null;
                    i4 = api.m8.OverridingUtil.I(arg1, o2, i4);
                    o5 = api.m8.OverridingUtil$h.b;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o5)[i3];
                    i5 = 1;
                    if (i3 == i5) { block = 16; continue; }
                case 11:
                    i5 = 2;
                    if (i3 == i5) { block = 13; continue; }
                case 12:
                    block = 9; continue;
                case 13:
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    ((api.m8.OverridingStrategy$k) arg4).c(o2, arg1);
                case 15:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 16:
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    ((api.java.util.Collection) o1).add(o2);
                case 18:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 19:
                    ((api.m8.OverridingStrategy$k) arg4).d(arg1, o1);
                    return o0;
            }
        }
    }

    /** v(Li8/f;Ljava/util/Collection;Ljava/util/Collection;LJ7/e;Lm8/k;)V */
    public static void v(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 52;
                    api.m8.OverridingUtil.a(iA1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = 53;
                    api.m8.OverridingUtil.a(iA1);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    iA1 = 54;
                    api.m8.OverridingUtil.a(iA1);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    iA1 = 55;
                    api.m8.OverridingUtil.a(iA1);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    iA1 = 56;
                    api.m8.OverridingUtil.a(iA1);
                case 10:
                    arg1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg1).$init(arg2);
                    arg3 = ((api.java.util.Collection) arg3).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = ((api.m8.OverridingUtil) self).o(o0, arg2, arg4, arg5);
                    ((api.java.util.Collection) arg1).removeAll(o0);
                    block = 11; continue;
                case 13:
                    api.m8.OverridingUtil.k(arg4, arg1, arg5);
                    return;
            }
        }
    }
}
