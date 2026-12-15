package lowered.I7;

/** KotlinTypeFactory.kt (I7.H) */
public final class KotlinTypeFactory$H {
    /** LI7/H; */
    public static Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.KotlinTypeFactory$H.$allocate();
        ((api.I7.KotlinTypeFactory$H) o0).$init();
        api.I7.KotlinTypeFactory$H.a = o0;
        o0 = api.I7.KotlinTypeFactory$a.e;
        api.I7.KotlinTypeFactory$H.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LI7/H;LI7/h0;LJ7/g;Ljava/util/List;)LI7/H$b; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.I7.KotlinTypeFactory$H) arg1).f(arg2, arg3, arg4);
        return arg1;
    }

    /** b(LR6/f0;Ljava/util/List;)LI7/O; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.I7.TypeAliasExpander.$allocate();
        o1 = api.I7.TypeAliasExpansionReportStrategy$a.a;
        i2 = 0;
        o2 = null;
        ((api.I7.TypeAliasExpander) o0).$init(o1, i2);
        o1 = api.I7.TypeAliasExpansion.e;
        i2 = 0;
        o2 = null;
        arg1 = ((api.I7.TypeAliasExpansion$a) o1).a(o2, arg1, arg2);
        arg2 = api.I7.TypeAttributes$d0.i;
        arg2 = ((api.I7.TypeAttributes$a) arg2).i();
        arg1 = ((api.I7.TypeAliasExpander) o0).i(arg1, arg2);
        return arg1;
    }

    /** d(LI7/O;LI7/O;)LI7/w0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lowerBound";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "upperBound";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.I7.B.$allocate();
                    ((api.I7.B) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** e(LI7/d0;Lw7/n;Z)LI7/O; */
    public static Object e(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.n6.q.m();
        o1 = api.K7.ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE;
        o2 = "unknown integer literal type";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
        i3 = 1;
        o1 = api.K7.ErrorUtils.a(o1, i3, o2);
        arg1 = api.I7.KotlinTypeFactory$H.k(arg1, arg2, o0, arg3, o1);
        return arg1;
    }

    /** g(LI7/d0;LR6/e;Ljava/util/List;)LI7/O; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o2 = ((api.R6.ClassifierDescriptor) arg2).h();
        arg2 = "getTypeConstructor(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, arg2);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o3 = arg3;
        arg1 = api.I7.KotlinTypeFactory$H.j(o1, o2, o3, i4, o5, i6, o7);
        return arg1;
    }

    /** h(LI7/d0;LI7/h0;Ljava/util/List;Z)LI7/O; */
    public static Object h(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        i4 = arg4;
        arg1 = api.I7.KotlinTypeFactory$H.j(o1, o2, o3, i4, o5, i6, o7);
        return arg1;
    }

    /** i(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;)LI7/O; */
    public static Object i(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = ((api.P7.ArrayMapOwner$a) arg1).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (arg4 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.I7.TypeConstructor) arg2).q();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.I7.TypeConstructor) arg2).q();
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    arg1 = ((api.R6.ClassifierDescriptor) arg1).r();
                    arg2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
                case 5:
                    o0 = api.I7.KotlinTypeFactory$H.a;
                    o5 = ((api.I7.KotlinTypeFactory$H) o0).c(arg2, arg3, arg5);
                    o6 = api.I7.KotlinTypeFactory$c.$allocate();
                    ((api.I7.KotlinTypeFactory$c) o6).$init(arg2, arg3, arg1, arg4);
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    arg1 = api.I7.KotlinTypeFactory$H.l(o1, o2, o3, i4, o5, o6);
                    return arg1;
            }
        }
    }

    /** j(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;ILjava/lang/Object;)LI7/O; */
    public static Object j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg5 = null;
                case 2:
                    arg1 = api.I7.KotlinTypeFactory$H.i(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** k(LI7/d0;LI7/h0;Ljava/util/List;ZLB7/h;)LI7/O; */
    public static Object k(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "memberScope";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = api.I7.KotlinTypeFactory$P.$allocate();
                    o7 = api.I7.KotlinTypeFactory$d.$allocate();
                    o1 = o7;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg1;
                    i5 = arg4;
                    o6 = arg5;
                    ((api.I7.KotlinTypeFactory$d) o1).$init(o2, o3, o4, i5, o6);
                    o1 = o0;
                    i4 = arg4;
                    o5 = arg5;
                    o6 = o7;
                    ((api.I7.KotlinTypeFactory$P) o1).$init(o2, o3, i4, o5, o6);
                    iA1 = ((api.P7.ArrayMapOwner$a) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.I7.KotlinTypeFactory$Q.$allocate();
                    ((api.I7.KotlinTypeFactory$Q) arg2).$init(o0, arg1);
                    o0 = arg2;
                case 3:
                    return o0;
            }
        }
    }

    /** l(LI7/d0;LI7/h0;Ljava/util/List;ZLB7/h;Lkotlin/jvm/functions/Function1;)LI7/O; */
    public static Object l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "memberScope";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = "refinedTypeFactory";
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
                    o0 = api.I7.KotlinTypeFactory$P.$allocate();
                    o1 = o0;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.I7.KotlinTypeFactory$P) o1).$init(o2, o3, i4, o5, o6);
                    iA1 = ((api.P7.ArrayMapOwner$a) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.I7.KotlinTypeFactory$Q.$allocate();
                    ((api.I7.KotlinTypeFactory$Q) arg2).$init(o0, arg1);
                    o0 = arg2;
                case 3:
                    return o0;
            }
        }
    }

    /** c(LI7/h0;Ljava/util/List;LJ7/g;)LB7/h; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.TypeConstructor) arg1).q();
                    i1 = (o0 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeParameterDescriptor.class);
                    arg1 = ((api.R6.ClassifierDescriptor) o0).r();
                    arg1 = ((api.I7.KotlinType$G) arg1).o();
                    block = 10; continue;
                case 2:
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg3 = api.y7.DescriptorUtils.p(o0);
                    arg3 = api.y7.DescriptorUtils.o(arg3);
                case 5:
                    i1 = ((api.java.util.List) arg2).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    arg1 = api.U6.ModuleAwareClassDescriptor$u.b(o0, arg3);
                    block = 10; continue;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o1 = api.I7.TypeSubstitution$i0.c;
                    arg1 = ((api.I7.TypeSubstitution$a$i0$a) o1).b(arg1, arg2);
                    arg1 = api.U6.ModuleAwareClassDescriptor$u.a(o0, arg1, arg3);
                    block = 10; continue;
                case 8:
                    iA2 = (o0 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    arg1 = api.K7.ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeAliasDescriptor.class);
                    arg2 = ((api.R6.Named) o0).getName();
                    arg2 = ((api.q7.Name) arg2).$toString();
                    arg3 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    iA3 = 1;
                    arg1 = api.K7.ErrorUtils.a(arg1, iA3, arg2);
                case 10:
                    return arg1;
                case 11:
                    iA2 = (arg1 instanceof api.I7.IntersectionTypeConstructor ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.IntersectionTypeConstructor.class);
                    arg1 = ((api.I7.IntersectionTypeConstructor) arg1).c();
                    return arg1;
                case 13:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Unsupported classifier: ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append$2(o0);
                    o0 = " for constructor: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** f(LI7/h0;LJ7/g;Ljava/util/List;)LI7/H$b; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.J7.KotlinTypeRefiner$g) arg2).f(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i1 = (arg1 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.I7.KotlinTypeFactory$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeAliasDescriptor.class);
                    arg1 = api.I7.KotlinTypeFactory$H.b(arg1, arg3);
                    ((api.I7.KotlinTypeFactory$b) arg2).$init(arg1, o0);
                    return arg2;
                case 5:
                    arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
                    arg1 = ((api.I7.TypeConstructor) arg1).p(arg2);
                    arg2 = "refine(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg2 = api.I7.KotlinTypeFactory$b.$allocate();
                    ((api.I7.KotlinTypeFactory$b) arg2).$init(o0, arg1);
                    return arg2;
                case 6:
                    return o0;
            }
        }
    }
}
