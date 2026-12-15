package lowered.A8;

/** KotlinTypeFactory.kt (A8.H) */
public final class KotlinTypeFactory$H {
    /** LA8/H; */
    public static Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.A8.KotlinTypeFactory$H.$allocate();
        ((api.A8.KotlinTypeFactory$H) o0).$init();
        api.A8.KotlinTypeFactory$H.a = o0;
        o0 = api.A8.KotlinTypeFactory$a.e;
        api.A8.KotlinTypeFactory$H.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LA8/H;LA8/h0;LB8/g;Ljava/util/List;)LA8/H$b; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.A8.KotlinTypeFactory$H) arg1).f(arg2, arg3, arg4);
        return arg1;
    }

    /** b(LJ7/f0;Ljava/util/List;)LA8/O; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.A8.TypeAliasExpander.$allocate();
        o1 = api.A8.TypeAliasExpansionReportStrategy$a.a;
        i2 = 0;
        o2 = null;
        ((api.A8.TypeAliasExpander) o0).$init(o1, i2);
        o1 = api.A8.TypeAliasExpansion.e;
        i2 = 0;
        o2 = null;
        arg1 = ((api.A8.TypeAliasExpansion$a) o1).a(o2, arg1, arg2);
        arg2 = api.A8.TypeAttributes$d0.i;
        arg2 = ((api.A8.TypeAttributes$a) arg2).i();
        arg1 = ((api.A8.TypeAliasExpander) o0).i(arg1, arg2);
        return arg1;
    }

    /** d(LA8/O;LA8/O;)LA8/w0; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lowerBound";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "upperBound";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.A8.B.$allocate();
                    ((api.A8.B) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** e(LA8/d0;Lo8/n;Z)LA8/O; */
    public static Object e(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.f7.q.m();
        o1 = api.C8.ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE;
        o2 = "unknown integer literal type";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
        i3 = 1;
        o1 = api.C8.ErrorUtils.a(o1, i3, o2);
        arg1 = api.A8.KotlinTypeFactory$H.k(arg1, arg2, o0, arg3, o1);
        return arg1;
    }

    /** g(LA8/d0;LJ7/e;Ljava/util/List;)LA8/O; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "descriptor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o2 = ((api.J7.ClassifierDescriptor) arg2).h();
        arg2 = "getTypeConstructor(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, arg2);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o3 = arg3;
        arg1 = api.A8.KotlinTypeFactory$H.j(o1, o2, o3, i4, o5, i6, o7);
        return arg1;
    }

    /** h(LA8/d0;LA8/h0;Ljava/util/List;Z)LA8/O; */
    public static Object h(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "attributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i6 = 16;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        i4 = arg4;
        arg1 = api.A8.KotlinTypeFactory$H.j(o1, o2, o3, i4, o5, i6, o7);
        return arg1;
    }

    /** i(LA8/d0;LA8/h0;Ljava/util/List;ZLB8/g;)LA8/O; */
    public static Object i(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = ((api.H8.ArrayMapOwner$a) arg1).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg3).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (arg4 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.A8.TypeConstructor) arg2).r();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.A8.TypeConstructor) arg2).r();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).r();
                    arg2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
                case 5:
                    o0 = api.A8.KotlinTypeFactory$H.a;
                    o5 = ((api.A8.KotlinTypeFactory$H) o0).c(arg2, arg3, arg5);
                    o6 = api.A8.KotlinTypeFactory$c.$allocate();
                    ((api.A8.KotlinTypeFactory$c) o6).$init(arg2, arg3, arg1, arg4);
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    arg1 = api.A8.KotlinTypeFactory$H.l(o1, o2, o3, i4, o5, o6);
                    return arg1;
            }
        }
    }

    /** j(LA8/d0;LA8/h0;Ljava/util/List;ZLB8/g;ILjava/lang/Object;)LA8/O; */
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
                    arg1 = api.A8.KotlinTypeFactory$H.i(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** k(LA8/d0;LA8/h0;Ljava/util/List;ZLt8/h;)LA8/O; */
    public static Object k(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "memberScope";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = api.A8.KotlinTypeFactory$P.$allocate();
                    o7 = api.A8.KotlinTypeFactory$d.$allocate();
                    o1 = o7;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg1;
                    i5 = arg4;
                    o6 = arg5;
                    ((api.A8.KotlinTypeFactory$d) o1).$init(o2, o3, o4, i5, o6);
                    o1 = o0;
                    i4 = arg4;
                    o5 = arg5;
                    o6 = o7;
                    ((api.A8.KotlinTypeFactory$P) o1).$init(o2, o3, i4, o5, o6);
                    iA1 = ((api.H8.ArrayMapOwner$a) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.A8.KotlinTypeFactory$Q.$allocate();
                    ((api.A8.KotlinTypeFactory$Q) arg2).$init(o0, arg1);
                    o0 = arg2;
                case 3:
                    return o0;
            }
        }
    }

    /** l(LA8/d0;LA8/h0;Ljava/util/List;ZLt8/h;Lkotlin/jvm/functions/Function1;)LA8/O; */
    public static Object l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "attributes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "memberScope";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "refinedTypeFactory";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = api.A8.KotlinTypeFactory$P.$allocate();
                    o1 = o0;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    ((api.A8.KotlinTypeFactory$P) o1).$init(o2, o3, i4, o5, o6);
                    iA1 = ((api.H8.ArrayMapOwner$a) arg1).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.A8.KotlinTypeFactory$Q.$allocate();
                    ((api.A8.KotlinTypeFactory$Q) arg2).$init(o0, arg1);
                    o0 = arg2;
                case 3:
                    return o0;
            }
        }
    }

    /** c(LA8/h0;Ljava/util/List;LB8/g;)Lt8/h; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeConstructor) arg1).r();
                    i1 = (o0 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.TypeParameterDescriptor.class);
                    arg1 = ((api.J7.ClassifierDescriptor) o0).r();
                    arg1 = ((api.A8.KotlinType$G) arg1).p();
                    block = 10; continue;
                case 2:
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg3 = api.q8.DescriptorUtils.p(o0);
                    arg3 = api.q8.DescriptorUtils.o(arg3);
                case 5:
                    i1 = ((api.java.util.List) arg2).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    arg1 = api.M7.ModuleAwareClassDescriptor$u.b(o0, arg3);
                    block = 10; continue;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    o1 = api.A8.TypeSubstitution$i0.c;
                    arg1 = ((api.A8.TypeSubstitution$a$i0$a) o1).b(arg1, arg2);
                    arg1 = api.M7.ModuleAwareClassDescriptor$u.a(o0, arg1, arg3);
                    block = 10; continue;
                case 8:
                    iA2 = (o0 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    arg1 = api.C8.ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
                    o0 = bridge.Runtime.cast(o0, api.J7.TypeAliasDescriptor.class);
                    arg2 = ((api.J7.Named) o0).getName();
                    arg2 = ((api.i8.Name) arg2).$toString();
                    arg3 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    iA3 = 1;
                    arg1 = api.C8.ErrorUtils.a(arg1, iA3, arg2);
                case 10:
                    return arg1;
                case 11:
                    iA2 = (arg1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.IntersectionTypeConstructor.class);
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).c();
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

    /** f(LA8/h0;LB8/g;Ljava/util/List;)LA8/H$b; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.B8.KotlinTypeRefiner$g) arg2).f(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i1 = (arg1 instanceof api.J7.TypeAliasDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.A8.KotlinTypeFactory$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeAliasDescriptor.class);
                    arg1 = api.A8.KotlinTypeFactory$H.b(arg1, arg3);
                    ((api.A8.KotlinTypeFactory$b) arg2).$init(arg1, o0);
                    return arg2;
                case 5:
                    arg1 = ((api.J7.ClassifierDescriptor) arg1).h();
                    arg1 = ((api.A8.TypeConstructor) arg1).q(arg2);
                    arg2 = "refine(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = api.A8.KotlinTypeFactory$b.$allocate();
                    ((api.A8.KotlinTypeFactory$b) arg2).$init(o0, arg1);
                    return arg2;
                case 6:
                    return o0;
            }
        }
    }
}
