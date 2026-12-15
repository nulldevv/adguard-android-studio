package lowered.O6;

/** functionTypes.kt (O6.g) */
public final class g {

    /** a(LI7/G;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    o0 = api.O6.StandardNames$a.D;
                    arg1 = ((api.S6.Annotations$g) arg1).f(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    arg1 = ((api.S6.AnnotationDescriptor) arg1).a();
                    o0 = api.O6.StandardNames.o;
                    arg1 = api.n6.L.i(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.w7.g.class);
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.w7.m.class);
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                    return iA0;
            }
        }
    }

    /** b(LO6/h;LS6/g;LI7/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;Z)LI7/O; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, iA2 = 0, iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "contextReceiverTypes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "parameterTypes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = "returnType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg7, o0);
                    o0 = arg3;
                    o1 = arg4;
                    o2 = arg5;
                    o3 = arg6;
                    o4 = arg7;
                    o5 = arg1;
                    arg6 = api.O6.g.g(o0, o1, o2, o3, o4, o5);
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
                    arg5 = api.O6.g.f(arg1, iA4, arg8);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.O6.g.u(arg2, arg1);
                case 5:
                    iA2 = ((api.java.util.Collection) arg4).isEmpty();
                    iA2 = iA2 ^ iA6;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    iA2 = ((api.java.util.List) arg4).size();
                    arg2 = api.O6.g.t(arg2, arg1, iA2);
                case 7:
                    arg1 = api.I7.TypeAttributes$e0.b(arg2);
                    arg1 = api.I7.KotlinTypeFactory$H.g(arg1, arg5, arg6);
                    return arg1;
            }
        }
    }

    /** c(LO6/h;LS6/g;LI7/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;ZILjava/lang/Object;)LI7/O; */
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
                    o0 = api.O6.g.b(o1, o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** d(LI7/G;)Lq7/f; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    o0 = api.O6.StandardNames$a.E;
                    arg1 = ((api.S6.Annotations$g) arg1).f(o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.S6.AnnotationDescriptor) arg1).a();
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = api.n6.q.N0(arg1);
                    i1 = (arg1 instanceof api.w7.v ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.v.class);
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    if (arg1 == null) { block = 12; continue; }
                case 6:
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    i1 = api.q7.Name.l(arg1);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = o0;
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg1 = api.q7.Name.j(arg1);
                    return arg1;
                case 12:
                    return o0;
            }
        }
    }

    /** e(LI7/G;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    api.O6.g.p(arg1);
                    i0 = api.O6.g.a(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                    block = 6; continue;
                case 2:
                    arg1 = ((api.I7.KotlinType$G) arg1).H0();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.util.List) arg1).subList(i1, i0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.TypeProjection.class);
                    o1 = ((api.I7.TypeProjection) o1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** f(LO6/h;IZ)LR6/e; */
    public static Object f(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O6.KotlinBuiltIns) arg1).X(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.O6.KotlinBuiltIns) arg1).C(arg2);
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    return arg1;
            }
        }
    }

    /** g(LI7/G;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LO6/h;)Ljava/util/List; */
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
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o2 = "parameterTypes";
                    o3 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o2 = "returnType";
                    o4 = arg5;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o2);
                    o2 = "builtIns";
                    o12 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o2);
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
                    i7 = api.n6.q.x(o0, i7);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o0 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o0).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o0).next();
                    o7 = bridge.Runtime.cast(o7, api.I7.KotlinType$G.class);
                    o7 = api.N7.TypeUtils.a(o7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 4; continue;
                case 6:
                    ((api.java.util.ArrayList) o2).addAll(o5);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o5 = api.N7.TypeUtils.a(arg1);
                    block = 9; continue;
                case 8:
                    o5 = o0;
                case 9:
                    api.S7.a.a(o2, o5);
                    o3 = ((api.java.lang.Iterable) arg3).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 21; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o3).next();
                    i13 = i6 + 1;
                    if (i6 >= 0) { block = 13; continue; }
                case 12:
                    api.n6.q.w();
                case 13:
                    o14 = o5;
                    o14 = bridge.Runtime.cast(o14, api.I7.KotlinType$G.class);
                    if (o1 == null) { block = 17; continue; }
                case 14:
                    o5 = ((api.java.util.List) o1).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.q7.Name.class);
                    if (o5 == null) { block = 17; continue; }
                case 15:
                    i6 = ((api.q7.Name) o5).k();
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o5 = o0;
                case 18:
                    if (o5 == null) { block = 20; continue; }
                case 19:
                    o15 = api.S6.BuiltInAnnotationDescriptor.$allocate();
                    o7 = api.O6.StandardNames$a.E;
                    o6 = api.O6.StandardNames.k;
                    o8 = api.w7.v.$allocate();
                    o5 = ((api.q7.Name) o5).e();
                    o9 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o9);
                    ((api.w7.v) o8).$init(o5);
                    o5 = api.m6.Tuples$t.a(o6, o8);
                    o8 = api.n6.L.e(o5);
                    i10 = 8;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = o15;
                    o6 = arg6;
                    ((api.S6.BuiltInAnnotationDescriptor) o5).$init(o6, o7, o8, i9, i10, o11);
                    o5 = api.S6.Annotations$g.b;
                    o6 = ((api.I7.KotlinType$G) o14).getAnnotations();
                    o6 = api.n6.q.G0(o6, o15);
                    o5 = ((api.S6.Annotations$a$g$a) o5).a(o6);
                    o14 = api.N7.TypeUtils.x(o14, o5);
                case 20:
                    o5 = api.N7.TypeUtils.a(o14);
                    ((api.java.util.Collection) o2).add(o5);
                    i6 = i13;
                    block = 10; continue;
                case 21:
                    o0 = api.N7.TypeUtils.a(arg5);
                    ((api.java.util.ArrayList) o2).add(o0);
                    return o2;
            }
        }
    }

    /** h(LI7/G;)LP6/f; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.O6.g.i(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** i(LR6/m;)LP6/f; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = api.O6.KotlinBuiltIns.B0(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = api.y7.DescriptorUtils.m(arg1);
                    arg1 = api.O6.g.j(arg1);
                    return arg1;
            }
        }
    }

    /** j(Lq7/d;)LP6/f; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q7.FqNameUnsafe) arg1).f();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.q7.FqNameUnsafe) arg1).e();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.P6.FunctionTypeKindExtractor.c;
                    o0 = ((api.P6.FunctionTypeKindExtractor$a) o0).a();
                    o1 = ((api.q7.FqNameUnsafe) arg1).l();
                    o1 = ((api.q7.FqName) o1).e();
                    o2 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    arg1 = ((api.q7.FqNameUnsafe) arg1).i();
                    arg1 = ((api.q7.Name) arg1).e();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    arg1 = ((api.P6.FunctionTypeKindExtractor) o0).b(o1, arg1);
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** k(LI7/G;)LI7/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    api.O6.g.p(arg1);
                    i0 = api.O6.g.s(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = api.O6.g.a(arg1);
                    arg1 = ((api.I7.KotlinType$G) arg1).H0();
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.I7.TypeProjection.class);
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    return arg1;
            }
        }
    }

    /** l(LI7/G;)LI7/G; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.O6.g.p(arg1);
        arg1 = ((api.I7.KotlinType$G) arg1).H0();
        arg1 = api.n6.q.x0(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.I7.TypeProjection.class);
        arg1 = ((api.I7.TypeProjection) arg1).getType();
        o0 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** m(LI7/G;)Ljava/util/List; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.O6.g.p(arg1);
        o0 = ((api.I7.KotlinType$G) arg1).H0();
        i1 = api.O6.g.a(arg1);
        iA0 = api.O6.g.n(arg1);
        i1 = i1 + iA0;
        iA0 = ((api.java.util.List) o0).size();
        iA0 = iA0 + -1;
        arg1 = ((api.java.util.List) o0).subList(i1, iA0);
        return arg1;
    }

    /** n(LI7/G;)Z */
    public static int n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.O6.g.p(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = api.O6.g.s(arg1);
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

    /** o(LR6/m;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.O6.g.i(arg1);
                    o0 = api.P6.FunctionTypeKind$a.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = api.P6.FunctionTypeKind$d.e;
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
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

    /** p(LI7/G;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = api.O6.g.o(arg1);
                    i1 = 1;
                    if (iA0 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** q(LI7/G;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.O6.g.h(arg1);
        o0 = api.P6.FunctionTypeKind$a.e;
        iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
        return iA0;
    }

    /** r(LI7/G;)Z */
    public static int r(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.O6.g.h(arg1);
        o0 = api.P6.FunctionTypeKind$d.e;
        iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
        return iA0;
    }

    /** s(LI7/G;)Z */
    public static int s(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    o0 = api.O6.StandardNames$a.C;
                    arg1 = ((api.S6.Annotations$g) arg1).f(o0);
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

    /** t(LS6/g;LO6/h;I)LS6/g; */
    public static Object t(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA2 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o3 = api.O6.StandardNames$a.D;
                    i0 = ((api.S6.Annotations$g) arg1).T(o3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.S6.Annotations$g.b;
                    o8 = api.S6.BuiltInAnnotationDescriptor.$allocate();
                    o1 = api.O6.StandardNames.o;
                    o2 = api.w7.m.$allocate();
                    ((api.w7.m) o2).$init(arg3);
                    oA2 = api.m6.Tuples$t.a(o1, o2);
                    o4 = api.n6.L.e(oA2);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o8;
                    o2 = arg2;
                    ((api.S6.BuiltInAnnotationDescriptor) o1).$init(o2, o3, o4, i5, i6, o7);
                    arg1 = api.n6.q.G0(arg1, o8);
                    arg1 = ((api.S6.Annotations$a$g$a) o0).a(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** u(LS6/g;LO6/h;)LS6/g; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "builtIns";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o3 = api.O6.StandardNames$a.C;
                    i0 = ((api.S6.Annotations$g) arg1).T(o3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.S6.Annotations$g.b;
                    o8 = api.S6.BuiltInAnnotationDescriptor.$allocate();
                    o4 = api.n6.L.h();
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = o8;
                    o2 = arg2;
                    ((api.S6.BuiltInAnnotationDescriptor) o1).$init(o2, o3, o4, i5, i6, o7);
                    arg1 = api.n6.q.G0(arg1, o8);
                    arg1 = ((api.S6.Annotations$a$g$a) o0).a(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
