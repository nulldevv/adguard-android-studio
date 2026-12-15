package lowered.i7;

/** typeEnhancement.kt (i7.d) */
public final class d {
    /** Ld7/c; */
    public Object a;

    /** <init>(Ld7/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "javaResolverSettings";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i7.d) self).a = arg1;
        return;
    }

    /** c(Li7/d;LI7/O;Lkotlin/jvm/functions/Function1;ILi7/o;ZZILjava/lang/Object;)Li7/d$b; */
    public static Object c(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i7 = i1;
                    block = 3; continue;
                case 2:
                    i7 = arg6;
                case 3:
                    i0 = arg8 & 16;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i8 = i1;
                    block = 6; continue;
                case 5:
                    i8 = arg7;
                case 6:
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    o6 = arg5;
                    o0 = ((api.i7.d) o2).b(o3, o4, i5, o6, i7, i8);
                    return o0;
            }
        }
    }

    /** a(LI7/G;Lkotlin/jvm/functions/Function1;Z)LI7/G; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "qualifiers";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = ((api.I7.KotlinType$G) arg1).M0();
        i0 = 0;
        o0 = null;
        arg1 = ((api.i7.d) self).d(arg1, arg2, i0, arg3);
        arg1 = ((api.i7.d$a) arg1).b();
        return arg1;
    }

    /** b(LI7/O;Lkotlin/jvm/functions/Function1;ILi7/o;ZZ)Li7/d$b; */
    public static Object b(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg4;
                    i3 = arg6;
                    i4 = api.i7.TypeComponentPosition$p.a(arg4);
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    if (arg5 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i7 = i5;
                    block = 5; continue;
                case 4:
                    i7 = i6;
                case 5:
                    i8 = 0;
                    o8 = null;
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.I7.KotlinType$G) arg1).H0();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.i7.d$b.$allocate();
                    ((api.i7.d$b) o1).$init(o8, i6, i5);
                    return o1;
                case 8:
                    o4 = ((api.I7.KotlinType$G) arg1).J0();
                    o4 = ((api.I7.TypeConstructor) o4).q();
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o1 = api.i7.d$b.$allocate();
                    ((api.i7.d$b) o1).$init(o8, i6, i5);
                    return o1;
                case 10:
                    o9 = api.java.lang.Integer.valueOf(arg3);
                    o9 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o9);
                    o9 = bridge.Runtime.cast(o9, api.i7.e.class);
                    o4 = api.i7.r.b(o4, o9, o2);
                    o2 = api.i7.r.d(o9, o2);
                    if (o4 == null) { block = 14; continue; }
                case 11:
                    o10 = ((api.R6.ClassifierDescriptor) o4).h();
                    if (o10 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o12 = o10;
                    block = 15; continue;
                case 14:
                    o10 = ((api.I7.KotlinType$G) arg1).J0();
                    block = 13; continue;
                case 15:
                    api.kotlin.jvm.internal.Intrinsics.c(o12);
                    i10 = arg3 + 1;
                    o11 = ((api.I7.KotlinType$G) arg1).H0();
                    o13 = ((api.I7.TypeConstructor) o12).getParameters();
                    o14 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o13, o14);
                    o14 = ((api.java.lang.Iterable) o11).iterator();
                    o15 = ((api.java.lang.Iterable) o13).iterator();
                    o6 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i11 = api.n6.q.x(o11, i5);
                    i13 = api.n6.q.x(o13, i5);
                    i11 = api.java.lang.Math.min(i11, i13);
                    ((api.java.util.ArrayList) o6).$init(i11);
                case 16:
                    i11 = ((api.java.util.Iterator) o14).hasNext();
                    if (i11 == 0) { block = 34; continue; }
                case 17:
                    i11 = ((api.java.util.Iterator) o15).hasNext();
                    if (i11 == 0) { block = 34; continue; }
                case 18:
                    o11 = ((api.java.util.Iterator) o14).next();
                    o13 = ((api.java.util.Iterator) o15).next();
                    o13 = bridge.Runtime.cast(o13, api.R6.TypeParameterDescriptor.class);
                    o11 = bridge.Runtime.cast(o11, api.I7.TypeProjection.class);
                    if (i7 != 0) { block = 20; continue; }
                case 19:
                    o5 = api.i7.d$a.$allocate();
                    arg5 = i7;
                    i7 = 0;
                    o7 = null;
                    ((api.i7.d$a) o5).$init(o8, i7);
                    block = 25; continue;
                case 20:
                    arg5 = i7;
                    i5 = ((api.I7.TypeProjection) o11).b();
                    if (i5 != 0) { block = 22; continue; }
                case 21:
                    o5 = ((api.I7.TypeProjection) o11).getType();
                    o5 = ((api.I7.KotlinType$G) o5).M0();
                    o5 = ((api.i7.d) o0).d(o5, o1, i10, i3);
                    block = 25; continue;
                case 22:
                    o5 = api.java.lang.Integer.valueOf(i10);
                    o5 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o5);
                    o5 = bridge.Runtime.cast(o5, api.i7.e.class);
                    o5 = ((api.i7.e) o5).d();
                    o7 = api.i7.h.FORCE_FLEXIBILITY;
                    if (o5 != o7) { block = 24; continue; }
                case 23:
                    o5 = ((api.I7.TypeProjection) o11).getType();
                    o5 = ((api.I7.KotlinType$G) o5).M0();
                    o7 = api.i7.d$a.$allocate();
                    o8 = api.I7.D.c(o5);
                    i1 = 0;
                    o1 = null;
                    o8 = ((api.I7.KotlinType$O) o8).Q0(i1);
                    o1 = api.I7.D.d(o5);
                    i5 = 1;
                    o1 = ((api.I7.KotlinType$O) o1).Q0(i5);
                    o1 = api.I7.KotlinTypeFactory$H.d(o8, o1);
                    ((api.i7.d$a) o7).$init(o1, i5);
                    o5 = o7;
                    block = 25; continue;
                case 24:
                    i5 = 1;
                    o1 = api.i7.d$a.$allocate();
                    i7 = 0;
                    o7 = null;
                    ((api.i7.d$a) o1).$init(o7, i5);
                    o5 = o1;
                case 25:
                    i1 = ((api.i7.d$a) o5).a();
                    i10 = i10 + i1;
                    o1 = ((api.i7.d$a) o5).b();
                    o7 = "getProjectionKind(...)";
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o1 = ((api.i7.d$a) o5).b();
                    o5 = ((api.I7.TypeProjection) o11).a();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o7);
                    o7 = api.N7.TypeUtils.f(o1, o5, o13);
                    block = 33; continue;
                case 27:
                    if (o4 == null) { block = 30; continue; }
                case 28:
                    i1 = ((api.I7.TypeProjection) o11).b();
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    o1 = ((api.I7.TypeProjection) o11).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o5);
                    o5 = ((api.I7.TypeProjection) o11).a();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o7);
                    o7 = api.N7.TypeUtils.f(o1, o5, o13);
                    block = 33; continue;
                case 30:
                    if (o4 == null) { block = 32; continue; }
                case 31:
                    o7 = api.I7.TypeUtils.s(o13);
                    block = 33; continue;
                case 32:
                    i7 = 0;
                    o7 = null;
                case 33:
                    ((api.java.util.ArrayList) o6).add(o7);
                    o1 = arg2;
                    i7 = arg5;
                    i5 = 10;
                    i8 = 0;
                    o8 = null;
                    block = 16; continue;
                case 34:
                    i10 = i10 - arg3;
                    if (o4 != null) { block = 42; continue; }
                case 35:
                    if (o2 != null) { block = 42; continue; }
                case 36:
                    i1 = ((api.java.util.Collection) o6).isEmpty();
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    block = 43; continue;
                case 38:
                    o1 = ((api.java.lang.Iterable) o6).iterator();
                case 39:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 43; continue; }
                case 40:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I7.TypeProjection.class);
                    if (o3 != null) { block = 42; continue; }
                case 41:
                    block = 39; continue;
                case 42:
                    i7 = 0;
                    o7 = null;
                    block = 44; continue;
                case 43:
                    o1 = api.i7.d$b.$allocate();
                    i2 = 0;
                    o2 = null;
                    i7 = 0;
                    o7 = null;
                    ((api.i7.d$b) o1).$init(o7, i10, i2);
                    return o1;
                case 44:
                    o1 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    o3 = api.i7.r.c();
                    if (o4 == null) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    o3 = o7;
                case 47:
                    o4 = api.i7.r.g();
                    if (o2 == null) { block = 49; continue; }
                case 48:
                    o8 = o4;
                    block = 50; continue;
                case 49:
                    o8 = o7;
                case 50:
                    i4 = 3;
                    o4 = new api.S6.Annotations$g[i4];
                    i5 = 0;
                    o5 = null;
                    ((Object[]) o4)[i5] = o1;
                    i1 = 1;
                    ((Object[]) o4)[i1] = o3;
                    i3 = 2;
                    ((Object[]) o4)[i3] = o8;
                    o3 = api.n6.q.r(o4);
                    o3 = api.i7.r.a(o3);
                    o11 = api.I7.TypeAttributes$e0.b(o3);
                    o3 = ((api.I7.KotlinType$G) arg1).H0();
                    o4 = ((api.java.lang.Iterable) o6).iterator();
                    o7 = ((api.java.lang.Iterable) o3).iterator();
                    o13 = api.java.util.ArrayList.$allocate();
                    i8 = 10;
                    i6 = api.n6.q.x(o6, i8);
                    i3 = api.n6.q.x(o3, i8);
                    i3 = api.java.lang.Math.min(i6, i3);
                    ((api.java.util.ArrayList) o13).$init(i3);
                case 51:
                    i3 = ((api.java.util.Iterator) o4).hasNext();
                    if (i3 == 0) { block = 57; continue; }
                case 52:
                    i3 = ((api.java.util.Iterator) o7).hasNext();
                    if (i3 == 0) { block = 57; continue; }
                case 53:
                    o3 = ((api.java.util.Iterator) o4).next();
                    o6 = ((api.java.util.Iterator) o7).next();
                    o6 = bridge.Runtime.cast(o6, api.I7.TypeProjection.class);
                    o3 = bridge.Runtime.cast(o3, api.I7.TypeProjection.class);
                    if (o3 != null) { block = 55; continue; }
                case 54:
                    block = 56; continue;
                case 55:
                    o6 = o3;
                case 56:
                    ((api.java.util.ArrayList) o13).add(o6);
                    block = 51; continue;
                case 57:
                    if (o2 == null) { block = 60; continue; }
                case 58:
                    i3 = ((api.java.lang.Boolean) o2).booleanValue();
                case 59:
                    i14 = i3;
                    block = 61; continue;
                case 60:
                    i3 = ((api.I7.KotlinType$G) arg1).K0();
                    block = 59; continue;
                case 61:
                    i16 = 16;
                    i17 = 0;
                    o17 = null;
                    i15 = 0;
                    o15 = null;
                    o3 = api.I7.KotlinTypeFactory$H.j(o11, o12, o13, i14, o15, i16, o17);
                    i4 = ((api.i7.e) o9).b();
                    if (i4 == 0) { block = 63; continue; }
                case 62:
                    o3 = ((api.i7.d) o0).e(o3);
                case 63:
                    if (o2 == null) { block = 66; continue; }
                case 64:
                    i2 = ((api.i7.e) o9).e();
                    if (i2 == 0) { block = 66; continue; }
                case 65:
                    i5 = i1;
                case 66:
                    o1 = api.i7.d$b.$allocate();
                    ((api.i7.d$b) o1).$init(o3, i10, i5);
                    return o1;
            }
        }
    }

    /** d(LI7/w0;Lkotlin/jvm/functions/Function1;IZ)Li7/d$a; */
    public static Object d(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.I7.KotlinType$I.a(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.i7.d$a.$allocate();
                    iA2 = 1;
                    ((api.i7.d$a) arg1).$init(o1, iA2);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.I7.KotlinType$A ? 1 : 0);
                    if (i0 == 0) { block = 27; continue; }
                case 3:
                    i0 = (arg1 instanceof api.I7.RawType ? 1 : 0);
                    o9 = arg1;
                    o9 = bridge.Runtime.cast(o9, api.I7.KotlinType$A.class);
                    o3 = ((api.I7.KotlinType$A) o9).R0();
                    o6 = api.i7.TypeComponentPosition$o.FLEXIBLE_LOWER;
                    o2 = self;
                    o4 = arg2;
                    i5 = arg3;
                    i7 = i0;
                    i8 = arg4;
                    o10 = ((api.i7.d) o2).b(o3, o4, i5, o6, i7, i8);
                    o3 = ((api.I7.KotlinType$A) o9).S0();
                    o6 = api.i7.TypeComponentPosition$o.FLEXIBLE_UPPER;
                    arg2 = ((api.i7.d) o2).b(o3, o4, i5, o6, i7, i8);
                    ((api.i7.d$b) o10).b();
                    ((api.i7.d$b) arg2).b();
                    oA3 = ((api.i7.d$b) o10).c();
                    if (oA3 != null) { block = 6; continue; }
                case 4:
                    oA3 = ((api.i7.d$b) arg2).c();
                    if (oA3 != null) { block = 6; continue; }
                case 5:
                    block = 26; continue;
                case 6:
                    arg3 = ((api.i7.d$b) o10).a();
                    if (arg3 != 0) { block = 20; continue; }
                case 7:
                    arg3 = ((api.i7.d$b) arg2).a();
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    block = 20; continue;
                case 9:
                    if (i0 == 0) { block = 15; continue; }
                case 10:
                    o1 = api.f7.RawType.$allocate();
                    arg1 = ((api.i7.d$b) o10).c();
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.I7.KotlinType$A) o9).R0();
                case 12:
                    arg2 = ((api.i7.d$b) arg2).c();
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    arg2 = ((api.I7.KotlinType$A) o9).S0();
                case 14:
                    ((api.f7.RawType) o1).$init(arg1, arg2);
                    block = 26; continue;
                case 15:
                    arg1 = ((api.i7.d$b) o10).c();
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.I7.KotlinType$A) o9).R0();
                case 17:
                    arg2 = ((api.i7.d$b) arg2).c();
                    if (arg2 != null) { block = 19; continue; }
                case 18:
                    arg2 = ((api.I7.KotlinType$A) o9).S0();
                case 19:
                    o1 = api.I7.KotlinTypeFactory$H.d(arg1, arg2);
                    block = 26; continue;
                case 20:
                    arg2 = ((api.i7.d$b) arg2).c();
                    if (arg2 == null) { block = 24; continue; }
                case 21:
                    oA3 = ((api.i7.d$b) o10).c();
                    if (oA3 != null) { block = 23; continue; }
                case 22:
                    oA3 = arg2;
                case 23:
                    arg2 = api.I7.KotlinTypeFactory$H.d(oA3, arg2);
                    if (arg2 != null) { block = 25; continue; }
                case 24:
                    arg2 = ((api.i7.d$b) o10).c();
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                case 25:
                    o1 = api.I7.TypeWithEnhancement$v0.d(arg1, arg2);
                case 26:
                    arg1 = api.i7.d$a.$allocate();
                    iA2 = ((api.i7.d$b) o10).b();
                    ((api.i7.d$a) arg1).$init(o1, iA2);
                    block = 32; continue;
                case 27:
                    i0 = (arg1 instanceof api.I7.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 28:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$O.class);
                    o5 = api.i7.TypeComponentPosition$o.INFLEXIBLE;
                    i8 = 8;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o3 = arg2;
                    i4 = arg3;
                    i7 = arg4;
                    arg2 = api.i7.d.c(o1, o2, o3, i4, o5, i6, i7, i8, o9);
                    oA3 = api.i7.d$a.$allocate();
                    arg4 = ((api.i7.d$b) arg2).a();
                    if (arg4 == 0) { block = 30; continue; }
                case 29:
                    oA4 = ((api.i7.d$b) arg2).c();
                    arg1 = api.I7.TypeWithEnhancement$v0.d(arg1, oA4);
                    block = 31; continue;
                case 30:
                    arg1 = ((api.i7.d$b) arg2).c();
                case 31:
                    iA2 = ((api.i7.d$b) arg2).b();
                    ((api.i7.d$a) oA3).$init(arg1, iA2);
                    arg1 = oA3;
                case 32:
                    return arg1;
                case 33:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LI7/O;)LI7/O; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i7.d) self).a;
                    i0 = ((api.d7.c) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    arg1 = api.I7.SpecialTypes$T.h(arg1, i0);
                    block = 3; continue;
                case 2:
                    o0 = api.i7.g.$allocate();
                    ((api.i7.g) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }
}
