package lowered.A8;

/** TypeAliasExpander.kt (A8.Y) */
public final class TypeAliasExpander {
    /** LA8/Y$a; */
    public static Object c;
    /** LA8/Y; */
    public static Object d;
    /** LA8/a0; */
    public Object a;
    public boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.A8.TypeAliasExpander$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A8.TypeAliasExpander$a) o0).$init(o1);
        api.A8.TypeAliasExpander.c = o0;
        o0 = api.A8.TypeAliasExpander.$allocate();
        o1 = api.A8.TypeAliasExpansionReportStrategy$a.a;
        i2 = 0;
        o2 = null;
        ((api.A8.TypeAliasExpander) o0).$init(o1, i2);
        api.A8.TypeAliasExpander.d = o0;
        return;
    }

    /** <init>(LA8/a0;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "reportStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A8.TypeAliasExpander) self).a = arg1;
        ((api.A8.TypeAliasExpander) self).b = arg2;
        return;
    }

    /** a(LK7/g;LK7/g;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.K7.AnnotationDescriptor.class);
                    o1 = ((api.K7.AnnotationDescriptor) o1).d();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.K7.AnnotationDescriptor.class);
                    o1 = ((api.K7.AnnotationDescriptor) arg2).d();
                    i1 = ((api.java.util.HashSet) o0).contains(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    o1 = ((api.A8.TypeAliasExpander) self).a;
                    ((api.A8.TypeAliasExpansionReportStrategy) o1).c(arg2);
                    block = 4; continue;
                case 7:
                    return;
            }
        }
    }

    /** b(LA8/G;LA8/G;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.TypeSubstitutor.f(arg2);
                    o1 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg2 = ((api.A8.KotlinType$G) arg2).H0();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    i3 = i1 + 1;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o2 = bridge.Runtime.cast(o2, api.A8.TypeProjection.class);
                    i4 = ((api.A8.TypeProjection) o2).b();
                    if (i4 != 0) { block = 8; continue; }
                case 5:
                    o4 = ((api.A8.TypeProjection) o2).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    i4 = api.F8.TypeUtils.d(o4);
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.A8.KotlinType$G) arg1).H0();
                    o4 = ((api.java.util.List) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.A8.TypeProjection.class);
                    o6 = ((api.A8.KotlinType$G) arg1).J0();
                    o6 = ((api.A8.TypeConstructor) o6).getParameters();
                    o1 = ((api.java.util.List) o6).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.J7.TypeParameterDescriptor.class);
                    i6 = ((api.A8.TypeAliasExpander) self).b;
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o6 = ((api.A8.TypeAliasExpander) self).a;
                    o4 = ((api.A8.TypeProjection) o4).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o2 = ((api.A8.TypeProjection) o2).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    ((api.A8.TypeAliasExpansionReportStrategy) o6).b(o0, o4, o2, o1);
                case 8:
                    i1 = i3;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** c(LA8/v;LA8/d0;)LA8/v; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.A8.TypeAliasExpander) self).h(arg1, arg2);
        arg1 = ((api.A8.v) arg1).W0(arg2);
        return arg1;
    }

    /** d(LA8/O;LA8/d0;)LA8/O; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A8.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.A8.TypeAliasExpander) self).h(arg1, arg2);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.A8.TypeSubstitution$p0.f(arg1, o1, arg2, i0, o1);
                case 3:
                    return arg1;
            }
        }
    }

    /** e(LA8/O;LA8/G;)LA8/O; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.A8.KotlinType$G) arg2).K0();
        arg1 = api.A8.TypeUtils.r(arg1, iA2);
        arg2 = "makeNullableIfNeeded(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** f(LA8/O;LA8/G;)LA8/O; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.A8.TypeAliasExpander) self).e(arg1, arg2);
        arg2 = ((api.A8.KotlinType$G) arg2).I0();
        arg1 = ((api.A8.TypeAliasExpander) self).d(arg1, arg2);
        return arg1;
    }

    /** g(LA8/Z;LA8/d0;Z)LA8/O; */
    public static Object g(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.A8.TypeAliasExpansion) arg1).b();
        o0 = ((api.J7.ClassifierDescriptor) o0).h();
        o1 = "getTypeConstructor(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        arg1 = ((api.A8.TypeAliasExpansion) arg1).a();
        o1 = api.t8.MemberScope$b$h$b.b;
        arg1 = api.A8.KotlinTypeFactory$H.k(arg2, o0, arg1, arg3, o1);
        return arg1;
    }

    /** h(LA8/G;LA8/d0;)LA8/d0; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A8.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.A8.KotlinType$G) arg1).I0();
                    return arg1;
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).I0();
                    arg1 = ((api.A8.TypeAttributes$d0) arg2).g(arg1);
                    return arg1;
            }
        }
    }

    /** i(LA8/Z;LA8/d0;)LA8/O; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "typeAliasExpansion";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i5 = 0;
        o5 = null;
        i6 = 1;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        arg1 = ((api.A8.TypeAliasExpander) o1).k(o2, o3, i4, i5, i6);
        return arg1;
    }

    /** j(LA8/l0;LA8/Z;I)LA8/l0; */
    public static Object j(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, oA3 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeProjection) arg1).getType();
                    o0 = ((api.A8.KotlinType$G) o0).M0();
                    i1 = api.A8.w.a(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.A8.TypeSubstitution$p0.a(o0);
                    i1 = api.A8.KotlinType$I.a(o0);
                    if (i1 != 0) { block = 20; continue; }
                case 3:
                    i1 = api.F8.TypeUtils.z(o0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    o1 = ((api.A8.KotlinType$G) o0).J0();
                    o2 = ((api.A8.TypeConstructor) o1).r();
                    o3 = ((api.A8.TypeConstructor) o1).getParameters();
                    ((api.java.util.List) o3).size();
                    o3 = ((api.A8.KotlinType$G) o0).H0();
                    ((api.java.util.List) o3).size();
                    i3 = (o2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 20; continue;
                case 7:
                    i3 = (o2 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.J7.TypeAliasDescriptor.class);
                    i3 = ((api.A8.TypeAliasExpansion) arg2).d(o2);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.A8.TypeAliasExpander) self).a;
                    ((api.A8.TypeAliasExpansionReportStrategy) arg1).a(o2);
                    arg1 = api.A8.TypeProjectionImpl.$allocate();
                    arg2 = api.A8.Variance.INVARIANT;
                    oA3 = api.C8.ErrorTypeKind.RECURSIVE_TYPE_ALIAS;
                    o0 = ((api.J7.Named) o2).getName();
                    o0 = ((api.i8.Name) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                    oA3 = api.C8.ErrorUtils.d(oA3, o0);
                    ((api.A8.TypeProjectionImpl) arg1).$init(arg2, oA3);
                    return arg1;
                case 10:
                    o3 = ((api.A8.KotlinType$G) o0).H0();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                    i5 = 0;
                    o5 = null;
                case 11:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 15; continue; }
                case 12:
                    o6 = ((api.java.util.Iterator) o3).next();
                    i7 = i5 + 1;
                    if (i5 >= 0) { block = 14; continue; }
                case 13:
                    api.f7.q.w();
                case 14:
                    o6 = bridge.Runtime.cast(o6, api.A8.TypeProjection.class);
                    o8 = ((api.A8.TypeConstructor) o1).getParameters();
                    o5 = ((api.java.util.List) o8).get(i5);
                    o5 = bridge.Runtime.cast(o5, api.J7.TypeParameterDescriptor.class);
                    i8 = arg3 + 1;
                    o5 = ((api.A8.TypeAliasExpander) self).l(o6, arg2, o5, i8);
                    ((api.java.util.Collection) o4).add(o5);
                    i5 = i7;
                    block = 11; continue;
                case 15:
                    o1 = api.A8.TypeAliasExpansion.e;
                    o6 = ((api.A8.TypeAliasExpansion$a) o1).a(arg2, o2, o4);
                    o7 = ((api.A8.KotlinType$G) o0).I0();
                    i8 = ((api.A8.KotlinType$G) o0).K0();
                    i9 = arg3 + 1;
                    i10 = 0;
                    o10 = null;
                    o5 = self;
                    o1 = ((api.A8.TypeAliasExpander) o5).k(o6, o7, i8, i9, i10);
                    arg2 = ((api.A8.TypeAliasExpander) self).m(o0, arg2, arg3);
                    arg3 = api.A8.w.a(o1);
                    if (arg3 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o1 = api.A8.SpecialTypes$T.j(o1, arg2);
                case 18:
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.A8.TypeProjection) arg1).a();
                    ((api.A8.TypeProjectionImpl) arg2).$init(arg1, o1);
                    arg1 = arg2;
                    block = 20; continue;
                case 19:
                    arg2 = ((api.A8.TypeAliasExpander) self).m(o0, arg2, arg3);
                    ((api.A8.TypeAliasExpander) self).b(o0, arg2);
                    oA3 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.A8.TypeProjection) arg1).a();
                    ((api.A8.TypeProjectionImpl) oA3).$init(arg1, arg2);
                    arg1 = oA3;
                case 20:
                    return arg1;
            }
        }
    }

    /** k(LA8/Z;LA8/d0;ZIZ)LA8/O; */
    public static Object k(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = api.A8.Variance.INVARIANT;
                    o2 = ((api.A8.TypeAliasExpansion) arg1).b();
                    o2 = ((api.J7.TypeAliasDescriptor) o2).a0();
                    ((api.A8.TypeProjectionImpl) o0).$init(o1, o2);
                    i1 = 0;
                    o1 = null;
                    oA4 = ((api.A8.TypeAliasExpander) self).l(o0, arg1, o1, arg4);
                    o0 = ((api.A8.TypeProjection) oA4).getType();
                    o1 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.A8.TypeSubstitution$p0.a(o0);
                    i1 = api.A8.KotlinType$I.a(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    ((api.A8.TypeProjection) oA4).a();
                    oA4 = ((api.A8.KotlinType$G) o0).getAnnotations();
                    o1 = api.A8.AnnotationsTypeAttribute$k.a(arg2);
                    ((api.A8.TypeAliasExpander) self).a(oA4, o1);
                    oA4 = ((api.A8.TypeAliasExpander) self).d(o0, arg2);
                    oA4 = api.A8.TypeUtils.r(oA4, arg3);
                    o0 = "let(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA4, o0);
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.A8.TypeAliasExpander) self).g(arg1, arg2, arg3);
                    oA4 = api.A8.SpecialTypes$T.j(oA4, arg1);
                case 4:
                    return oA4;
            }
        }
    }

    /** l(LA8/l0;LA8/Z;LJ7/g0;I)LA8/l0; */
    public static Object l(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.TypeAliasExpander.c;
                    o1 = ((api.A8.TypeAliasExpansion) arg2).b();
                    api.A8.TypeAliasExpander$a.a(o0, arg4, o1);
                    i0 = ((api.A8.TypeProjection) arg1).b();
                    o1 = "makeStarProjection(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    arg1 = api.A8.TypeUtils.s(arg3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    return arg1;
                case 2:
                    o0 = ((api.A8.TypeProjection) arg1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = ((api.A8.KotlinType$G) o0).J0();
                    o2 = ((api.A8.TypeAliasExpansion) arg2).c(o2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.A8.TypeAliasExpander) self).j(arg1, arg2, arg4);
                    return arg1;
                case 4:
                    arg4 = ((api.A8.TypeProjection) o2).b();
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    arg1 = api.A8.TypeUtils.s(arg3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    return arg1;
                case 6:
                    oA4 = ((api.A8.TypeProjection) o2).getType();
                    oA4 = ((api.A8.KotlinType$G) oA4).M0();
                    o1 = ((api.A8.TypeProjection) o2).a();
                    o2 = "getProjectionKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    arg1 = ((api.A8.TypeProjection) arg1).a();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    if (arg1 != o1) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    o2 = api.A8.Variance.INVARIANT;
                    if (arg1 != o2) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    o1 = arg1;
                    block = 13; continue;
                case 12:
                    arg1 = ((api.A8.TypeAliasExpander) self).a;
                    o2 = ((api.A8.TypeAliasExpansion) arg2).b();
                    ((api.A8.TypeAliasExpansionReportStrategy) arg1).d(o2, arg3, oA4);
                case 13:
                    if (arg3 == null) { block = 15; continue; }
                case 14:
                    arg1 = ((api.J7.TypeParameterDescriptor) arg3).n();
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    arg1 = api.A8.Variance.INVARIANT;
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    if (arg1 != o1) { block = 18; continue; }
                case 17:
                    block = 23; continue;
                case 18:
                    o2 = api.A8.Variance.INVARIANT;
                    if (arg1 != o2) { block = 20; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    if (o1 != o2) { block = 22; continue; }
                case 21:
                    o1 = o2;
                    block = 23; continue;
                case 22:
                    arg1 = ((api.A8.TypeAliasExpander) self).a;
                    arg2 = ((api.A8.TypeAliasExpansion) arg2).b();
                    ((api.A8.TypeAliasExpansionReportStrategy) arg1).d(arg2, arg3, oA4);
                case 23:
                    arg1 = ((api.A8.KotlinType$G) o0).getAnnotations();
                    arg2 = ((api.A8.KotlinType$G) oA4).getAnnotations();
                    ((api.A8.TypeAliasExpander) self).a(arg1, arg2);
                    iA1 = (oA4 instanceof api.A8.v ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    oA4 = bridge.Runtime.cast(oA4, api.A8.v.class);
                    arg1 = ((api.A8.KotlinType$G) o0).I0();
                    arg1 = ((api.A8.TypeAliasExpander) self).c(oA4, arg1);
                    block = 26; continue;
                case 25:
                    arg1 = api.A8.TypeSubstitution$p0.a(oA4);
                    arg1 = ((api.A8.TypeAliasExpander) self).f(arg1, o0);
                case 26:
                    arg2 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) arg2).$init(o1, arg1);
                    return arg2;
            }
        }
    }

    /** m(LA8/O;LA8/Z;I)LA8/O; */
    public static Object m(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, oA3 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o1 = ((api.A8.KotlinType$G) arg1).H0();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    api.f7.q.w();
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.A8.TypeProjection.class);
                    o6 = ((api.A8.TypeConstructor) o0).getParameters();
                    o3 = ((api.java.util.List) o6).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.J7.TypeParameterDescriptor.class);
                    i6 = arg3 + 1;
                    o3 = ((api.A8.TypeAliasExpander) self).l(o4, arg2, o3, i6);
                    i6 = ((api.A8.TypeProjection) o3).b();
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o6 = api.A8.TypeProjectionImpl.$allocate();
                    o7 = ((api.A8.TypeProjection) o3).a();
                    o3 = ((api.A8.TypeProjection) o3).getType();
                    o4 = ((api.A8.TypeProjection) o4).getType();
                    i4 = ((api.A8.KotlinType$G) o4).K0();
                    o3 = api.A8.TypeUtils.q(o3, i4);
                    ((api.A8.TypeProjectionImpl) o6).$init(o7, o3);
                    o3 = o6;
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    i3 = i5;
                    block = 1; continue;
                case 8:
                    iA2 = 2;
                    arg3 = 0;
                    oA3 = null;
                    arg1 = api.A8.TypeSubstitution$p0.f(arg1, o2, oA3, iA2, oA3);
                    return arg1;
            }
        }
    }
}
