package lowered.E7;

/** TypeDeserializer.kt (E7.E) */
public final class TypeDeserializer$E {
    /** LE7/m; */
    public Object a;
    /** LE7/E; */
    public Object b;
    public String c;
    public String d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object f;
    /** Ljava/util/Map; */
    public Object g;

    /** <init>(LE7/m;LE7/E;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "typeParameterProtos";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "debugName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "containerPresentableName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.E7.TypeDeserializer$E) self).a = arg1;
                    ((api.E7.TypeDeserializer$E) self).b = arg2;
                    ((api.E7.TypeDeserializer$E) self).c = arg4;
                    ((api.E7.TypeDeserializer$E) self).d = arg5;
                    arg2 = ((api.E7.m) arg1).h();
                    arg4 = api.E7.TypeDeserializer$a.$allocate();
                    ((api.E7.TypeDeserializer$a) arg4).$init(self);
                    arg2 = ((api.H7.StorageManager) arg2).i(arg4);
                    ((api.E7.TypeDeserializer$E) self).e = arg2;
                    arg1 = ((api.E7.m) arg1).h();
                    arg2 = api.E7.TypeDeserializer$c.$allocate();
                    ((api.E7.TypeDeserializer$c) arg2).$init(self);
                    arg1 = ((api.H7.StorageManager) arg1).i(arg2);
                    ((api.E7.TypeDeserializer$E) self).f = arg1;
                    iA1 = ((api.java.util.List) arg3).isEmpty();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.L.h();
                    block = 5; continue;
                case 2:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init();
                    arg2 = ((api.java.util.List) arg3).iterator();
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    iA4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    iA4 = iA3 + 1;
                    arg5 = ((api.java.util.Iterator) arg2).next();
                    arg5 = bridge.Runtime.cast(arg5, api.l7.ProtoBuf$s.class);
                    i0 = ((api.l7.ProtoBuf$s) arg5).M();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = api.G7.DeserializedTypeParameterDescriptor.$allocate();
                    o2 = ((api.E7.TypeDeserializer$E) self).a;
                    ((api.G7.DeserializedTypeParameterDescriptor) o1).$init(o2, arg5, iA3);
                    ((api.java.util.Map) arg1).put(o0, o1);
                    iA3 = iA4;
                    block = 3; continue;
                case 5:
                    ((api.E7.TypeDeserializer$E) self).g = arg1;
                    return;
            }
        }
    }

    /** a(LE7/E;I)LR6/h; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.E7.TypeDeserializer$E) arg1).d(arg2);
        return arg1;
    }

    /** b(LE7/E;I)LR6/h; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.E7.TypeDeserializer$E) arg1).f(arg2);
        return arg1;
    }

    /** c(LE7/E;)LE7/m; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.E7.TypeDeserializer$E) arg1).a;
        return arg1;
    }

    /** m(Ll7/q;LE7/E;)Ljava/util/List; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ProtoBuf$q) arg1).V();
                    o1 = "getArgumentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ((api.E7.TypeDeserializer$E) arg2).a;
                    o1 = ((api.E7.m) o1).j();
                    arg1 = api.n7.f.j(arg1, o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.E7.TypeDeserializer$E.m(arg1, arg2);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.n6.q.m();
                case 5:
                    arg1 = api.n6.q.H0(o0, arg1);
                    return arg1;
            }
        }
    }

    /** n(LE7/E;Ll7/q;ZILjava/lang/Object;)LI7/O; */
    public static Object n(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 1;
                case 2:
                    arg1 = ((api.E7.TypeDeserializer$E) arg1).l(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** t(LE7/E;Ll7/q;I)LR6/e; */
    public static Object t(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.TypeDeserializer$E) arg1).a;
                    o0 = ((api.E7.m) o0).g();
                    oA2 = api.E7.NameResolverUtil.a(o0, arg3);
                    o0 = api.E7.TypeDeserializer$e.$allocate();
                    ((api.E7.TypeDeserializer$e) o0).$init(arg1);
                    arg2 = api.U7.k.i(arg2, o0);
                    o0 = api.E7.TypeDeserializer$f.e;
                    arg2 = api.U7.k.y(arg2, o0);
                    arg2 = api.U7.k.F(arg2);
                    o0 = api.E7.TypeDeserializer$d.e;
                    o0 = api.U7.k.i(oA2, o0);
                    i0 = api.U7.k.m(o0);
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.List) arg2).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.E7.TypeDeserializer$E) arg1).a;
                    arg1 = ((api.E7.m) arg1).c();
                    arg1 = ((api.E7.k) arg1).r();
                    arg1 = ((api.R6.NotFoundClasses) arg1).d(oA2, arg2);
                    return arg1;
            }
        }
    }

    /** d(I)LR6/h; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).g();
                    oA1 = api.E7.NameResolverUtil.a(o0, arg1);
                    i0 = ((api.q7.ClassId) oA1).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).c();
                    oA1 = ((api.E7.k) o0).b(oA1);
                    return oA1;
                case 2:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).q();
                    oA1 = api.R6.x.b(o0, oA1);
                    return oA1;
            }
        }
    }

    /** e(I)LI7/O; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).g();
                    oA1 = api.E7.NameResolverUtil.a(o0, arg1);
                    arg1 = ((api.q7.ClassId) oA1).k();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.E7.TypeDeserializer$E) self).a;
                    oA1 = ((api.E7.m) oA1).c();
                    oA1 = ((api.E7.k) oA1).o();
                    oA1 = ((api.E7.LocalClassifierTypeSettings) oA1).a();
                    return oA1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** f(I)LR6/h; */
    public static Object f(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).g();
                    oA1 = api.E7.NameResolverUtil.a(o0, arg1);
                    i0 = ((api.q7.ClassId) oA1).k();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).q();
                    oA1 = api.R6.x.d(o0, oA1);
                    return oA1;
            }
        }
    }

    /** g(LI7/G;LI7/G;)LI7/O; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N7.TypeUtils.i(arg1);
                    o1 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    o2 = api.O6.g.k(arg1);
                    o3 = api.O6.g.e(arg1);
                    o4 = api.O6.g.m(arg1);
                    i5 = 1;
                    o4 = api.n6.q.e0(o4, i5);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.n6.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.I7.TypeProjection.class);
                    o6 = ((api.I7.TypeProjection) o6).getType();
                    ((api.java.util.Collection) o5).add(o6);
                    block = 1; continue;
                case 3:
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    o4 = o5;
                    o5 = o6;
                    o6 = arg2;
                    arg2 = api.O6.g.b(o0, o1, o2, o3, o4, o5, o6, i7);
                    iA1 = ((api.I7.KotlinType$G) arg1).K0();
                    arg1 = ((api.I7.KotlinType$O) arg2).Q0(iA1);
                    return arg1;
            }
        }
    }

    /** h(LI7/d0;LI7/h0;Ljava/util/List;Z)LI7/O; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.TypeConstructor) arg2).getParameters();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.java.util.List) arg3).size();
                    i0 = i0 - i1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i0 = i0 - i2;
                    if (i0 < 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.I7.TypeConstructor) arg2).n();
                    o0 = ((api.O6.KotlinBuiltIns) o1).X(i0);
                    o2 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o0);
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o3 = arg3;
                    i4 = arg4;
                    o1 = api.I7.KotlinTypeFactory$H.j(o1, o2, o3, i4, o5, i6, o7);
                    block = 6; continue;
                case 5:
                    o1 = ((api.E7.TypeDeserializer$E) self).i(arg1, arg2, arg3, arg4);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.K7.ErrorUtils.a;
                    oA4 = api.K7.ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION;
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.String[i0];
                    o1 = ((api.K7.ErrorUtils) arg1).f(oA4, arg3, arg2, o0);
                case 8:
                    return o1;
            }
        }
    }

    /** i(LI7/d0;LI7/h0;Ljava/util/List;Z)LI7/O; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i5 = 16;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = arg4;
                    arg1 = api.I7.KotlinTypeFactory$H.j(o0, o1, o2, i3, o4, i5, o6);
                    iA2 = api.O6.g.q(arg1);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.E7.TypeDeserializer$E) self).p(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.TypeDeserializer$E) self).g;
        o0 = ((api.java.util.Map) o0).values();
        o0 = api.n6.q.Z0(o0);
        return o0;
    }

    /** k(I)LR6/g0; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.TypeDeserializer$E) self).g;
                    o1 = api.java.lang.Integer.valueOf(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeParameterDescriptor.class);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.E7.TypeDeserializer$E) self).b;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.E7.TypeDeserializer$E) o0).k(arg1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** l(Ll7/q;Z)LI7/O; */
    public static Object l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = ((api.l7.ProtoBuf$q) arg1).m0();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.l7.ProtoBuf$q) arg1).X();
                    o2 = ((api.E7.TypeDeserializer$E) o0).e(i2);
                    block = 5; continue;
                case 2:
                    i2 = ((api.l7.ProtoBuf$q) arg1).u0();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.l7.ProtoBuf$q) arg1).h0();
                    o2 = ((api.E7.TypeDeserializer$E) o0).e(i2);
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    o4 = ((api.E7.TypeDeserializer$E) self).s(arg1);
                    o2 = ((api.I7.TypeConstructor) o4).q();
                    i2 = api.K7.ErrorUtils.m(o2);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.K7.ErrorUtils.a;
                    o2 = api.K7.ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                    o3 = ((api.java.lang.Object) o4).$toString();
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o3};
                    o1 = ((api.K7.ErrorUtils) o1).c(o2, o4, o3);
                    return o1;
                case 9:
                    o2 = api.G7.DeserializedAnnotations$a.$allocate();
                    o3 = ((api.E7.TypeDeserializer$E) o0).a;
                    o3 = ((api.E7.m) o3).h();
                    o5 = api.E7.TypeDeserializer$b.$allocate();
                    ((api.E7.TypeDeserializer$b) o5).$init(o0, o1);
                    ((api.G7.DeserializedAnnotations$a) o2).$init(o3, o5);
                    o3 = ((api.E7.TypeDeserializer$E) o0).a;
                    o3 = ((api.E7.m) o3).c();
                    o3 = ((api.E7.k) o3).v();
                    o5 = ((api.E7.TypeDeserializer$E) o0).a;
                    o5 = ((api.E7.m) o5).e();
                    o3 = ((api.E7.TypeDeserializer$E) o0).o(o3, o2, o4, o5);
                    o5 = api.E7.TypeDeserializer$E.m(o1, o0);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i7 = api.n6.q.x(o5, i7);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                    i10 = 0;
                    o10 = null;
                    i7 = i10;
                case 10:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) o5).next();
                    i9 = i7 + 1;
                    if (i7 >= 0) { block = 13; continue; }
                case 12:
                    api.n6.q.w();
                case 13:
                    o8 = bridge.Runtime.cast(o8, api.l7.ProtoBuf$b$q$b.class);
                    o11 = ((api.I7.TypeConstructor) o4).getParameters();
                    o12 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o12);
                    o7 = api.n6.q.p0(o11, i7);
                    o7 = bridge.Runtime.cast(o7, api.R6.TypeParameterDescriptor.class);
                    o7 = ((api.E7.TypeDeserializer$E) o0).r(o7, o8);
                    ((api.java.util.Collection) o6).add(o7);
                    i7 = i9;
                    block = 10; continue;
                case 14:
                    o5 = api.n6.q.Z0(o6);
                    o6 = ((api.I7.TypeConstructor) o4).q();
                    if (arg2 == 0) { block = 22; continue; }
                case 15:
                    i7 = (o6 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (i7 == 0) { block = 22; continue; }
                case 16:
                    o6 = bridge.Runtime.cast(o6, api.R6.TypeAliasDescriptor.class);
                    o3 = api.I7.KotlinTypeFactory$H.b(o6, o5);
                    o5 = ((api.E7.TypeDeserializer$E) o0).a;
                    o5 = ((api.E7.m) o5).c();
                    o5 = ((api.E7.k) o5).v();
                    o6 = api.S6.Annotations$g.b;
                    o7 = ((api.I7.KotlinType$G) o3).getAnnotations();
                    o2 = api.n6.q.F0(o2, o7);
                    o2 = ((api.S6.Annotations$a$g$a) o6).a(o2);
                    o6 = ((api.E7.TypeDeserializer$E) o0).a;
                    o6 = ((api.E7.m) o6).e();
                    o2 = ((api.E7.TypeDeserializer$E) o0).o(o5, o2, o4, o6);
                    i4 = api.I7.KotlinType$I.b(o3);
                    if (i4 != 0) { block = 20; continue; }
                case 17:
                    i4 = ((api.l7.ProtoBuf$q) arg1).e0();
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i4 = i10;
                    block = 21; continue;
                case 20:
                    i4 = 1;
                case 21:
                    o3 = ((api.I7.KotlinType$O) o3).Q0(i4);
                    o2 = ((api.I7.KotlinType$O) o3).R0(o2);
                    block = 28; continue;
                case 22:
                    o2 = api.n7.Flags.a;
                    i6 = ((api.l7.ProtoBuf$q) arg1).a0();
                    o2 = ((api.n7.Flags$b) o2).f(i6);
                    o11 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o11);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 24; continue; }
                case 23:
                    i2 = ((api.l7.ProtoBuf$q) arg1).e0();
                    o2 = ((api.E7.TypeDeserializer$E) o0).h(o3, o4, o5, i2);
                    block = 28; continue;
                case 24:
                    i6 = ((api.l7.ProtoBuf$q) arg1).e0();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = api.I7.KotlinTypeFactory$H.j(o3, o4, o5, i6, o7, i8, o9);
                    o3 = api.n7.Flags.b;
                    i4 = ((api.l7.ProtoBuf$q) arg1).a0();
                    o3 = ((api.n7.Flags$b) o3).f(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o11);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 28; continue; }
                case 25:
                    o12 = api.I7.SpecialTypes$p.k;
                    i16 = 4;
                    i17 = 0;
                    o17 = null;
                    i14 = 1;
                    i15 = 0;
                    o15 = null;
                    o13 = o2;
                    o3 = api.I7.SpecialTypes$a$p$a.c(o12, o13, i14, i15, i16, o17);
                    if (o3 == null) { block = 27; continue; }
                case 26:
                    o2 = o3;
                    block = 28; continue;
                case 27:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "null DefinitelyNotNullType for \'";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    i2 = 39;
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = ((api.java.lang.Object) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
                case 28:
                    o3 = ((api.E7.TypeDeserializer$E) o0).a;
                    o3 = ((api.E7.m) o3).j();
                    o1 = api.n7.f.a(o1, o3);
                    if (o1 == null) { block = 32; continue; }
                case 29:
                    o1 = ((api.E7.TypeDeserializer$E) o0).l(o1, i10);
                    o1 = api.I7.SpecialTypes$T.j(o2, o1);
                    if (o1 != null) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    o2 = o1;
                case 32:
                    return o2;
            }
        }
    }

    /** o(Ljava/util/List;LS6/g;LI7/h0;LR6/m;)LI7/d0; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.TypeAttributeTranslator$c0.class);
                    o1 = ((api.I7.TypeAttributeTranslator$c0) o1).a(arg2, arg3, arg4);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.q.z(o0);
                    arg2 = api.I7.TypeAttributes$d0.i;
                    arg1 = ((api.I7.TypeAttributes$a) arg2).h(arg1);
                    return arg1;
            }
        }
    }

    /** p(LI7/G;)LI7/O; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.O6.g.m(arg1);
                    o0 = api.n6.q.z0(o0);
                    o0 = bridge.Runtime.cast(o0, api.I7.TypeProjection.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 19; continue; }
                case 1:
                    o0 = ((api.I7.TypeProjection) o0).getType();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    o2 = ((api.I7.KotlinType$G) o0).J0();
                    o2 = ((api.I7.TypeConstructor) o2).q();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = api.y7.DescriptorUtils.l(o2);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o3 = ((api.I7.KotlinType$G) o0).H0();
                    i3 = ((api.java.util.List) o3).size();
                    i4 = 1;
                    if (i3 != i4) { block = 18; continue; }
                case 7:
                    o3 = api.O6.StandardNames.t;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i3 != 0) { block = 10; continue; }
                case 8:
                    o3 = api.E7.TypeDeserializer$F.a();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    o0 = ((api.I7.KotlinType$G) o0).H0();
                    o0 = api.n6.q.M0(o0);
                    o0 = bridge.Runtime.cast(o0, api.I7.TypeProjection.class);
                    o0 = ((api.I7.TypeProjection) o0).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o2 = ((api.E7.TypeDeserializer$E) self).a;
                    o2 = ((api.E7.m) o2).e();
                    i3 = (o2 instanceof api.R6.CallableDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o2 = bridge.Runtime.cast(o2, api.R6.CallableDescriptor.class);
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    o1 = api.y7.DescriptorUtils.h(o2);
                case 15:
                    o2 = api.E7.D.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.E7.TypeDeserializer$E) self).g(arg1, o0);
                    return arg1;
                case 17:
                    arg1 = ((api.E7.TypeDeserializer$E) self).g(arg1, o0);
                    return arg1;
                case 18:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$O.class);
                    return arg1;
                case 19:
                    return o1;
            }
        }
    }

    /** q(Ll7/q;)LI7/G; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.l7.ProtoBuf$q) arg1).o0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).g();
                    i1 = ((api.l7.ProtoBuf$q) arg1).b0();
                    o0 = ((api.n7.NameResolver) o0).getString(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o4 = api.E7.TypeDeserializer$E.n(self, arg1, i1, i2, o3);
                    o5 = ((api.E7.TypeDeserializer$E) self).a;
                    o5 = ((api.E7.m) o5).j();
                    o5 = api.n7.f.f(arg1, o5);
                    api.kotlin.jvm.internal.Intrinsics.c(o5);
                    o1 = api.E7.TypeDeserializer$E.n(self, o5, i1, i2, o3);
                    o2 = ((api.E7.TypeDeserializer$E) self).a;
                    o2 = ((api.E7.m) o2).c();
                    o2 = ((api.E7.k) o2).m();
                    arg1 = ((api.E7.FlexibleTypeDeserializer) o2).a(arg1, o0, o4, o1);
                    return arg1;
                case 2:
                    i0 = 1;
                    arg1 = ((api.E7.TypeDeserializer$E) self).l(arg1, i0);
                    return arg1;
            }
        }
    }

    /** r(LR6/g0;Ll7/q$b;)LI7/l0; */
    public static Object r(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.ProtoBuf$b$q$b) arg2).x();
                    o1 = api.l7.ProtoBuf$b$c$q$b$c.STAR;
                    if (o0 != o1) { block = 5; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.I7.StarProjectionImpl$U.$allocate();
                    arg2 = ((api.E7.TypeDeserializer$E) self).a;
                    arg2 = ((api.E7.m) arg2).c();
                    arg2 = ((api.E7.k) arg2).q();
                    arg2 = ((api.R6.ModuleDescriptor) arg2).n();
                    ((api.I7.StarProjectionImpl$U) arg1).$init(arg2);
                    block = 4; continue;
                case 3:
                    arg2 = api.I7.StarProjectionImpl$V.$allocate();
                    ((api.I7.StarProjectionImpl$V) arg2).$init(arg1);
                    arg1 = arg2;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.E7.ProtoEnumFlags.a;
                    o0 = ((api.l7.ProtoBuf$b$q$b) arg2).x();
                    o1 = "getProjection(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    arg1 = ((api.E7.ProtoEnumFlags) arg1).c(o0);
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).j();
                    o0 = api.n7.f.p(arg2, o0);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.I7.TypeProjectionImpl.$allocate();
                    o0 = api.K7.ErrorTypeKind.NO_RECORDED_TYPE;
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    arg2 = new api.java.lang.String[] {(api.java.lang.String) arg2};
                    arg2 = api.K7.ErrorUtils.d(o0, arg2);
                    ((api.I7.TypeProjectionImpl) arg1).$init(arg2);
                    return arg1;
                case 7:
                    arg2 = api.I7.TypeProjectionImpl.$allocate();
                    o0 = ((api.E7.TypeDeserializer$E) self).q(o0);
                    ((api.I7.TypeProjectionImpl) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }

    /** s(Ll7/q;)LI7/h0; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l7.ProtoBuf$q) arg1).m0();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.E7.TypeDeserializer$E) self).e;
                    i1 = ((api.l7.ProtoBuf$q) arg1).X();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptor.class);
                    if (o0 != null) { block = 17; continue; }
                case 2:
                    i0 = ((api.l7.ProtoBuf$q) arg1).X();
                    o0 = api.E7.TypeDeserializer$E.t(self, arg1, i0);
                    block = 17; continue;
                case 3:
                    i0 = ((api.l7.ProtoBuf$q) arg1).v0();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.l7.ProtoBuf$q) arg1).i0();
                    o0 = ((api.E7.TypeDeserializer$E) self).k(i0);
                    if (o0 != null) { block = 17; continue; }
                case 5:
                    o0 = api.K7.ErrorUtils.a;
                    o1 = api.K7.ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER;
                    iA1 = ((api.l7.ProtoBuf$q) arg1).i0();
                    arg1 = api.java.lang.String.valueOf$2(iA1);
                    o2 = ((api.E7.TypeDeserializer$E) self).d;
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) o2};
                    arg1 = ((api.K7.ErrorUtils) o0).e(o1, arg1);
                    return arg1;
                case 6:
                    i0 = ((api.l7.ProtoBuf$q) arg1).w0();
                    if (i0 == 0) { block = 14; continue; }
                case 7:
                    o0 = ((api.E7.TypeDeserializer$E) self).a;
                    o0 = ((api.E7.m) o0).g();
                    iA1 = ((api.l7.ProtoBuf$q) arg1).j0();
                    arg1 = ((api.n7.NameResolver) o0).getString(iA1);
                    o0 = ((api.E7.TypeDeserializer$E) self).j();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.TypeParameterDescriptor.class);
                    o2 = ((api.R6.Named) o2).getName();
                    o2 = ((api.q7.Name) o2).e();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg1);
                    if (i2 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeParameterDescriptor.class);
                    if (o0 != null) { block = 17; continue; }
                case 13:
                    o0 = api.K7.ErrorUtils.a;
                    o1 = api.K7.ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME;
                    o2 = ((api.E7.TypeDeserializer$E) self).a;
                    o2 = ((api.E7.m) o2).e();
                    o2 = ((api.java.lang.Object) o2).$toString();
                    arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1, (api.java.lang.String) o2};
                    arg1 = ((api.K7.ErrorUtils) o0).e(o1, arg1);
                    return arg1;
                case 14:
                    i0 = ((api.l7.ProtoBuf$q) arg1).u0();
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    o0 = ((api.E7.TypeDeserializer$E) self).f;
                    i1 = ((api.l7.ProtoBuf$q) arg1).h0();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptor.class);
                    if (o0 != null) { block = 17; continue; }
                case 16:
                    i0 = ((api.l7.ProtoBuf$q) arg1).h0();
                    o0 = api.E7.TypeDeserializer$E.t(self, arg1, i0);
                case 17:
                    arg1 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    return arg1;
                case 18:
                    arg1 = api.K7.ErrorUtils.a;
                    o0 = api.K7.ErrorTypeKind.UNKNOWN_TYPE;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.String[i1];
                    arg1 = ((api.K7.ErrorUtils) arg1).e(o0, o1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.E7.TypeDeserializer$E) self).c;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.E7.TypeDeserializer$E) self).b;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ". Child of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.E7.TypeDeserializer$E) self).b;
                    o2 = ((api.E7.TypeDeserializer$E) o2).c;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
