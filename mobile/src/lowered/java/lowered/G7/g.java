package lowered.G7;

/** functionTypes.kt (G7.g) */
public final class g {

    /** a(LA8/G;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    o0 = api.G7.StandardNames$a.D;
                    arg1 = ((api.K7.Annotations$g) arg1).f(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg1 = ((api.K7.AnnotationDescriptor) arg1).a();
                    o0 = api.G7.StandardNames.o;
                    arg1 = api.f7.L.i(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o8.g.class);
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.o8.m.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                    return iA0;
            }
        }
    }

    /** b(LG7/h;LK7/g;LA8/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;Z)LA8/O; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, iA2 = 0, iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "contextReceiverTypes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "parameterTypes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "returnType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    o0 = arg3;
                    o1 = arg4;
                    o2 = arg5;
                    o3 = arg6;
                    o4 = arg7;
                    o5 = arg1;
                    arg6 = api.G7.g.g(o0, o1, o2, o3, o4, o5);
                    iA4 = ((api.java.util.List) arg5).size();
                    iA6 = ((api.java.util.List) arg4).size();
                    iA4 = iA4 + iA6;
                    iA6 = 1;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = iA6;
                case 3:
                    iA4 = iA4 + i0;
                    arg5 = api.G7.g.f(arg1, iA4, arg8);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.G7.g.u(arg2, arg1);
                case 5:
                    iA2 = ((api.java.util.Collection) arg4).isEmpty();
                    iA2 = iA2 ^ iA6;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    iA2 = ((api.java.util.List) arg4).size();
                    arg2 = api.G7.g.t(arg2, arg1, iA2);
                case 7:
                    arg1 = api.A8.TypeAttributes$e0.b(arg2);
                    arg1 = api.A8.KotlinTypeFactory$H.g(arg1, arg5, arg6);
                    return arg1;
            }
        }
    }

    /** c(LG7/h;LK7/g;LA8/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;ZILjava/lang/Object;)LA8/O; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i8 = i0;
                    block = 3; continue;
                case 2:
                    i8 = arg8;
                case 3:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o0 = api.G7.g.b(o1, o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** d(LA8/G;)Li8/f; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    o0 = api.G7.StandardNames$a.E;
                    arg1 = ((api.K7.Annotations$g) arg1).f(o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.K7.AnnotationDescriptor) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = api.f7.q.N0(arg1);
                    i1 = (arg1 instanceof api.o8.v ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.v.class);
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    if (arg1 == null) { block = 12; continue; }
                case 6:
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    i1 = api.i8.Name.l(arg1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = o0;
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = api.i8.Name.j(arg1);
                    return arg1;
                case 12:
                    return o0;
            }
        }
    }

    /** e(LA8/G;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    api.G7.g.p(arg1);
                    i0 = api.G7.g.a(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                    block = 6; continue;
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.util.List) arg1).subList(i1, i0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.TypeProjection.class);
                    o1 = ((api.A8.TypeProjection) o1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** f(LG7/h;IZ)LJ7/e; */
    public static Object f(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.G7.KotlinBuiltIns) arg1).X(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.G7.KotlinBuiltIns) arg1).C(arg2);
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** g(LA8/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;LG7/h;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg4;
                    o2 = "contextReceiverTypes";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = "parameterTypes";
                    o3 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    o2 = "returnType";
                    o4 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o2);
                    o2 = "builtIns";
                    o12 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.g(o12, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.List) arg3).size();
                    i6 = ((api.java.util.List) arg2).size();
                    i5 = i5 + i6;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i8 = i7;
                    block = 3; continue;
                case 2:
                    i8 = i6;
                case 3:
                    i5 = i5 + i8;
                    i5 = i5 + i7;
                    ((api.java.util.ArrayList) o2).$init(i5);
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.f7.q.x(o0, i7);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o0 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o0).next();
                    o7 = bridge.Runtime.cast(o7, api.A8.KotlinType$G.class);
                    o7 = api.F8.TypeUtils.a(o7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 4; continue;
                case 6:
                    ((api.java.util.ArrayList) o2).addAll(o5);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o5 = api.F8.TypeUtils.a(arg1);
                    block = 9; continue;
                case 8:
                    o5 = o0;
                case 9:
                    api.K8.a.a(o2, o5);
                    o3 = ((api.java.lang.Iterable) arg3).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 21; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o3).next();
                    i13 = i6 + 1;
                    if (i6 >= 0) { block = 13; continue; }
                case 12:
                    api.f7.q.w();
                case 13:
                    o14 = o5;
                    o14 = bridge.Runtime.cast(o14, api.A8.KotlinType$G.class);
                    if (o1 == null) { block = 17; continue; }
                case 14:
                    o5 = ((api.java.util.List) o1).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.i8.Name.class);
                    if (o5 == null) { block = 17; continue; }
                case 15:
                    i6 = ((api.i8.Name) o5).k();
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = o0;
                case 18:
                    if (o5 == null) { block = 20; continue; }
                case 19:
                    o15 = api.K7.BuiltInAnnotationDescriptor.$allocate();
                    o7 = api.G7.StandardNames$a.E;
                    o6 = api.G7.StandardNames.k;
                    o8 = api.o8.v.$allocate();
                    o5 = ((api.i8.Name) o5).d();
                    o9 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o9);
                    ((api.o8.v) o8).$init(o5);
                    o5 = api.e7.Tuples$t.a(o6, o8);
                    o8 = api.f7.L.e(o5);
                    i10 = 8;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o15;
                    o6 = arg6;
                    ((api.K7.BuiltInAnnotationDescriptor) o5).$init(o6, o7, o8, i9, i10, o11);
                    o5 = api.K7.Annotations$g.a;
                    o6 = ((api.A8.KotlinType$G) o14).getAnnotations();
                    o6 = api.f7.q.G0(o6, o15);
                    o5 = ((api.K7.Annotations$a$g$a) o5).a(o6);
                    o14 = api.F8.TypeUtils.x(o14, o5);
                case 20:
                    o5 = api.F8.TypeUtils.a(o14);
                    ((api.java.util.Collection) o2).add(o5);
                    i6 = i13;
                    block = 10; continue;
                case 21:
                    o0 = api.F8.TypeUtils.a(arg5);
                    ((api.java.util.ArrayList) o2).add(o0);
                    return o2;
            }
        }
    }

    /** h(LA8/G;)LH7/f; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.G7.g.i(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** i(LJ7/m;)LH7/f; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = api.G7.KotlinBuiltIns.B0(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = api.q8.DescriptorUtils.m(arg1);
                    arg1 = api.G7.g.j(arg1);
                    return arg1;
            }
        }
    }

    /** j(Li8/d;)LH7/f; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.i8.FqNameUnsafe) arg1).f();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.i8.FqNameUnsafe) arg1).e();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.H7.FunctionTypeKindExtractor.c;
                    o0 = ((api.H7.FunctionTypeKindExtractor$a) o0).a();
                    o1 = ((api.i8.FqNameUnsafe) arg1).l();
                    o1 = ((api.i8.FqName) o1).e();
                    o2 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    arg1 = ((api.i8.FqNameUnsafe) arg1).i();
                    arg1 = ((api.i8.Name) arg1).d();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    arg1 = ((api.H7.FunctionTypeKindExtractor) o0).b(o1, arg1);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** k(LA8/G;)LA8/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    api.G7.g.p(arg1);
                    i0 = api.G7.g.s(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = api.G7.g.a(arg1);
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.TypeProjection.class);
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    return arg1;
            }
        }
    }

    /** l(LA8/G;)LA8/G; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.G7.g.p(arg1);
        arg1 = ((api.A8.KotlinType$G) arg1).H0();
        arg1 = api.f7.q.w0(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.A8.TypeProjection.class);
        arg1 = ((api.A8.TypeProjection) arg1).getType();
        o0 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** m(LA8/G;)Ljava/util/List; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.G7.g.p(arg1);
        o0 = ((api.A8.KotlinType$G) arg1).H0();
        i1 = api.G7.g.a(arg1);
        iA0 = api.G7.g.n(arg1);
        i1 = i1 + iA0;
        iA0 = ((api.java.util.List) o0).size();
        iA0 = iA0 + -1;
        arg1 = ((api.java.util.List) o0).subList(i1, iA0);
        return arg1;
    }

    /** n(LA8/G;)Z */
    public static int n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.G7.g.p(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = api.G7.g.s(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** o(LJ7/m;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.G7.g.i(arg1);
                    o0 = api.H7.FunctionTypeKind$a.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.H7.FunctionTypeKind$d.e;
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** p(LA8/G;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = api.G7.g.o(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** q(LA8/G;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.G7.g.h(arg1);
        o0 = api.H7.FunctionTypeKind$a.e;
        iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
        return iA0;
    }

    /** r(LA8/G;)Z */
    public static int r(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.G7.g.h(arg1);
        o0 = api.H7.FunctionTypeKind$d.e;
        iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
        return iA0;
    }

    /** s(LA8/G;)Z */
    public static int s(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    o0 = api.G7.StandardNames$a.C;
                    arg1 = ((api.K7.Annotations$g) arg1).f(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** t(LK7/g;LG7/h;I)LK7/g; */
    public static Object t(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o3 = api.G7.StandardNames$a.D;
                    i0 = ((api.K7.Annotations$g) arg1).E0(o3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.K7.Annotations$g.a;
                    o8 = api.K7.BuiltInAnnotationDescriptor.$allocate();
                    o1 = api.G7.StandardNames.o;
                    o2 = api.o8.m.$allocate();
                    ((api.o8.m) o2).$init(arg3);
                    oA2 = api.e7.Tuples$t.a(o1, o2);
                    o4 = api.f7.L.e(oA2);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o8;
                    o2 = arg2;
                    ((api.K7.BuiltInAnnotationDescriptor) o1).$init(o2, o3, o4, i5, i6, o7);
                    arg1 = api.f7.q.G0(arg1, o8);
                    arg1 = ((api.K7.Annotations$a$g$a) o0).a(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** u(LK7/g;LG7/h;)LK7/g; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o3 = api.G7.StandardNames$a.C;
                    i0 = ((api.K7.Annotations$g) arg1).E0(o3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.K7.Annotations$g.a;
                    o8 = api.K7.BuiltInAnnotationDescriptor.$allocate();
                    o4 = api.f7.L.h();
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o8;
                    o2 = arg2;
                    ((api.K7.BuiltInAnnotationDescriptor) o1).$init(o2, o3, o4, i5, i6, o7);
                    arg1 = api.f7.q.G0(arg1, o8);
                    arg1 = ((api.K7.Annotations$a$g$a) o0).a(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
