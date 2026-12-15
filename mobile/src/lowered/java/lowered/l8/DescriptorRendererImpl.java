package lowered.l8;

/** DescriptorRendererImpl.kt (l8.d) */
public final class DescriptorRendererImpl {
    /** Ll8/g; */
    public Object l;
    /** Le7/g; */
    public Object m;

    /** <init>(Ll8/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.l8.c) self).$init();
        ((api.l8.DescriptorRendererImpl) self).l = arg1;
        ((api.l8.DescriptorRendererOptionsImpl) arg1).l0();
        arg1 = api.l8.DescriptorRendererImpl$d.$allocate();
        ((api.l8.DescriptorRendererImpl$d) arg1).$init(self);
        arg1 = api.e7.h.b(arg1);
        ((api.l8.DescriptorRendererImpl) self).m = arg1;
        return;
    }

    /** A(Ll8/d;LJ7/e;Ljava/lang/StringBuilder;)V */
    public static void A(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).W0(arg2, arg3);
        return;
    }

    /** B(Ll8/d;LJ7/l;Ljava/lang/StringBuilder;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).b1(arg2, arg3);
        return;
    }

    /** C(Ll8/d;LJ7/y;Ljava/lang/StringBuilder;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).h1(arg2, arg3);
        return;
    }

    /** D(Ll8/d;LJ7/m;Ljava/lang/StringBuilder;Z)V */
    public static void D(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).r1(arg2, arg3, arg4);
        return;
    }

    /** E(Ll8/d;LJ7/L;Ljava/lang/StringBuilder;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).v1(arg2, arg3);
        return;
    }

    /** F(Ll8/d;LJ7/Q;Ljava/lang/StringBuilder;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).x1(arg2, arg3);
        return;
    }

    /** G(Ll8/d;LJ7/V;Ljava/lang/StringBuilder;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).z1(arg2, arg3);
        return;
    }

    /** H(Ll8/d;LJ7/f0;Ljava/lang/StringBuilder;)V */
    public static void H(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).H1(arg2, arg3);
        return;
    }

    /** I(Ll8/d;LJ7/g0;Ljava/lang/StringBuilder;Z)V */
    public static void I(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).M1(arg2, arg3, arg4);
        return;
    }

    /** J(Ll8/d;LJ7/k0;ZLjava/lang/StringBuilder;Z)V */
    public static void J(Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).R1(arg2, arg3, arg4, arg5);
        return;
    }

    /** L1(Ll8/d;Ljava/lang/StringBuilder;LA8/G;LA8/h0;ILjava/lang/Object;)V */
    public static void L1(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.A8.KotlinType$G) arg3).J0();
                case 2:
                    ((api.l8.DescriptorRendererImpl) arg1).K1(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** Q1(Ll8/d;LJ7/l0;Ljava/lang/StringBuilder;ZILjava/lang/Object;)V */
    public static void Q1(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    ((api.l8.DescriptorRendererImpl) arg1).P1(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** U0(Ll8/d;Ljava/lang/StringBuilder;LK7/a;LK7/e;ILjava/lang/Object;)V */
    public static void U0(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg4 = null;
                case 2:
                    ((api.l8.DescriptorRendererImpl) arg1).T0(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** z(Ll8/d;LJ7/U;Ljava/lang/StringBuilder;)V */
    public static void z(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.l8.DescriptorRendererImpl) arg1).Q0(arg2, arg3);
        return;
    }

    /** A0()Z */
    public static int A0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).c0();
        return i0;
    }

    /** A1(LJ7/V;Ljava/lang/StringBuilder;)V */
    public static void A1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.ANNOTATIONS;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg2;
                    o3 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o1, o2, o3, o4, i5, o6);
                    o0 = ((api.J7.PropertyDescriptor) arg1).i0();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.K7.AnnotationUseSiteTarget.FIELD;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, o0, o1);
                case 4:
                    o0 = ((api.J7.PropertyDescriptor) arg1).f0();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.K7.AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, o0, o1);
                case 6:
                    o0 = ((api.l8.DescriptorRendererImpl) self).k0();
                    o1 = api.l8.DescriptorRenderer$l.NONE;
                    if (o0 != o1) { block = 11; continue; }
                case 7:
                    o0 = ((api.J7.PropertyDescriptor) arg1).getGetter();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = api.K7.AnnotationUseSiteTarget.PROPERTY_GETTER;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, o0, o1);
                case 9:
                    arg1 = ((api.J7.PropertyDescriptor) arg1).getSetter();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o0 = api.K7.AnnotationUseSiteTarget.PROPERTY_SETTER;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, arg1, o0);
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    o0 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.f7.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ValueParameterDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    o0 = api.K7.AnnotationUseSiteTarget.SETTER_PARAMETER;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, arg1, o0);
                case 11:
                    return;
            }
        }
    }

    /** B0()Z */
    public static int B0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).d0();
        return i0;
    }

    /** B1(LJ7/a;Ljava/lang/StringBuilder;)V */
    public static void B1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.K7.AnnotationUseSiteTarget.RECEIVER;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, arg1, o0);
                    arg1 = ((api.J7.ValueDescriptor) arg1).getType();
                    o0 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).f1(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 2:
                    return;
            }
        }
    }

    /** C0()Ll8/c$l; */
    public static Object C0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).e0();
        return o0;
    }

    /** C1(LJ7/a;Ljava/lang/StringBuilder;)V */
    public static void C1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).l0();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = " on ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.J7.ValueDescriptor) arg1).getType();
                    o0 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).w(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 4:
                    return;
            }
        }
    }

    /** D0()Z */
    public static int D0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).f0();
        return i0;
    }

    /** D1(Ljava/lang/StringBuilder;LA8/O;)V */
    public static void D1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.TypeUtils.b;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o0);
                    o1 = "???";
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    i0 = api.A8.TypeUtils.k(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    i0 = api.C8.ErrorUtils.o(arg2);
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    i0 = ((api.l8.DescriptorRendererImpl) self).A0();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.A8.KotlinType$G) arg2).J0();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.C8.ErrorTypeConstructor.class);
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.C8.ErrorTypeConstructor) arg2).d(i0);
                    arg2 = ((api.l8.DescriptorRendererImpl) self).e1(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    block = 7; continue;
                case 6:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 7:
                    return;
                case 8:
                    i0 = api.A8.KotlinType$I.a(arg2);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.l8.DescriptorRendererImpl) self).d1(arg1, arg2);
                    return;
                case 10:
                    i0 = ((api.l8.DescriptorRendererImpl) self).W1(arg2);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    ((api.l8.DescriptorRendererImpl) self).i1(arg1, arg2);
                    block = 13; continue;
                case 12:
                    ((api.l8.DescriptorRendererImpl) self).d1(arg1, arg2);
                case 13:
                    return;
                case 14:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    return;
            }
        }
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).g0();
        return i0;
    }

    /** E1(Ljava/lang/StringBuilder;)V */
    public static void E1(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuilder) arg1).length();
                    i1 = 32;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    i0 = ((api.java.lang.StringBuilder) arg1).charAt(i0);
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                case 3:
                    return;
            }
        }
    }

    /** F0()Z */
    public static int F0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).h0();
        return i0;
    }

    /** F1(LJ7/e;Ljava/lang/StringBuilder;)V */
    public static void F1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).H0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.J7.ClassDescriptor) arg1).r();
                    i0 = api.G7.KotlinBuiltIns.n0(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).h();
                    o0 = ((api.A8.TypeConstructor) arg1).p();
                    arg1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    if (iA1 != 0) { block = 9; continue; }
                case 5:
                    iA1 = ((api.java.util.Collection) o0).size();
                    i1 = 1;
                    if (iA1 != i1) { block = 8; continue; }
                case 6:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
                    iA1 = api.G7.KotlinBuiltIns.b0(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.l8.DescriptorRendererImpl) self).E1(arg2);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    o7 = api.l8.DescriptorRendererImpl$f.$allocate();
                    ((api.l8.DescriptorRendererImpl$f) o7).$init(self);
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = arg2;
                    api.f7.q.s0(o0, o1, o2, o3, o4, i5, o6, o7, i8, o9);
                case 9:
                    return;
            }
        }
    }

    /** G0()Z */
    public static int G0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).i0();
        return i0;
    }

    /** G1(LJ7/y;Ljava/lang/StringBuilder;)V */
    public static void G1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        iA1 = ((api.J7.FunctionDescriptor) arg1).isSuspend();
        o0 = "suspend";
        ((api.l8.DescriptorRendererImpl) self).q1(arg2, iA1, o0);
        return;
    }

    /** H0()Z */
    public static int H0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).j0();
        return i0;
    }

    /** H1(LJ7/f0;Ljava/lang/StringBuilder;)V */
    public static void H1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 2;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg2;
        o2 = arg1;
        api.l8.DescriptorRendererImpl.U0(o0, o1, o2, o3, i4, o5);
        o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
        o1 = "getVisibility(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.l8.DescriptorRendererImpl) self).U1(o0, arg2);
        ((api.l8.DescriptorRendererImpl) self).m1(arg1, arg2);
        o0 = "typealias";
        o0 = ((api.l8.DescriptorRendererImpl) self).k1(o0);
        ((api.java.lang.StringBuilder) arg2).append(o0);
        o0 = " ";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        i0 = 1;
        ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i0);
        o0 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).t();
        o1 = "getDeclaredTypeParameters(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i1 = 0;
        o1 = null;
        ((api.l8.DescriptorRendererImpl) self).O1(o0, arg2, i1);
        ((api.l8.DescriptorRendererImpl) self).V0(arg1, arg2);
        o0 = " = ";
        ((api.java.lang.StringBuilder) arg2).append(o0);
        arg1 = ((api.J7.TypeAliasDescriptor) arg1).a0();
        arg1 = ((api.l8.DescriptorRendererImpl) self).w(arg1);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        return;
    }

    /** I0()Z */
    public static int I0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).k0();
        return i0;
    }

    /** I1(Ljava/util/List;)Ljava/lang/String; */
    public static Object I1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeArguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.l8.DescriptorRendererImpl) self).N0();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.l8.DescriptorRendererImpl) self).L(o0, arg1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).J0();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** J0()Ljava/lang/String; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ">";
        o0 = ((api.l8.DescriptorRendererImpl) self).N(o0);
        return o0;
    }

    /** J1(LA8/h0;)Ljava/lang/String; */
    public static Object J1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.TypeConstructor) arg1).r();
                    i1 = (o0 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = (o0 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.l8.DescriptorRendererImpl) self).Y0(o0);
                    block = 10; continue;
                case 6:
                    if (o0 != null) { block = 11; continue; }
                case 7:
                    i0 = (arg1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.IntersectionTypeConstructor.class);
                    o0 = api.l8.DescriptorRendererImpl$g.e;
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).f(o0);
                    block = 10; continue;
                case 9:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                case 10:
                    return arg1;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected classifier: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** K(Ljava/lang/StringBuilder;LJ7/m;)V */
    public static void K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 13; continue; }
                case 1:
                    i0 = (arg2 instanceof api.J7.PackageViewDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = ((api.J7.DeclarationDescriptor) arg2).b();
                    if (o0 == null) { block = 13; continue; }
                case 4:
                    i1 = (o0 instanceof api.J7.ModuleDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 13; continue; }
                case 5:
                    o1 = " ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o2 = "defined in";
                    o2 = ((api.l8.DescriptorRendererImpl) self).n1(o2);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o2 = api.m8.DescriptorUtils.m(o0);
                    o3 = "getFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = ((api.i8.FqNameUnsafe) o2).e();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o2 = "root package";
                    block = 8; continue;
                case 7:
                    o2 = ((api.l8.DescriptorRendererImpl) self).u(o2);
                case 8:
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i2 = ((api.l8.DescriptorRendererImpl) self).F0();
                    if (i2 == 0) { block = 13; continue; }
                case 9:
                    i0 = (o0 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    i0 = (arg2 instanceof api.J7.DeclarationDescriptorWithSource ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.J7.DeclarationDescriptorWithSource.class);
                    arg2 = ((api.J7.DeclarationDescriptorWithSource) arg2).getSource();
                    arg2 = ((api.J7.SourceElement) arg2).a();
                    arg2 = ((api.J7.c0) arg2).getName();
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o0 = "in file";
                    o0 = ((api.l8.DescriptorRendererImpl) self).n1(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 13:
                    return;
            }
        }
    }

    /** K0(LA8/G;)Z */
    public static int K0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.G7.g.r(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    iA1 = ((api.K7.Annotations$g) arg1).isEmpty();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** K1(Ljava/lang/StringBuilder;LA8/G;LA8/h0;)V */
    public static void K1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J7.h0.a(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.l8.DescriptorRendererImpl) self).J1(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.A8.KotlinType$G) arg2).H0();
                    arg2 = ((api.l8.DescriptorRendererImpl) self).I1(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 2:
                    ((api.l8.DescriptorRendererImpl) self).y1(arg1, o0);
                    return;
            }
        }
    }

    /** L(Ljava/lang/StringBuilder;Ljava/util/List;)V */
    public static void L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o7 = api.l8.DescriptorRendererImpl$c.$allocate();
        ((api.l8.DescriptorRendererImpl$c) o7).$init(self);
        i8 = 60;
        i9 = 0;
        o9 = null;
        o2 = ", ";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = arg2;
        o1 = arg1;
        api.f7.q.s0(o0, o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return;
    }

    /** L0(LJ7/D;)LJ7/E; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = ((api.J7.ClassDescriptor) arg1).j();
                    o0 = api.J7.ClassKind.INTERFACE;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    arg1 = api.J7.Modality.ABSTRACT;
                    block = 4; continue;
                case 3:
                    arg1 = api.J7.Modality.FINAL;
                case 4:
                    return arg1;
                case 5:
                    o0 = ((api.J7.DeclarationDescriptorNonRoot) arg1).b();
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.J7.Modality.FINAL;
                    return arg1;
                case 10:
                    i1 = (arg1 instanceof api.J7.CallableMemberDescriptor ? 1 : 0);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    arg1 = api.J7.Modality.FINAL;
                    return arg1;
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.CallableMemberDescriptor.class);
                    o1 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    o2 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.J7.ClassDescriptor) o0).k();
                    o2 = api.J7.Modality.FINAL;
                    if (o1 == o2) { block = 15; continue; }
                case 14:
                    arg1 = api.J7.Modality.OPEN;
                    return arg1;
                case 15:
                    o0 = ((api.J7.ClassDescriptor) o0).j();
                    o1 = api.J7.ClassKind.INTERFACE;
                    if (o0 != o1) { block = 20; continue; }
                case 16:
                    o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
                    o1 = api.J7.DescriptorVisibilities.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    arg1 = ((api.J7.MemberDescriptor) arg1).k();
                    o0 = api.J7.Modality.ABSTRACT;
                    if (arg1 != o0) { block = 19; continue; }
                case 18:
                    block = 21; continue;
                case 19:
                    o0 = api.J7.Modality.OPEN;
                    block = 21; continue;
                case 20:
                    o0 = api.J7.Modality.FINAL;
                case 21:
                    return o0;
            }
        }
    }

    /** M()Ljava/lang/String; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRendererImpl$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = "&rarr;";
                    block = 5; continue;
                case 3:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    o0 = "->";
                    o0 = ((api.l8.DescriptorRendererImpl) self).N(o0);
                case 5:
                    return o0;
            }
        }
    }

    /** M0(LK7/c;)Z */
    public static int M0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.K7.AnnotationDescriptor) arg1).d();
        o0 = api.G7.StandardNames$a.E;
        iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
        return iA1;
    }

    /** M1(LJ7/g0;Ljava/lang/StringBuilder;Z)V */
    public static void M1(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.l8.DescriptorRendererImpl) self).N0();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "/*";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = ((api.J7.TypeParameterDescriptor) arg1).f();
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    o0 = "*/ ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 4:
                    i0 = ((api.J7.TypeParameterDescriptor) arg1).D();
                    o1 = "reified";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, o1);
                    o0 = ((api.J7.TypeParameterDescriptor) arg1).n();
                    o0 = ((api.A8.Variance) o0).getLabel();
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    i1 = i3;
                    block = 7; continue;
                case 6:
                    i1 = i2;
                case 7:
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o0);
                    i8 = 2;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    o5 = arg2;
                    o6 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o4, o5, o6, o7, i8, o9);
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, arg3);
                    o0 = ((api.J7.TypeParameterDescriptor) arg1).getUpperBounds();
                    i0 = ((api.java.util.List) o0).size();
                    o1 = " : ";
                    if (i0 <= i3) { block = 9; continue; }
                case 8:
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    if (i0 != i3) { block = 12; continue; }
                case 10:
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).getUpperBounds();
                    arg1 = ((api.java.util.List) arg1).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
                    i0 = api.G7.KotlinBuiltIns.j0(arg1);
                    if (i0 != 0) { block = 21; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).w(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    block = 21; continue;
                case 12:
                    if (arg3 == 0) { block = 21; continue; }
                case 13:
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).getUpperBounds();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    i4 = api.G7.KotlinBuiltIns.j0(o0);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    block = 14; continue;
                case 17:
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    block = 20; continue;
                case 19:
                    o3 = " & ";
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                case 20:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.l8.DescriptorRendererImpl) self).w(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i3 = i2;
                    block = 14; continue;
                case 21:
                    if (arg3 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.l8.DescriptorRendererImpl) self).J0();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 23:
                    return;
            }
        }
    }

    /** N(Ljava/lang/String;)Ljava/lang/String; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).y0();
        arg1 = ((api.l8.DescriptorRenderer$m) o0).escape(arg1);
        return arg1;
    }

    /** N0()Ljava/lang/String; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null;
        o0 = "<";
        o0 = ((api.l8.DescriptorRendererImpl) self).N(o0);
        return o0;
    }

    /** N1(Ljava/lang/StringBuilder;Ljava/util/List;)V */
    public static void N1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.TypeParameterDescriptor.class);
                    i1 = 0;
                    o1 = null;
                    ((api.l8.DescriptorRendererImpl) self).M1(o0, arg1, i1);
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).r();
        return i0;
    }

    /** O0(LJ7/b;)Z */
    public static int O0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.J7.CallableMemberDescriptor) arg1).e();
        iA1 = ((api.java.util.Collection) arg1).isEmpty();
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** O1(Ljava/util/List;Ljava/lang/StringBuilder;Z)V */
    public static void O1(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).I0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.l8.DescriptorRendererImpl) self).N0();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.l8.DescriptorRendererImpl) self).N1(arg2, arg1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).J0();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 5:
                    return;
            }
        }
    }

    /** P()Z */
    public static int P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).s();
        return i0;
    }

    /** P0(Ljava/lang/StringBuilder;LA8/a;)V */
    public static void P0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRenderer$m.HTML;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = "<font color=\"808080\"><i>";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 2:
                    o0 = " /* = ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = ((api.A8.SpecialTypes$a) arg2).S();
                    ((api.l8.DescriptorRendererImpl) self).t1(arg1, arg2);
                    arg2 = " */";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.l8.DescriptorRendererImpl) self).y0();
                    if (arg2 != o1) { block = 4; continue; }
                case 3:
                    arg2 = "</i></font>";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 4:
                    return;
            }
        }
    }

    /** P1(LJ7/l0;Ljava/lang/StringBuilder;Z)V */
    public static void P1(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    arg3 = (arg1 instanceof api.J7.ValueParameterDescriptor ? 1 : 0);
                    if (arg3 != 0) { block = 6; continue; }
                case 2:
                    iA1 = ((api.J7.VariableDescriptor) arg1).c0();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = "var";
                    block = 5; continue;
                case 4:
                    arg1 = "val";
                case 5:
                    arg1 = ((api.l8.DescriptorRendererImpl) self).k1(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 6:
                    return;
            }
        }
    }

    /** Q()Lkotlin/jvm/functions/Function1; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).t();
        return o0;
    }

    /** Q0(LJ7/U;Ljava/lang/StringBuilder;)V */
    public static void Q0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l8.DescriptorRendererImpl) self).m1(arg1, arg2);
        return;
    }

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).u();
        return i0;
    }

    /** R0(LJ7/y;Ljava/lang/StringBuilder;)V */
    public static void R0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.J7.FunctionDescriptor) arg1).isOperator();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = "getOverriddenDescriptors(...)";
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.J7.FunctionDescriptor) arg1).e();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    i4 = ((api.java.util.Collection) o0).isEmpty();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.FunctionDescriptor.class);
                    i4 = ((api.J7.FunctionDescriptor) o4).isOperator();
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    i0 = ((api.l8.DescriptorRendererImpl) self).P();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = i2;
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    i4 = ((api.J7.FunctionDescriptor) arg1).isInfix();
                    if (i4 == 0) { block = 17; continue; }
                case 10:
                    o4 = ((api.J7.FunctionDescriptor) arg1).e();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    i3 = ((api.java.util.Collection) o4).isEmpty();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.FunctionDescriptor.class);
                    i4 = ((api.J7.FunctionDescriptor) o4).isInfix();
                    if (i4 == 0) { block = 13; continue; }
                case 15:
                    i3 = ((api.l8.DescriptorRendererImpl) self).P();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i1 = i2;
                case 17:
                    i2 = ((api.J7.FunctionDescriptor) arg1).M();
                    o3 = "tailrec";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i2, o3);
                    ((api.l8.DescriptorRendererImpl) self).G1(arg1, arg2);
                    iA1 = ((api.J7.FunctionDescriptor) arg1).isInline();
                    o2 = "inline";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, iA1, o2);
                    arg1 = "infix";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, arg1);
                    arg1 = "operator";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, arg1);
                    return;
            }
        }
    }

    /** R1(LJ7/k0;ZLjava/lang/StringBuilder;Z)V */
    public static void R1(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    o0 = "value-parameter";
                    o0 = ((api.l8.DescriptorRendererImpl) self).k1(o0);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "/*";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    i0 = ((api.J7.ValueParameterDescriptor) arg1).f();
                    ((api.java.lang.StringBuilder) arg3).append(i0);
                    o0 = "*/ ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                case 4:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg3;
                    o3 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o1, o2, o3, o4, i5, o6);
                    i0 = ((api.J7.ValueParameterDescriptor) arg1).W();
                    o1 = "crossinline";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg3, i0, o1);
                    i0 = ((api.J7.ValueParameterDescriptor) arg1).U();
                    o1 = "noinline";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg3, i0, o1);
                    i0 = ((api.l8.DescriptorRendererImpl) self).s0();
                    if (i0 == 0) { block = 11; continue; }
                case 5:
                    o0 = ((api.J7.ValueParameterDescriptor) arg1).b();
                    i1 = (o0 instanceof api.J7.ClassConstructorDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassConstructorDescriptor.class);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    i0 = ((api.J7.ConstructorDescriptor) o0).y();
                    i1 = 1;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    i7 = i1;
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                    block = 10; continue;
                case 12:
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.l8.DescriptorRendererImpl) self).O();
                    o1 = "actual";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg3, i0, o1);
                case 14:
                    o2 = self;
                    o3 = arg1;
                    i4 = arg2;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.l8.DescriptorRendererImpl) o2).T1(o3, i4, o5, i6, i7);
                    oA2 = ((api.l8.DescriptorRendererImpl) self).U();
                    if (oA2 == null) { block = 20; continue; }
                case 15:
                    arg2 = ((api.l8.DescriptorRendererImpl) self).n();
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg2 = ((api.J7.ValueParameterDescriptor) arg1).m0();
                    block = 18; continue;
                case 17:
                    arg2 = api.q8.DescriptorUtils.c(arg1);
                case 18:
                    if (arg2 == 0) { block = 20; continue; }
                case 19:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA4 = " = ";
                    ((api.java.lang.StringBuilder) oA2).append(oA4);
                    oA4 = ((api.l8.DescriptorRendererImpl) self).U();
                    api.kotlin.jvm.internal.Intrinsics.d(oA4);
                    arg1 = ((api.kotlin.jvm.functions.Function1) oA4).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                case 20:
                    return;
            }
        }
    }

    /** S()Z */
    public static int S(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).v();
        return i0;
    }

    /** S0(LK7/c;)Ljava/util/List; */
    public static Object S0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K7.AnnotationDescriptor) arg1).a();
                    i1 = ((api.l8.DescriptorRendererImpl) self).p0();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.q8.DescriptorUtils.i(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = o2;
                case 3:
                    i1 = 10;
                    if (arg1 == null) { block = 14; continue; }
                case 4:
                    arg1 = ((api.J7.ClassDescriptor) arg1).N();
                    if (arg1 == null) { block = 14; continue; }
                case 5:
                    arg1 = ((api.J7.CallableDescriptor) arg1).i();
                    if (arg1 == null) { block = 14; continue; }
                case 6:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.J7.ValueParameterDescriptor.class);
                    i4 = ((api.J7.ValueParameterDescriptor) o4).m0();
                    if (i4 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 7; continue;
                case 10:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) arg1).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.ValueParameterDescriptor.class);
                    o3 = ((api.J7.Named) o3).getName();
                    ((api.java.util.Collection) arg1).add(o3);
                    block = 11; continue;
                case 13:
                    o2 = arg1;
                case 14:
                    if (o2 != null) { block = 16; continue; }
                case 15:
                    o2 = api.f7.q.m();
                case 16:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o3 = ((api.java.lang.Iterable) o2).iterator();
                case 17:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 18:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.i8.Name.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    i5 = ((api.java.util.Map) o0).containsKey(o5);
                    i5 = i5 ^ 1;
                    if (i5 == 0) { block = 17; continue; }
                case 19:
                    ((api.java.util.Collection) arg1).add(o4);
                    block = 17; continue;
                case 20:
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.i8.Name.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o4 = ((api.i8.Name) o4).d();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " = ...";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o3).add(o4);
                    block = 21; continue;
                case 23:
                    arg1 = ((api.java.util.Map) o0).entrySet();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 24:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 29; continue; }
                case 25:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = bridge.Runtime.cast(o4, api.i8.Name.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.o8.g.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.i8.Name) o4).d();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " = ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i4 = ((api.java.util.List) o2).contains(o4);
                    if (i4 != 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.l8.DescriptorRendererImpl) self).a1(o1);
                    block = 28; continue;
                case 27:
                    o1 = "...";
                case 28:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 24; continue;
                case 29:
                    arg1 = api.f7.q.H0(o3, o0);
                    arg1 = api.f7.q.Q0(arg1);
                    return arg1;
            }
        }
    }

    /** S1(Ljava/util/Collection;ZLjava/lang/StringBuilder;)V */
    public static void S1(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.l8.DescriptorRendererImpl) self).X1(arg2);
                    i0 = ((api.java.util.Collection) arg1).size();
                    o1 = ((api.l8.DescriptorRendererImpl) self).C0();
                    ((api.l8.c$l) o1).b(i0, arg3);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i3 = i2 + 1;
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.ValueParameterDescriptor.class);
                    o5 = ((api.l8.DescriptorRendererImpl) self).C0();
                    ((api.l8.c$l) o5).a(o4, i2, i0, arg3);
                    ((api.l8.DescriptorRendererImpl) self).R1(o4, arg2, arg3, i1);
                    o5 = ((api.l8.DescriptorRendererImpl) self).C0();
                    ((api.l8.c$l) o5).c(o4, i2, i0, arg3);
                    i2 = i3;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.l8.DescriptorRendererImpl) self).C0();
                    ((api.l8.c$l) arg1).d(i0, arg3);
                    return;
            }
        }
    }

    /** T()Ll8/b; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).w();
        return o0;
    }

    /** T0(Ljava/lang/StringBuilder;LK7/a;LK7/e;)V */
    public static void T0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.ANNOTATIONS;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg2 instanceof api.A8.KotlinType$G ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.l8.DescriptorRendererImpl) self).m();
                    block = 5; continue;
                case 4:
                    o0 = ((api.l8.DescriptorRendererImpl) self).W();
                case 5:
                    o1 = ((api.l8.DescriptorRendererImpl) self).Q();
                    arg2 = ((api.K7.Annotations$a) arg2).getAnnotations();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.K7.AnnotationDescriptor.class);
                    o3 = ((api.K7.AnnotationDescriptor) o2).d();
                    i3 = api.f7.q.b0(o0, o3);
                    if (i3 != 0) { block = 6; continue; }
                case 8:
                    i3 = ((api.l8.DescriptorRendererImpl) self).M0(o2);
                    if (i3 != 0) { block = 6; continue; }
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o3 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 6; continue; }
                case 11:
                    o2 = ((api.l8.DescriptorRendererImpl) self).r(o2, arg3);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i2 = ((api.l8.DescriptorRendererImpl) self).V();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    i2 = 10;
                    ((api.java.lang.StringBuilder) arg1).append$3(i2);
                    o2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    block = 6; continue;
                case 13:
                    o2 = " ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    block = 6; continue;
                case 14:
                    return;
            }
        }
    }

    /** T1(LJ7/l0;ZLjava/lang/StringBuilder;ZZ)V */
    public static void T1(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.ValueDescriptor) arg1).getType();
                    o1 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = (arg1 instanceof api.J7.ValueParameterDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.J7.ValueParameterDescriptor.class);
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.J7.ValueParameterDescriptor) o1).d0();
                case 5:
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    o1 = o2;
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    i3 = 1;
                    block = 11; continue;
                case 10:
                    i3 = 0;
                    o3 = null;
                case 11:
                    o4 = "vararg";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg3, i3, o4);
                    if (arg5 != 0) { block = 14; continue; }
                case 12:
                    if (arg4 == 0) { block = 15; continue; }
                case 13:
                    i3 = ((api.l8.DescriptorRendererImpl) self).x0();
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    ((api.l8.DescriptorRendererImpl) self).P1(arg1, arg3, arg5);
                case 15:
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg3, arg4);
                    oA2 = ": ";
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                case 17:
                    oA2 = ((api.l8.DescriptorRendererImpl) self).w(o1);
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.l8.DescriptorRendererImpl) self).j1(arg1, arg3);
                    iA1 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (iA1 == 0) { block = 20; continue; }
                case 18:
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    arg1 = " /*";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).w(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "*/";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                case 20:
                    return;
            }
        }
    }

    /** U()Lkotlin/jvm/functions/Function1; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).x();
        return o0;
    }

    /** U1(LJ7/u;Ljava/lang/StringBuilder;)Z */
    public static int U1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.VISIBILITY;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).e0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.J7.DescriptorVisibility$u) arg1).f();
                case 4:
                    i0 = ((api.l8.DescriptorRendererImpl) self).r0();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = api.J7.DescriptorVisibilities.l;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg1 = ((api.J7.DescriptorVisibility$u) arg1).c();
                    arg1 = ((api.l8.DescriptorRendererImpl) self).k1(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** V()Z */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).y();
        return i0;
    }

    /** V0(LJ7/i;Ljava/lang/StringBuilder;)V */
    public static void V0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).t();
                    o1 = "getDeclaredTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.J7.ClassifierDescriptor) arg1).h();
                    o1 = ((api.A8.TypeConstructor) o1).getParameters();
                    o2 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).K();
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.util.List) o1).size();
                    i2 = ((api.java.util.List) o0).size();
                    if (iA1 <= i2) { block = 4; continue; }
                case 3:
                    arg1 = " /*captured type parameters: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    iA1 = ((api.java.util.List) o0).size();
                    i0 = ((api.java.util.List) o1).size();
                    arg1 = ((api.java.util.List) o1).subList(iA1, i0);
                    ((api.l8.DescriptorRendererImpl) self).N1(arg2, arg1);
                    arg1 = "*/";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 4:
                    return;
            }
        }
    }

    /** V1(Ljava/util/List;Ljava/lang/StringBuilder;)V */
    public static void V1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).I0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.ArrayList) o1).$init(i0);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    i3 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.TypeParameterDescriptor.class);
                    o4 = ((api.J7.TypeParameterDescriptor) o2).getUpperBounds();
                    o5 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o3 = api.f7.q.d0(o4, i3);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$G.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.J7.Named) o2).getName();
                    o7 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    o6 = ((api.l8.DescriptorRendererImpl) self).v(o6, i0);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " : ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = ((api.l8.DescriptorRendererImpl) self).w(o4);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.util.Collection) o1).add(o4);
                    block = 5; continue;
                case 7:
                    iA1 = ((api.java.util.Collection) o1).isEmpty();
                    iA1 = iA1 ^ i3;
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    o0 = "where";
                    o0 = ((api.l8.DescriptorRendererImpl) self).k1(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    i9 = 124;
                    i10 = 0;
                    o10 = null;
                    o3 = ", ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg2;
                    api.f7.q.s0(o1, o2, o3, o4, o5, i6, o7, o8, i9, o10);
                case 9:
                    return;
            }
        }
    }

    /** W()Ljava/util/Set; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).z();
        return o0;
    }

    /** W0(LJ7/e;Ljava/lang/StringBuilder;)V */
    public static void W0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.ClassDescriptor) arg1).j();
                    o1 = api.J7.ClassKind.ENUM_ENTRY;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = i3;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    i1 = ((api.l8.DescriptorRendererImpl) self).x0();
                    o4 = "getVisibility(...)";
                    if (i1 != 0) { block = 32; continue; }
                case 4:
                    i9 = 2;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o6 = arg2;
                    o7 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o5, o6, o7, o8, i9, o10);
                    o1 = ((api.J7.ClassDescriptor) arg1).D0();
                    o5 = "getContextReceivers(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    ((api.l8.DescriptorRendererImpl) self).c1(o1, arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.J7.ClassDescriptor) arg1).getVisibility();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    ((api.l8.DescriptorRendererImpl) self).U1(o1, arg2);
                case 6:
                    o1 = ((api.J7.ClassDescriptor) arg1).j();
                    o5 = api.J7.ClassKind.INTERFACE;
                    if (o1 != o5) { block = 8; continue; }
                case 7:
                    o1 = ((api.J7.ClassDescriptor) arg1).k();
                    o5 = api.J7.Modality.ABSTRACT;
                    if (o1 == o5) { block = 11; continue; }
                case 8:
                    o1 = ((api.J7.ClassDescriptor) arg1).j();
                    i1 = ((api.J7.ClassKind) o1).isSingleton();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.J7.ClassDescriptor) arg1).k();
                    o5 = api.J7.Modality.FINAL;
                    if (o1 == o5) { block = 11; continue; }
                case 10:
                    o1 = ((api.J7.ClassDescriptor) arg1).k();
                    o5 = "getModality(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o5);
                    o5 = ((api.l8.DescriptorRendererImpl) self).L0(arg1);
                    ((api.l8.DescriptorRendererImpl) self).o1(o1, arg2, o5);
                case 11:
                    ((api.l8.DescriptorRendererImpl) self).m1(arg1, arg2);
                    o1 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o5 = api.l8.DescriptorRenderer$e.INNER;
                    i1 = ((api.java.util.Set) o1).contains(o5);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    i1 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).K();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = i3;
                    block = 15; continue;
                case 14:
                    i1 = i2;
                case 15:
                    o5 = "inner";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o5);
                    o1 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o5 = api.l8.DescriptorRenderer$e.DATA;
                    i1 = ((api.java.util.Set) o1).contains(o5);
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    i1 = ((api.J7.ClassDescriptor) arg1).E0();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    i1 = i3;
                    block = 19; continue;
                case 18:
                    i1 = i2;
                case 19:
                    o5 = "data";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o5);
                    o1 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o5 = api.l8.DescriptorRenderer$e.INLINE;
                    i1 = ((api.java.util.Set) o1).contains(o5);
                    if (i1 == 0) { block = 22; continue; }
                case 20:
                    i1 = ((api.J7.ClassDescriptor) arg1).isInline();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    i1 = i3;
                    block = 23; continue;
                case 22:
                    i1 = i2;
                case 23:
                    o5 = "inline";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o5);
                    o1 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o5 = api.l8.DescriptorRenderer$e.VALUE;
                    i1 = ((api.java.util.Set) o1).contains(o5);
                    if (i1 == 0) { block = 26; continue; }
                case 24:
                    i1 = ((api.J7.ClassDescriptor) arg1).I();
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    i1 = i3;
                    block = 27; continue;
                case 26:
                    i1 = i2;
                case 27:
                    o5 = "value";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o5);
                    o1 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o5 = api.l8.DescriptorRenderer$e.FUN;
                    i1 = ((api.java.util.Set) o1).contains(o5);
                    if (i1 == 0) { block = 30; continue; }
                case 28:
                    i1 = ((api.J7.ClassDescriptor) arg1).B();
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    i1 = i3;
                    block = 31; continue;
                case 30:
                    i1 = i2;
                case 31:
                    o5 = "fun";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, o5);
                    ((api.l8.DescriptorRendererImpl) self).X0(arg1, arg2);
                case 32:
                    i1 = api.m8.DescriptorUtils.x(arg1);
                    if (i1 != 0) { block = 36; continue; }
                case 33:
                    i1 = ((api.l8.DescriptorRendererImpl) self).x0();
                    if (i1 != 0) { block = 35; continue; }
                case 34:
                    ((api.l8.DescriptorRendererImpl) self).E1(arg2);
                case 35:
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i3);
                    block = 37; continue;
                case 36:
                    ((api.l8.DescriptorRendererImpl) self).Z0(arg1, arg2);
                case 37:
                    if (i0 == 0) { block = 39; continue; }
                case 38:
                    return;
                case 39:
                    o0 = ((api.J7.ClassDescriptor) arg1).t();
                    o1 = "getDeclaredTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.l8.DescriptorRendererImpl) self).O1(o0, arg2, i2);
                    ((api.l8.DescriptorRendererImpl) self).V0(arg1, arg2);
                    o1 = ((api.J7.ClassDescriptor) arg1).j();
                    i1 = ((api.J7.ClassKind) o1).isSingleton();
                    if (i1 != 0) { block = 43; continue; }
                case 40:
                    i1 = ((api.l8.DescriptorRendererImpl) self).S();
                    if (i1 == 0) { block = 43; continue; }
                case 41:
                    o1 = ((api.J7.ClassDescriptor) arg1).N();
                    if (o1 == null) { block = 43; continue; }
                case 42:
                    o2 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    i9 = 2;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o5 = self;
                    o6 = arg2;
                    o7 = o1;
                    api.l8.DescriptorRendererImpl.U0(o5, o6, o7, o8, i9, o10);
                    o2 = ((api.J7.MemberDescriptor) o1).getVisibility();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    ((api.l8.DescriptorRendererImpl) self).U1(o2, arg2);
                    o2 = "constructor";
                    o2 = ((api.l8.DescriptorRendererImpl) self).k1(o2);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o2 = ((api.J7.CallableDescriptor) o1).i();
                    o3 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i1 = ((api.J7.CallableDescriptor) o1).E();
                    ((api.l8.DescriptorRendererImpl) self).S1(o2, i1, arg2);
                case 43:
                    ((api.l8.DescriptorRendererImpl) self).F1(arg1, arg2);
                    ((api.l8.DescriptorRendererImpl) self).V1(o0, arg2);
                    return;
            }
        }
    }

    /** W1(LA8/G;)Z */
    public static int W1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.G7.g.p(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.TypeProjection.class);
                    i0 = ((api.A8.TypeProjection) o0).b();
                    if (i0 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 1;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return iA1;
            }
        }
    }

    /** X()Ll8/d; */
    public static Object X(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l8.DescriptorRendererImpl.class);
        return o0;
    }

    /** X0(LJ7/e;Ljava/lang/StringBuilder;)V */
    public static void X0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l8.c.a;
        arg1 = ((api.l8.c$k) o0).a(arg1);
        arg1 = ((api.l8.DescriptorRendererImpl) self).k1(arg1);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        return;
    }

    /** X1(Z)Z */
    public static int X1(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).h0();
                    o1 = api.l8.DescriptorRendererImpl$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    arg1 = 3;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    i1 = i3;
                    block = 6; continue;
                case 4:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 5:
                    if (arg1 != 0) { block = 3; continue; }
                case 6:
                    return i1;
            }
        }
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).A();
        return i0;
    }

    /** Y0(LJ7/h;)Ljava/lang/String; */
    public static Object Y0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.C8.ErrorUtils.m(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).h();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    block = 3; continue;
                case 2:
                    o0 = ((api.l8.DescriptorRendererImpl) self).T();
                    arg1 = ((api.l8.ClassifierNamePolicy) o0).a(arg1, self);
                case 3:
                    return arg1;
            }
        }
    }

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).B();
        return i0;
    }

    /** Z0(LJ7/m;Ljava/lang/StringBuilder;)V */
    public static void Z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).m0();
                    o1 = "getName(...)";
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.l8.DescriptorRendererImpl) self).x0();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "companion object";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 3:
                    ((api.l8.DescriptorRendererImpl) self).E1(arg2);
                    o0 = ((api.J7.DeclarationDescriptor) arg1).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = "of ";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    o0 = ((api.J7.Named) o0).getName();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.l8.DescriptorRendererImpl) self).v(o0, i2);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 5:
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.J7.Named) arg1).getName();
                    o2 = api.i8.SpecialNames.d;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    i0 = ((api.l8.DescriptorRendererImpl) self).x0();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.l8.DescriptorRendererImpl) self).E1(arg2);
                case 9:
                    arg1 = ((api.J7.Named) arg1).getName();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    i0 = 1;
                    arg1 = ((api.l8.DescriptorRendererImpl) self).v(arg1, i0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 10:
                    return;
            }
        }
    }

    /** a(Ll8/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).a(arg1);
        return;
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).C();
        return i0;
    }

    /** a1(Lo8/g;)Ljava/lang/String; */
    public static Object a1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).l;
                    o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).M();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.o8.b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.b.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.o8.g.class);
                    o1 = ((api.l8.DescriptorRendererImpl) self).a1(o1);
                    if (o1 == null) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 7:
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o1 = ", ";
                    o2 = "{";
                    o3 = "}";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.o8.a ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.a.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.K7.AnnotationDescriptor.class);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.l8.c.s(self, arg1, o1, i0, o1);
                    o0 = "@";
                    arg1 = api.N8.o.s0(arg1, o0);
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.o8.q ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q$b.class);
                    i0 = (arg1 instanceof api.o8.q$b$a ? 1 : 0);
                    o1 = "::class";
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q$b$a.class);
                    arg1 = ((api.o8.q$b$a) arg1).a();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 20; continue;
                case 13:
                    i0 = (arg1 instanceof api.o8.q$b$b ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 14:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q$b$b.class);
                    o0 = ((api.o8.q$b$b) arg1).b();
                    o0 = ((api.i8.ClassId) o0).b();
                    o0 = ((api.i8.FqName) o0).b();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    iA1 = ((api.o8.q$b$b) arg1).a();
                    i2 = 0;
                    o2 = null;
                case 15:
                    if (i2 >= iA1) { block = 17; continue; }
                case 16:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "kotlin.Array<";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    i0 = 62;
                    ((api.java.lang.StringBuilder) o3).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i2 = i2 + 1;
                    block = 15; continue;
                case 17:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 20; continue;
                case 18:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 19:
                    arg1 = ((api.o8.g) arg1).$toString();
                case 20:
                    return arg1;
            }
        }
    }

    /** b(Ljava/util/Set;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).b(arg1);
        return;
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).D();
        return i0;
    }

    /** b1(LJ7/l;Ljava/lang/StringBuilder;)V */
    public static void b1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg2;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg2;
                    o2 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o0, o1, o2, o3, i4, o5);
                    o0 = ((api.l8.DescriptorRendererImpl) o6).l;
                    i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).T();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.J7.ConstructorDescriptor) arg1).z();
                    o0 = ((api.J7.ClassDescriptor) o0).k();
                    o3 = api.J7.Modality.SEALED;
                    if (o0 == o3) { block = 4; continue; }
                case 2:
                    o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
                    o3 = "getVisibility(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    i0 = ((api.l8.DescriptorRendererImpl) o6).U1(o0, o7);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    ((api.l8.DescriptorRendererImpl) self).l1(arg1, arg2);
                    i3 = ((api.l8.DescriptorRendererImpl) self).o0();
                    if (i3 != 0) { block = 10; continue; }
                case 6:
                    i3 = ((api.J7.ConstructorDescriptor) arg1).y();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                    block = 11; continue;
                case 10:
                    i0 = i2;
                case 11:
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o3 = "constructor";
                    o3 = ((api.l8.DescriptorRendererImpl) o6).k1(o3);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                case 13:
                    o3 = ((api.J7.ConstructorDescriptor) arg1).b();
                    o4 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    i4 = ((api.l8.DescriptorRendererImpl) self).v0();
                    o5 = "getTypeParameters(...)";
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                case 16:
                    ((api.l8.DescriptorRendererImpl) o6).r1(o3, o7, i2);
                    o0 = ((api.J7.ConstructorDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    ((api.l8.DescriptorRendererImpl) o6).O1(o0, o7, i1);
                case 17:
                    o0 = ((api.J7.CallableDescriptor) arg1).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i4 = ((api.J7.CallableDescriptor) arg1).E();
                    ((api.l8.DescriptorRendererImpl) o6).S1(o0, i4, o7);
                    i0 = ((api.l8.DescriptorRendererImpl) self).n0();
                    if (i0 == 0) { block = 28; continue; }
                case 18:
                    i0 = ((api.J7.ConstructorDescriptor) arg1).y();
                    if (i0 != 0) { block = 28; continue; }
                case 19:
                    i0 = (o3 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 20:
                    o3 = bridge.Runtime.cast(o3, api.J7.ClassDescriptor.class);
                    o0 = ((api.J7.ClassDescriptor) o3).N();
                    if (o0 == null) { block = 28; continue; }
                case 21:
                    o0 = ((api.J7.CallableDescriptor) o0).i();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 26; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.J7.ValueParameterDescriptor.class);
                    i4 = ((api.J7.ValueParameterDescriptor) o3).m0();
                    if (i4 != 0) { block = 22; continue; }
                case 24:
                    o3 = ((api.J7.ValueParameterDescriptor) o3).d0();
                    if (o3 != null) { block = 22; continue; }
                case 25:
                    ((api.java.util.Collection) o8).add(o1);
                    block = 22; continue;
                case 26:
                    i0 = ((api.java.util.Collection) o8).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = " : ";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = "this";
                    o0 = ((api.l8.DescriptorRendererImpl) o6).k1(o0);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o14 = api.l8.DescriptorRendererImpl$e.e;
                    i15 = 24;
                    i16 = 0;
                    o16 = null;
                    o9 = ", ";
                    o10 = "(";
                    o11 = ")";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o0 = api.f7.q.u0(o8, o9, o10, o11, i12, o13, o14, i15, o16);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                case 28:
                    i0 = ((api.l8.DescriptorRendererImpl) self).v0();
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.J7.ConstructorDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    ((api.l8.DescriptorRendererImpl) o6).V1(o0, o7);
                case 30:
                    return;
            }
        }
    }

    /** c(Z)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).c(arg1);
        return;
    }

    /** c0()Z */
    public static int c0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).E();
        return i0;
    }

    /** c1(Ljava/util/List;Ljava/lang/StringBuilder;)V */
    public static void c1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = "context(";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    i2 = i1 + 1;
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.ReceiverParameterDescriptor.class);
                    o4 = api.K7.AnnotationUseSiteTarget.RECEIVER;
                    ((api.l8.DescriptorRendererImpl) self).T0(arg2, o3, o4);
                    o3 = ((api.J7.ValueDescriptor) o3).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = ((api.l8.DescriptorRendererImpl) self).f1(o3);
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    i3 = api.f7.q.o(arg1);
                    if (i1 != i3) { block = 5; continue; }
                case 4:
                    o1 = ") ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    block = 6; continue;
                case 5:
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                case 6:
                    i1 = i2;
                    block = 2; continue;
                case 7:
                    return;
            }
        }
    }

    /** d(Ljava/util/Set;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).d(arg1);
        return;
    }

    /** d0()Ljava/util/Set; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).F();
        return o0;
    }

    /** d1(Ljava/lang/StringBuilder;LA8/G;)V */
    public static void d1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    api.l8.DescriptorRendererImpl.U0(o0, o1, o2, o3, i4, o5);
                    i0 = (arg2 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.A8.SpecialTypes$p.class);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.A8.SpecialTypes$p) o0).V0();
                case 5:
                    i0 = api.A8.KotlinType$I.a(arg2);
                    if (i0 == 0) { block = 14; continue; }
                case 6:
                    i0 = api.F8.TypeUtils.u(arg2);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.l8.DescriptorRendererImpl) self).j0();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.C8.ErrorUtils.a;
                    o0 = ((api.C8.ErrorUtils) o0).p(arg2);
                    o0 = ((api.l8.DescriptorRendererImpl) self).e1(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 9:
                    i0 = (arg2 instanceof api.C8.ErrorType ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    i0 = ((api.l8.DescriptorRendererImpl) self).c0();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.C8.ErrorType.class);
                    o0 = ((api.C8.ErrorType) o0).S0();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 13; continue;
                case 12:
                    o0 = ((api.A8.KotlinType$G) arg2).J0();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 13:
                    o0 = ((api.A8.KotlinType$G) arg2).H0();
                    o0 = ((api.l8.DescriptorRendererImpl) self).I1(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 14:
                    i0 = (arg2 instanceof api.A8.StubTypes$X ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.A8.StubTypes$X.class);
                    o0 = ((api.A8.StubTypes$e) o0).S0();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 16:
                    i0 = (o1 instanceof api.A8.StubTypes$X ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o1 = bridge.Runtime.cast(o1, api.A8.StubTypes$X.class);
                    o0 = ((api.A8.StubTypes$e) o1).S0();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 19; continue;
                case 18:
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    api.l8.DescriptorRendererImpl.L1(o1, o2, o3, o4, i5, o6);
                case 19:
                    i0 = ((api.A8.KotlinType$G) arg2).K0();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = "?";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 21:
                    iA2 = api.A8.SpecialTypes$T.c(arg2);
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    arg2 = " & Any";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 23:
                    return;
            }
        }
    }

    /** e(Z)V */
    public static void e(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).e(arg1);
        return;
    }

    /** e0()Z */
    public static int e0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).G();
        return i0;
    }

    /** e1(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRendererImpl$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<font color=red><b>";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "</b></font>";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).f();
        return i0;
    }

    /** f0()Ll8/g; */
    public static Object f0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        return o0;
    }

    /** f1(LA8/G;)Ljava/lang/String; */
    public static Object f1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).w(arg1);
                    i1 = ((api.l8.DescriptorRendererImpl) self).W1(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = api.A8.TypeUtils.l(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = (arg1 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    i1 = 40;
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = 41;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 4:
                    return o0;
            }
        }
    }

    /** g(Z)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).g(arg1);
        return;
    }

    /** g0()Ll8/j; */
    public static Object g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).H();
        return o0;
    }

    /** g1(Ljava/util/List;)Ljava/lang/String; */
    public static Object g1(Object self, Object arg1) throws Throwable {
        arg1 = api.l8.RenderingUtils.c(arg1);
        arg1 = ((api.l8.DescriptorRendererImpl) self).N(arg1);
        return arg1;
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).h(arg1);
        return;
    }

    /** h0()Ll8/k; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).I();
        return o0;
    }

    /** h1(LJ7/y;Ljava/lang/StringBuilder;)V */
    public static void h1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).x0();
                    i1 = 1;
                    o2 = "getTypeParameters(...)";
                    if (i0 != 0) { block = 13; continue; }
                case 1:
                    i0 = ((api.l8.DescriptorRendererImpl) self).w0();
                    if (i0 != 0) { block = 12; continue; }
                case 2:
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = self;
                    o4 = arg2;
                    o5 = arg1;
                    api.l8.DescriptorRendererImpl.U0(o3, o4, o5, o6, i7, o8);
                    o0 = ((api.J7.CallableDescriptor) arg1).j0();
                    o3 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.l8.DescriptorRendererImpl) self).c1(o0, arg2);
                    o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
                    o3 = "getVisibility(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.l8.DescriptorRendererImpl) self).U1(o0, arg2);
                    ((api.l8.DescriptorRendererImpl) self).p1(arg1, arg2);
                    i0 = ((api.l8.DescriptorRendererImpl) self).Y();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.l8.DescriptorRendererImpl) self).m1(arg1, arg2);
                case 4:
                    ((api.l8.DescriptorRendererImpl) self).u1(arg1, arg2);
                    i0 = ((api.l8.DescriptorRendererImpl) self).Y();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.l8.DescriptorRendererImpl) self).R0(arg1, arg2);
                    block = 7; continue;
                case 6:
                    ((api.l8.DescriptorRendererImpl) self).G1(arg1, arg2);
                case 7:
                    ((api.l8.DescriptorRendererImpl) self).l1(arg1, arg2);
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    i0 = ((api.J7.FunctionDescriptor) arg1).q0();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = "/*isHiddenToOvercomeSignatureClash*/ ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 10:
                    i0 = ((api.J7.FunctionDescriptor) arg1).w0();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = "/*isHiddenForResolutionEverywhereBesideSupercalls*/ ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 12:
                    o0 = "fun";
                    o0 = ((api.l8.DescriptorRendererImpl) self).k1(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    ((api.l8.DescriptorRendererImpl) self).O1(o0, arg2, i1);
                    ((api.l8.DescriptorRendererImpl) self).B1(arg1, arg2);
                case 13:
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i1);
                    o0 = ((api.J7.CallableDescriptor) arg1).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.J7.CallableDescriptor) arg1).E();
                    ((api.l8.DescriptorRendererImpl) self).S1(o0, i1, arg2);
                    ((api.l8.DescriptorRendererImpl) self).C1(arg1, arg2);
                    o0 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    i1 = ((api.l8.DescriptorRendererImpl) self).G0();
                    if (i1 != 0) { block = 21; continue; }
                case 14:
                    i1 = ((api.l8.DescriptorRendererImpl) self).B0();
                    if (i1 != 0) { block = 17; continue; }
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i1 = api.G7.KotlinBuiltIns.C0(o0);
                    if (i1 != 0) { block = 21; continue; }
                case 17:
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    o0 = "[NULL]";
                    block = 20; continue;
                case 19:
                    o0 = ((api.l8.DescriptorRendererImpl) self).w(o0);
                case 20:
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                case 21:
                    arg1 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.l8.DescriptorRendererImpl) self).V1(arg1, arg2);
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).i(arg1);
        return;
    }

    /** i0()Z */
    public static int i0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).J();
        return i0;
    }

    /** i1(Ljava/lang/StringBuilder;LA8/G;)V */
    public static void i1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuilder) arg1).length();
                    o1 = ((api.l8.DescriptorRendererImpl) self).X();
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    o3 = arg2;
                    api.l8.DescriptorRendererImpl.U0(o1, o2, o3, o4, i5, o6);
                    i1 = ((api.java.lang.StringBuilder) arg1).length();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i0) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    o4 = api.G7.g.k(arg2);
                    o5 = api.G7.g.e(arg2);
                    i6 = ((api.java.util.Collection) o5).isEmpty();
                    i6 = i6 ^ i3;
                    o7 = ") ";
                    o8 = ", ";
                    if (i6 == 0) { block = 8; continue; }
                case 4:
                    o6 = "context(";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    i6 = api.f7.q.o(o5);
                    o6 = ((api.java.util.List) o5).subList(i2, i6);
                    o6 = ((api.java.util.List) o6).iterator();
                case 5:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 7; continue; }
                case 6:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.A8.KotlinType$G.class);
                    ((api.l8.DescriptorRendererImpl) self).s1(arg1, o9);
                    ((api.java.lang.StringBuilder) arg1).append(o8);
                    block = 5; continue;
                case 7:
                    o5 = api.f7.q.w0(o5);
                    o5 = bridge.Runtime.cast(o5, api.A8.KotlinType$G.class);
                    ((api.l8.DescriptorRendererImpl) self).s1(arg1, o5);
                    ((api.java.lang.StringBuilder) arg1).append(o7);
                case 8:
                    i5 = api.G7.g.r(arg2);
                    i6 = ((api.A8.KotlinType$G) arg2).K0();
                    if (i6 != 0) { block = 13; continue; }
                case 9:
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i9 = i2;
                    block = 14; continue;
                case 13:
                    i9 = i3;
                case 14:
                    o10 = "(";
                    if (i9 == 0) { block = 21; continue; }
                case 15:
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i1 = 40;
                    ((api.java.lang.StringBuilder) arg1).insert(i0, i1);
                    block = 21; continue;
                case 17:
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    i0 = api.N8.o.k1(arg1);
                    api.N8.a.c(i0);
                    i0 = api.N8.o.W(arg1);
                    i0 = i0 - i3;
                    i0 = ((api.java.lang.StringBuilder) arg1).charAt(i0);
                    i1 = 41;
                    if (i0 == i1) { block = 20; continue; }
                case 19:
                    i0 = api.N8.o.W(arg1);
                    o1 = "()";
                    ((api.java.lang.StringBuilder) arg1).insert(i0, o1);
                case 20:
                    ((api.java.lang.StringBuilder) arg1).append(o10);
                case 21:
                    o0 = "suspend";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg1, i5, o0);
                    o0 = ")";
                    if (o4 == null) { block = 34; continue; }
                case 22:
                    i1 = ((api.l8.DescriptorRendererImpl) self).W1(o4);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    i1 = ((api.A8.KotlinType$G) o4).K0();
                    if (i1 == 0) { block = 28; continue; }
                case 24:
                    i1 = ((api.l8.DescriptorRendererImpl) self).K0(o4);
                    if (i1 != 0) { block = 28; continue; }
                case 25:
                    i1 = (o4 instanceof api.A8.SpecialTypes$p ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i1 = i2;
                    block = 29; continue;
                case 28:
                    i1 = i3;
                case 29:
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    ((api.java.lang.StringBuilder) arg1).append(o10);
                case 31:
                    ((api.l8.DescriptorRendererImpl) self).s1(arg1, o4);
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 33:
                    o1 = ".";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                case 34:
                    ((api.java.lang.StringBuilder) arg1).append(o10);
                    i1 = api.G7.g.n(arg2);
                    if (i1 == 0) { block = 37; continue; }
                case 35:
                    o1 = ((api.A8.KotlinType$G) arg2).H0();
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 > i3) { block = 37; continue; }
                case 36:
                    o1 = "???";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    block = 47; continue;
                case 37:
                    o1 = api.G7.g.m(arg2);
                    o1 = ((api.java.util.List) o1).iterator();
                    i3 = i2;
                case 38:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 47; continue; }
                case 39:
                    i4 = i3 + 1;
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.A8.TypeProjection.class);
                    if (i3 <= 0) { block = 41; continue; }
                case 40:
                    ((api.java.lang.StringBuilder) arg1).append(o8);
                case 41:
                    i3 = ((api.l8.DescriptorRendererImpl) self).i0();
                    if (i3 == 0) { block = 43; continue; }
                case 42:
                    o3 = ((api.A8.TypeProjection) o5).getType();
                    o10 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o10);
                    o3 = api.G7.g.d(o3);
                    block = 44; continue;
                case 43:
                    i3 = 0;
                    o3 = null;
                case 44:
                    if (o3 == null) { block = 46; continue; }
                case 45:
                    o3 = ((api.l8.DescriptorRendererImpl) self).v(o3, i2);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o3 = ": ";
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                case 46:
                    o3 = ((api.l8.DescriptorRendererImpl) self).x(o5);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    i3 = i4;
                    block = 38; continue;
                case 47:
                    ((api.java.lang.StringBuilder) arg1).append(o7);
                    o1 = ((api.l8.DescriptorRendererImpl) self).M();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg2 = api.G7.g.l(arg2);
                    ((api.l8.DescriptorRendererImpl) self).s1(arg1, arg2);
                    if (i9 == 0) { block = 49; continue; }
                case 48:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 49:
                    if (i6 == 0) { block = 51; continue; }
                case 50:
                    arg2 = "?";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 51:
                    return;
            }
        }
    }

    /** j(Z)V */
    public static void j(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).j(arg1);
        return;
    }

    /** j0()Z */
    public static int j0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).K();
        return i0;
    }

    /** j1(LJ7/l0;Ljava/lang/StringBuilder;)V */
    public static void j1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).b0();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.J7.VariableDescriptor) arg1).T();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg1 = ((api.l8.DescriptorRendererImpl) self).a1(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = " = ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).N(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 4:
                    return;
            }
        }
    }

    /** k(Ll8/m;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).k(arg1);
        return;
    }

    /** k0()Ll8/l; */
    public static Object k0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).L();
        return o0;
    }

    /** k1(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRendererImpl$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 5; continue; }
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).R();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<b>";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "</b>";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 6; continue;
                case 5:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    return arg1;
            }
        }
    }

    /** l(Ll8/b;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).l(arg1);
        return;
    }

    /** l0()Z */
    public static int l0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).N();
        return i0;
    }

    /** l1(LJ7/b;Ljava/lang/StringBuilder;)V */
    public static void l1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.MEMBER_KIND;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    o1 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    if (o0 == o1) { block = 5; continue; }
                case 4:
                    o0 = "/*";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.J7.CallableMemberDescriptor) arg1).j();
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    arg1 = api.I8.a.f(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = "*/ ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 5:
                    return;
            }
        }
    }

    /** m()Ljava/util/Set; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).m();
        return o0;
    }

    /** m0()Z */
    public static int m0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).O();
        return i0;
    }

    /** m1(LJ7/D;Ljava/lang/StringBuilder;)V */
    public static void m1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.J7.MemberDescriptor) arg1).isExternal();
                    o1 = "external";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, o1);
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.EXPECT;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.J7.MemberDescriptor) arg1).J();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = "expect";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, o3);
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o3 = api.l8.DescriptorRenderer$e.ACTUAL;
                    i0 = ((api.java.util.Set) o0).contains(o3);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    iA1 = ((api.J7.MemberDescriptor) arg1).y0();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i1 = i2;
                case 7:
                    arg1 = "actual";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i1, arg1);
                    return;
            }
        }
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).n();
        return i0;
    }

    /** n0()Z */
    public static int n0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).P();
        return i0;
    }

    /** n1(Ljava/lang/String;)Ljava/lang/String; */
    public static Object n1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRendererImpl$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "<i>";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "</i>";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 4; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    return arg1;
            }
        }
    }

    /** o()Ll8/a; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).o();
        return o0;
    }

    /** o0()Z */
    public static int o0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).Q();
        return i0;
    }

    /** o1(LJ7/E;Ljava/lang/StringBuilder;LJ7/E;)V */
    public static void o1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).q0();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (arg1 != arg3) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg3 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o0 = api.l8.DescriptorRenderer$e.MODALITY;
                    iA3 = ((api.java.util.Set) arg3).contains(o0);
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    arg1 = api.I8.a.f(arg1);
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, iA3, arg1);
                    return;
            }
        }
    }

    /** p(Z)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        ((api.l8.DescriptorRendererOptionsImpl) o0).p(arg1);
        return;
    }

    /** p0()Z */
    public static int p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).R();
        return i0;
    }

    /** p1(LJ7/b;Ljava/lang/StringBuilder;)V */
    public static void p1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.m8.DescriptorUtils.J(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.J7.MemberDescriptor) arg1).k();
                    o1 = api.J7.Modality.FINAL;
                    if (o0 == o1) { block = 7; continue; }
                case 2:
                    o0 = ((api.l8.DescriptorRendererImpl) self).g0();
                    o1 = api.l8.DescriptorRenderer$j.RENDER_OVERRIDE;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    o0 = ((api.J7.MemberDescriptor) arg1).k();
                    o1 = api.J7.Modality.OPEN;
                    if (o0 != o1) { block = 6; continue; }
                case 4:
                    i0 = ((api.l8.DescriptorRendererImpl) self).O0(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = ((api.J7.MemberDescriptor) arg1).k();
                    o1 = "getModality(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).L0(arg1);
                    ((api.l8.DescriptorRendererImpl) self).o1(o0, arg2, arg1);
                case 7:
                    return;
            }
        }
    }

    /** q(LJ7/m;)Ljava/lang/String; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "declarationDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.l8.DescriptorRendererImpl$a.$allocate();
                    ((api.l8.DescriptorRendererImpl$a) o1).$init(self);
                    ((api.J7.DeclarationDescriptor) arg1).p0(o1, o0);
                    i1 = ((api.l8.DescriptorRendererImpl) self).E0();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.l8.DescriptorRendererImpl) self).K(o0, arg1);
                case 2:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
            }
        }
    }

    /** q0()Z */
    public static int q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).S();
        return i0;
    }

    /** q1(Ljava/lang/StringBuilder;ZLjava/lang/String;)V */
    public static void q1(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.l8.DescriptorRendererImpl) self).k1(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    oA2 = " ";
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                case 2:
                    return;
            }
        }
    }

    /** r(LK7/c;LK7/e;)Ljava/lang/String; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 64;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    arg2 = ((api.K7.AnnotationUseSiteTarget) arg2).getRenderName();
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    iA2 = 58;
                    ((api.java.lang.StringBuilder) o1).append$3(iA2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                case 2:
                    arg2 = ((api.K7.AnnotationDescriptor) arg1).getType();
                    o1 = ((api.l8.DescriptorRendererImpl) self).w(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.l8.DescriptorRendererImpl) self).Z();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.l8.DescriptorRendererImpl) self).S0(arg1);
                    iA1 = ((api.l8.DescriptorRendererImpl) self).a0();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.java.util.Collection) o1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i9 = 112;
                    i10 = 0;
                    o10 = null;
                    o3 = ", ";
                    o4 = "(";
                    o5 = ")";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = o0;
                    api.f7.q.s0(o1, o2, o3, o4, o5, i6, o7, o8, i9, o10);
                case 6:
                    iA1 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    iA1 = api.A8.KotlinType$I.a(arg2);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.A8.KotlinType$G) arg2).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    iA1 = (arg1 instanceof api.J7.NotFoundClasses$b ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = " /* annotation class not found */";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 10:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** r0()Z */
    public static int r0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).T();
        return i0;
    }

    /** r1(LJ7/m;Ljava/lang/StringBuilder;Z)V */
    public static void r1(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        arg1 = ((api.J7.Named) arg1).getName();
        o0 = "getName(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.l8.DescriptorRendererImpl) self).v(arg1, arg3);
        ((api.java.lang.StringBuilder) arg2).append(arg1);
        return;
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).U();
        return i0;
    }

    /** s1(Ljava/lang/StringBuilder;LA8/G;)V */
    public static void s1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$G) arg2).M0();
                    i1 = (o0 instanceof api.A8.SpecialTypes$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.A8.SpecialTypes$a.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    iA2 = ((api.l8.DescriptorRendererImpl) self).t0();
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.A8.SpecialTypes$a) o0).S();
                    ((api.l8.DescriptorRendererImpl) self).t1(arg1, arg2);
                    block = 8; continue;
                case 6:
                    arg2 = ((api.A8.SpecialTypes$a) o0).V0();
                    ((api.l8.DescriptorRendererImpl) self).t1(arg1, arg2);
                    iA2 = ((api.l8.DescriptorRendererImpl) self).u0();
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    ((api.l8.DescriptorRendererImpl) self).P0(arg1, o0);
                case 8:
                    return;
                case 9:
                    ((api.l8.DescriptorRendererImpl) self).t1(arg1, arg2);
                    return;
            }
        }
    }

    /** t(Ljava/lang/String;Ljava/lang/String;LG7/h;)Ljava/lang/String; */
    public static Object t(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lowerRendered";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "upperRendered";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = api.l8.RenderingUtils.f(arg1, arg2);
                    i1 = 40;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg3 = "(";
                    i0 = 0;
                    o0 = null;
                    iA2 = api.N8.o.K(arg2, arg3, i0, i2, o3);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append$3(i1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ")!";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    return arg1;
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    iA1 = 33;
                    ((api.java.lang.StringBuilder) arg2).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    return arg1;
                case 4:
                    o0 = ((api.l8.DescriptorRendererImpl) self).T();
                    o4 = ((api.G7.KotlinBuiltIns) arg3).w();
                    o5 = "getCollection(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o0 = ((api.l8.ClassifierNamePolicy) o0).a(o4, self);
                    o4 = "Collection";
                    o0 = api.N8.o.Y0(o0, o4, o3, i2, o3);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = "Mutable";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    ((api.java.lang.StringBuilder) o6).append$3(i1);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    i5 = 41;
                    ((api.java.lang.StringBuilder) o6).append$3(i5);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    o4 = api.l8.RenderingUtils.d(arg1, o4, arg2, o0, o6);
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    return o4;
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o6 = "MutableMap.MutableEntry";
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o7 = "Map.Entry";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = "(Mutable)Map.(Mutable)Entry";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o7).$toString();
                    o0 = api.l8.RenderingUtils.d(arg1, o4, arg2, o6, o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    o0 = ((api.l8.DescriptorRendererImpl) self).T();
                    arg3 = ((api.G7.KotlinBuiltIns) arg3).j();
                    o4 = "getArray(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o4);
                    arg3 = ((api.l8.ClassifierNamePolicy) o0).a(arg3, self);
                    o0 = "Array";
                    arg3 = api.N8.o.Y0(arg3, o0, o3, i2, o3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    o2 = "Array<";
                    o2 = ((api.l8.DescriptorRendererImpl) self).N(o2);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    o3 = "Array<out ";
                    o3 = ((api.l8.DescriptorRendererImpl) self).N(o3);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg3);
                    arg3 = "Array<(out) ";
                    arg3 = ((api.l8.DescriptorRendererImpl) self).N(arg3);
                    ((api.java.lang.StringBuilder) o3).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o3).$toString();
                    arg3 = api.l8.RenderingUtils.d(arg1, o0, arg2, o2, arg3);
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append$3(i1);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = "..";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append$3(i5);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    return arg1;
            }
        }
    }

    /** t0()Z */
    public static int t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).V();
        return i0;
    }

    /** t1(Ljava/lang/StringBuilder;LA8/G;)V */
    public static void t1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.A8.KotlinType$y0 ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.l8.DescriptorRendererImpl) self).n();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$y0.class);
                    i0 = ((api.A8.KotlinType$y0) o0).O0();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = "<Not computed yet>";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
                case 4:
                    arg2 = ((api.A8.KotlinType$G) arg2).M0();
                    i0 = (arg2 instanceof api.A8.KotlinType$A ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$A.class);
                    arg2 = ((api.A8.KotlinType$A) arg2).T0(self, self);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    block = 8; continue;
                case 6:
                    i0 = (arg2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    ((api.l8.DescriptorRendererImpl) self).D1(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** u(Li8/d;)Ljava/lang/String; */
    public static Object u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.i8.FqNameUnsafe) arg1).h();
        o0 = "pathSegments(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.l8.DescriptorRendererImpl) self).g1(arg1);
        return arg1;
    }

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).W();
        return i0;
    }

    /** u1(LJ7/b;Ljava/lang/StringBuilder;)V */
    public static void u1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o1 = api.l8.DescriptorRenderer$e.OVERRIDE;
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.l8.DescriptorRendererImpl) self).O0(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.l8.DescriptorRendererImpl) self).g0();
                    o1 = api.l8.DescriptorRenderer$j.RENDER_OPEN;
                    if (o0 == o1) { block = 6; continue; }
                case 4:
                    i0 = 1;
                    o1 = "override";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, o1);
                    i0 = ((api.l8.DescriptorRendererImpl) self).D0();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "/*";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.J7.CallableMemberDescriptor) arg1).e();
                    iA1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.lang.StringBuilder) arg2).append(iA1);
                    arg1 = "*/ ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 6:
                    return;
            }
        }
    }

    /** v(Li8/f;Z)Ljava/lang/String; */
    public static Object v(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.l8.RenderingUtils.b(arg1);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).N(arg1);
                    i0 = ((api.l8.DescriptorRendererImpl) self).R();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.l8.DescriptorRendererImpl) self).y0();
                    o1 = api.l8.DescriptorRenderer$m.HTML;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "<b>";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "</b>";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 4:
                    return arg1;
            }
        }
    }

    /** v0()Z */
    public static int v0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).X();
        return i0;
    }

    /** v1(LJ7/L;Ljava/lang/StringBuilder;)V */
    public static void v1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.PackageFragmentDescriptor) arg1).d();
                    o1 = "package-fragment";
                    ((api.l8.DescriptorRendererImpl) self).w1(o0, o1, arg2);
                    i0 = ((api.l8.DescriptorRendererImpl) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = " in ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.J7.PackageFragmentDescriptor) arg1).b();
                    i0 = 0;
                    o0 = null;
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i0);
                case 2:
                    return;
            }
        }
    }

    /** w(LA8/G;)Ljava/lang/String; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.l8.DescriptorRendererImpl) self).z0();
        arg1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
        ((api.l8.DescriptorRendererImpl) self).s1(o0, arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).Y();
        return i0;
    }

    /** w1(Li8/c;Ljava/lang/String;Ljava/lang/StringBuilder;)V */
    public static void w1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.l8.DescriptorRendererImpl) self).k1(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg1 = ((api.i8.FqName) arg1).j();
                    arg2 = "toUnsafe(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg1 = ((api.l8.DescriptorRendererImpl) self).u(arg1);
                    iA2 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA2 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = " ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                case 2:
                    return;
            }
        }
    }

    /** x(LA8/l0;)Ljava/lang/String; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "typeProjection";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = api.f7.q.e(arg1);
        ((api.l8.DescriptorRendererImpl) self).L(o0, arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** x0()Z */
    public static int x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        i0 = ((api.l8.DescriptorRendererOptionsImpl) o0).Z();
        return i0;
    }

    /** x1(LJ7/Q;Ljava/lang/StringBuilder;)V */
    public static void x1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.PackageViewDescriptor) arg1).d();
                    o1 = "package";
                    ((api.l8.DescriptorRendererImpl) self).w1(o0, o1, arg2);
                    i0 = ((api.l8.DescriptorRendererImpl) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = " in context of ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.J7.PackageViewDescriptor) arg1).o0();
                    i0 = 0;
                    o0 = null;
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i0);
                case 2:
                    return;
            }
        }
    }

    /** y0()Ll8/m; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).a0();
        return o0;
    }

    /** y1(Ljava/lang/StringBuilder;LJ7/T;)V */
    public static void y1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.T) arg2).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.l8.DescriptorRendererImpl) self).y1(arg1, o0);
                    i0 = 46;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o0 = ((api.J7.T) arg2).b();
                    o0 = ((api.J7.Named) o0).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.l8.DescriptorRendererImpl) self).v(o0, i1);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.J7.T) arg2).b();
                    o0 = ((api.J7.ClassifierDescriptor) o0).h();
                    o1 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.l8.DescriptorRendererImpl) self).J1(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 3:
                    arg2 = ((api.J7.T) arg2).a();
                    arg2 = ((api.l8.DescriptorRendererImpl) self).I1(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    return;
            }
        }
    }

    /** z0()Lkotlin/jvm/functions/Function1; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l8.DescriptorRendererImpl) self).l;
        o0 = ((api.l8.DescriptorRendererOptionsImpl) o0).b0();
        return o0;
    }

    /** z1(LJ7/V;Ljava/lang/StringBuilder;)V */
    public static void z1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l8.DescriptorRendererImpl) self).x0();
                    o1 = "getTypeParameters(...)";
                    i2 = 1;
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    i0 = ((api.l8.DescriptorRendererImpl) self).w0();
                    if (i0 != 0) { block = 10; continue; }
                case 2:
                    ((api.l8.DescriptorRendererImpl) self).A1(arg1, arg2);
                    o0 = ((api.J7.CallableDescriptor) arg1).j0();
                    o3 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.l8.DescriptorRendererImpl) self).c1(o0, arg2);
                    o0 = ((api.J7.MemberDescriptor) arg1).getVisibility();
                    o3 = "getVisibility(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    ((api.l8.DescriptorRendererImpl) self).U1(o0, arg2);
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o3 = api.l8.DescriptorRenderer$e.CONST;
                    i0 = ((api.java.util.Set) o0).contains(o3);
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.J7.VariableDescriptor) arg1).isConst();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i3;
                case 6:
                    o4 = "const";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i0, o4);
                    ((api.l8.DescriptorRendererImpl) self).m1(arg1, arg2);
                    ((api.l8.DescriptorRendererImpl) self).p1(arg1, arg2);
                    ((api.l8.DescriptorRendererImpl) self).u1(arg1, arg2);
                    o0 = ((api.l8.DescriptorRendererImpl) self).d0();
                    o4 = api.l8.DescriptorRenderer$e.LATEINIT;
                    i0 = ((api.java.util.Set) o0).contains(o4);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.J7.VariableDescriptor) arg1).k0();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i3 = i2;
                case 9:
                    o0 = "lateinit";
                    ((api.l8.DescriptorRendererImpl) self).q1(arg2, i3, o0);
                    ((api.l8.DescriptorRendererImpl) self).l1(arg1, arg2);
                case 10:
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    api.l8.DescriptorRendererImpl.Q1(o4, o5, o6, i7, i8, o9);
                    o0 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    ((api.l8.DescriptorRendererImpl) self).O1(o0, arg2, i2);
                    ((api.l8.DescriptorRendererImpl) self).B1(arg1, arg2);
                case 11:
                    ((api.l8.DescriptorRendererImpl) self).r1(arg1, arg2, i2);
                    o0 = ": ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.J7.ValueDescriptor) arg1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = ((api.l8.DescriptorRendererImpl) self).w(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.l8.DescriptorRendererImpl) self).C1(arg1, arg2);
                    ((api.l8.DescriptorRendererImpl) self).j1(arg1, arg2);
                    arg1 = ((api.J7.CallableDescriptor) arg1).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    ((api.l8.DescriptorRendererImpl) self).V1(arg1, arg2);
                    return;
            }
        }
    }
}
