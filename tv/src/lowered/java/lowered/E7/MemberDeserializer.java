package lowered.E7;

/** MemberDeserializer.kt (E7.x) */
public final class MemberDeserializer {
    /** LE7/m; */
    public Object a;
    /** LE7/e; */
    public Object b;

    /** <init>(LE7/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E7.MemberDeserializer) self).a = arg1;
        o0 = api.E7.AnnotationDeserializer.$allocate();
        o1 = ((api.E7.m) arg1).c();
        o1 = ((api.E7.k) o1).q();
        arg1 = ((api.E7.m) arg1).c();
        arg1 = ((api.E7.k) arg1).r();
        ((api.E7.AnnotationDeserializer) o0).$init(o1, arg1);
        ((api.E7.MemberDeserializer) self).b = o0;
        return;
    }

    /** a(LE7/x;LR6/m;)LE7/A; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.E7.MemberDeserializer) arg1).c(arg2);
        return arg1;
    }

    /** b(LE7/x;)LE7/m; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.E7.MemberDeserializer) arg1).a;
        return arg1;
    }

    /** c(LR6/m;)LE7/A; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E7.ProtoContainer$b.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageFragmentDescriptor.class);
                    arg1 = ((api.R6.PackageFragmentDescriptor) arg1).d();
                    o1 = ((api.E7.MemberDeserializer) self).a;
                    o1 = ((api.E7.m) o1).g();
                    o2 = ((api.E7.MemberDeserializer) self).a;
                    o2 = ((api.E7.m) o2).j();
                    o3 = ((api.E7.MemberDeserializer) self).a;
                    o3 = ((api.E7.m) o3).d();
                    ((api.E7.ProtoContainer$b) o0).$init(arg1, o1, o2, o3);
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.G7.DeserializedClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.G7.DeserializedClassDescriptor.class);
                    o0 = ((api.G7.DeserializedClassDescriptor) arg1).b1();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** d(Ls7/q;ILE7/b;)LS6/g; */
    public static Object d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n7.Flags.c;
                    oA2 = ((api.n7.Flags$b) o0).f(arg2);
                    arg2 = ((api.java.lang.Boolean) oA2).booleanValue();
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.S6.Annotations$g.b;
                    arg1 = ((api.S6.Annotations$a$g$a) arg1).b();
                    return arg1;
                case 2:
                    oA2 = api.G7.DeserializedAnnotations$n.$allocate();
                    o0 = ((api.E7.MemberDeserializer) self).a;
                    o0 = ((api.E7.m) o0).h();
                    o1 = api.E7.MemberDeserializer$a.$allocate();
                    ((api.E7.MemberDeserializer$a) o1).$init(self, arg1, arg3);
                    ((api.G7.DeserializedAnnotations$n) oA2).$init(o0, o1);
                    return oA2;
            }
        }
    }

    /** e()LR6/Y; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.MemberDeserializer) self).a;
                    o0 = ((api.E7.m) o0).e();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.R6.ClassDescriptor) o0).F0();
                case 5:
                    return o2;
            }
        }
    }

    /** f(Ll7/n;Z)LS6/g; */
    public static Object f(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n7.Flags.c;
                    i1 = ((api.l7.ProtoBuf$n) arg1).b0();
                    o0 = ((api.n7.Flags$b) o0).f(i1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.S6.Annotations$g.b;
                    arg1 = ((api.S6.Annotations$a$g$a) arg1).b();
                    return arg1;
                case 2:
                    o0 = api.G7.DeserializedAnnotations$n.$allocate();
                    o1 = ((api.E7.MemberDeserializer) self).a;
                    o1 = ((api.E7.m) o1).h();
                    o2 = api.E7.MemberDeserializer$b.$allocate();
                    ((api.E7.MemberDeserializer$b) o2).$init(self, arg2, arg1);
                    ((api.G7.DeserializedAnnotations$n) o0).$init(o1, o2);
                    return o0;
            }
        }
    }

    /** g(Ls7/q;LE7/b;)LS6/g; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.G7.DeserializedAnnotations$a.$allocate();
        o1 = ((api.E7.MemberDeserializer) self).a;
        o1 = ((api.E7.m) o1).h();
        o2 = api.E7.MemberDeserializer$c.$allocate();
        ((api.E7.MemberDeserializer$c) o2).$init(self, arg1, arg2);
        ((api.G7.DeserializedAnnotations$a) o0).$init(o1, o2);
        return o0;
    }

    /** h(LG7/k;LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        ((api.U6.SimpleFunctionDescriptorImpl) arg1).l1(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** i(Ll7/d;Z)LR6/d; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i17 = 0, i18 = 0;
        o0 = self;
        o15 = arg1;
        o1 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o1 = ((api.E7.m) o1).e();
        o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
        api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
        o16 = o1;
        o16 = bridge.Runtime.cast(o16, api.R6.ClassDescriptor.class);
        o14 = api.G7.DeserializedMemberDescriptor$c.$allocate();
        i1 = ((api.l7.ProtoBuf$d) arg1).J();
        o13 = api.E7.AnnotatedCallableKind.FUNCTION;
        o4 = ((api.E7.MemberDeserializer) o0).d(o15, i1, o13);
        o6 = api.R6.CallableMemberDescriptor$a.DECLARATION;
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o8 = ((api.E7.m) o1).g();
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o9 = ((api.E7.m) o1).j();
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o10 = ((api.E7.m) o1).k();
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o11 = ((api.E7.m) o1).d();
        i17 = 1024;
        i18 = 0;
        o18 = null;
        i3 = 0;
        o3 = null;
        i12 = 0;
        o12 = null;
        o1 = o14;
        o2 = o16;
        i5 = arg2;
        o7 = arg1;
        o19 = o13;
        i13 = i17;
        oA2 = o14;
        o14 = o18;
        ((api.G7.DeserializedMemberDescriptor$c) o1).$init(o2, o3, o4, i5, o6, o7, o8, o9, o10, o11, o12, i13, o14);
        o1 = ((api.E7.MemberDeserializer) o0).a;
        o3 = api.n6.q.m();
        i8 = 60;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o2 = oA2;
        o1 = api.E7.m.b(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        o1 = ((api.E7.m) o1).f();
        o2 = ((api.l7.ProtoBuf$d) arg1).M();
        o3 = "getValueParameterList(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        o3 = o19;
        o1 = ((api.E7.MemberDeserializer) o1).o(o2, o15, o3);
        o2 = api.E7.ProtoEnumFlags.a;
        o3 = api.n7.Flags.d;
        i4 = ((api.l7.ProtoBuf$d) arg1).J();
        o3 = ((api.n7.Flags$d) o3).d(i4);
        o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$x.class);
        o2 = api.E7.ProtoEnumFlagsUtils.a(o2, o3);
        o3 = oA2;
        ((api.U6.ClassConstructorDescriptorImpl) o3).n1(o1, o2);
        o1 = ((api.R6.ClassDescriptor) o16).r();
        ((api.U6.FunctionDescriptorImpl) o3).d1(o1);
        i1 = ((api.R6.MemberDescriptor) o16).I();
        ((api.U6.FunctionDescriptorImpl) o3).T0(i1);
        o1 = api.n7.Flags.o;
        i2 = ((api.l7.ProtoBuf$d) arg1).J();
        o1 = ((api.n7.Flags$b) o1).f(i2);
        i1 = ((api.java.lang.Boolean) o1).booleanValue();
        i1 = i1 ^ 1;
        ((api.U6.FunctionDescriptorImpl) o3).V0(i1);
        return o3;
    }

    /** j(Ll7/i;)LR6/a0; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o30 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i9 = 0, i13 = 0, i14 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = self;
                    o10 = arg1;
                    o0 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
                    i0 = ((api.l7.ProtoBuf$i) arg1).t0();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.l7.ProtoBuf$i) arg1).d0();
                case 2:
                    i9 = i0;
                    block = 4; continue;
                case 3:
                    i0 = ((api.l7.ProtoBuf$i) arg1).f0();
                    i0 = ((api.E7.MemberDeserializer) o11).k(i0);
                    block = 2; continue;
                case 4:
                    o0 = api.E7.AnnotatedCallableKind.FUNCTION;
                    o15 = ((api.E7.MemberDeserializer) o11).d(o10, i9, o0);
                    i1 = api.n7.f.g(arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.E7.MemberDeserializer) o11).g(o10, o0);
                    block = 7; continue;
                case 6:
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                case 7:
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).e();
                    o1 = api.y7.DescriptorUtils.l(o1);
                    o2 = ((api.E7.MemberDeserializer) o11).a;
                    o2 = ((api.E7.m) o2).g();
                    i3 = ((api.l7.ProtoBuf$i) arg1).e0();
                    o2 = api.E7.NameResolverUtil.b(o2, i3);
                    o1 = ((api.q7.FqName) o1).c(o2);
                    o2 = api.E7.D.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = api.n7.VersionRequirement.b;
                    o1 = ((api.n7.VersionRequirement$a) o1).b();
                case 9:
                    o21 = o1;
                    block = 11; continue;
                case 10:
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).k();
                    block = 9; continue;
                case 11:
                    o8 = api.G7.DeserializedMemberDescriptor$k.$allocate();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o13 = ((api.E7.m) o1).e();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).g();
                    i2 = ((api.l7.ProtoBuf$i) arg1).e0();
                    o16 = api.E7.NameResolverUtil.b(o1, i2);
                    o1 = api.E7.ProtoEnumFlags.a;
                    o2 = api.n7.Flags.p;
                    o2 = ((api.n7.Flags$d) o2).d(i9);
                    o2 = bridge.Runtime.cast(o2, api.l7.ProtoBuf$j.class);
                    o17 = api.E7.ProtoEnumFlagsUtils.b(o1, o2);
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o19 = ((api.E7.m) o1).g();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o20 = ((api.E7.m) o1).j();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o22 = ((api.E7.m) o1).d();
                    i24 = 1024;
                    i25 = 0;
                    o25 = null;
                    i14 = 0;
                    o14 = null;
                    i23 = 0;
                    o23 = null;
                    o12 = o8;
                    o18 = arg1;
                    ((api.G7.DeserializedMemberDescriptor$k) o12).$init(o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, i24, o25);
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o2 = ((api.l7.ProtoBuf$i) arg1).m0();
                    o3 = "getTypeParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i29 = 60;
                    i30 = 0;
                    o30 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    o22 = o1;
                    o23 = o8;
                    o24 = o2;
                    o12 = api.E7.m.b(o22, o23, o24, o25, o26, o27, o28, i29, o30);
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).j();
                    o1 = api.n7.f.k(o10, o1);
                    if (o1 == null) { block = 15; continue; }
                case 12:
                    o2 = ((api.E7.m) o12).i();
                    o1 = ((api.E7.TypeDeserializer$E) o2).q(o1);
                    if (o1 == null) { block = 15; continue; }
                case 13:
                    o0 = api.u7.DescriptorFactory.i(o8, o1, o0);
                case 14:
                    o2 = o0;
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 16:
                    o3 = ((api.E7.MemberDeserializer) self).e();
                    o0 = ((api.E7.MemberDeserializer) o11).a;
                    o0 = ((api.E7.m) o0).j();
                    o0 = api.n7.f.c(o10, o0);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 17:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o0).next();
                    i6 = i1 + 1;
                    if (i1 >= 0) { block = 20; continue; }
                case 19:
                    api.n6.q.w();
                case 20:
                    o5 = bridge.Runtime.cast(o5, api.l7.ProtoBuf$q.class);
                    o1 = ((api.E7.MemberDeserializer) o11).n(o5, o12, o8, i1);
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    ((api.java.util.Collection) o4).add(o1);
                case 22:
                    i1 = i6;
                    block = 17; continue;
                case 23:
                    o0 = ((api.E7.m) o12).i();
                    o5 = ((api.E7.TypeDeserializer$E) o0).j();
                    o0 = ((api.E7.m) o12).f();
                    o1 = ((api.l7.ProtoBuf$i) arg1).q0();
                    o6 = "getValueParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o6);
                    o6 = api.E7.AnnotatedCallableKind.FUNCTION;
                    o6 = ((api.E7.MemberDeserializer) o0).o(o1, o10, o6);
                    o0 = ((api.E7.m) o12).i();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).j();
                    o1 = api.n7.f.m(o10, o1);
                    o7 = ((api.E7.TypeDeserializer$E) o0).q(o1);
                    o0 = api.E7.ProtoEnumFlags.a;
                    o1 = api.n7.Flags.e;
                    o1 = ((api.n7.Flags$d) o1).d(i9);
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$k.class);
                    o13 = ((api.E7.ProtoEnumFlags) o0).b(o1);
                    o1 = api.n7.Flags.d;
                    o1 = ((api.n7.Flags$d) o1).d(i9);
                    o1 = bridge.Runtime.cast(o1, api.l7.ProtoBuf$x.class);
                    o14 = api.E7.ProtoEnumFlagsUtils.a(o0, o1);
                    o15 = api.n6.L.h();
                    o0 = self;
                    o1 = o8;
                    o16 = o12;
                    o12 = o8;
                    o8 = o13;
                    i13 = i9;
                    o9 = o14;
                    o14 = o10;
                    o10 = o15;
                    ((api.E7.MemberDeserializer) o0).h(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    o0 = api.n7.Flags.q;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    o1 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).c1(i0);
                    o0 = api.n7.Flags.r;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).Z0(i0);
                    o0 = api.n7.Flags.u;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).U0(i0);
                    o0 = api.n7.Flags.s;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).b1(i0);
                    o0 = api.n7.Flags.t;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).f1(i0);
                    o0 = api.n7.Flags.v;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).e1(i0);
                    o0 = api.n7.Flags.w;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.U6.FunctionDescriptorImpl) o12).T0(i0);
                    o0 = api.n7.Flags.x;
                    o0 = ((api.n7.Flags$b) o0).f(i13);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = i0 ^ 1;
                    ((api.U6.FunctionDescriptorImpl) o12).V0(i0);
                    o0 = ((api.E7.MemberDeserializer) o11).a;
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).h();
                    o1 = ((api.E7.MemberDeserializer) o11).a;
                    o1 = ((api.E7.m) o1).j();
                    o2 = ((api.E7.m) o16).i();
                    o0 = ((api.E7.ContractDeserializer) o0).a(o14, o12, o1, o2);
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    o1 = ((api.m6.Tuples$n) o0).c();
                    o1 = bridge.Runtime.cast(o1, api.R6.CallableDescriptor$a.class);
                    o0 = ((api.m6.Tuples$n) o0).d();
                    ((api.U6.FunctionDescriptorImpl) o12).R0(o1, o0);
                case 25:
                    return o12;
            }
        }
    }

    /** k(I)I */
    public static int k(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 & 63;
        arg1 = arg1 >> 8;
        arg1 = arg1 << 6;
        i0 = i0 + arg1;
        return i0;
    }

    /** l(Ll7/n;)LR6/V; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o33 = null, o34 = null, o35 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, i23 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o15 = arg1;
                    o1 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o1);
                    i1 = ((api.l7.ProtoBuf$n) arg1).p0();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.l7.ProtoBuf$n) arg1).b0();
                case 2:
                    i3 = i1;
                    block = 4; continue;
                case 3:
                    i1 = ((api.l7.ProtoBuf$n) arg1).e0();
                    i1 = ((api.E7.MemberDeserializer) o0).k(i1);
                    block = 2; continue;
                case 4:
                    o14 = api.G7.DeserializedMemberDescriptor$j.$allocate();
                    o1 = o14;
                    o2 = ((api.E7.MemberDeserializer) o0).a;
                    o2 = ((api.E7.m) o2).e();
                    o4 = api.E7.AnnotatedCallableKind.PROPERTY;
                    o4 = ((api.E7.MemberDeserializer) o0).d(o15, i3, o4);
                    o9 = api.E7.ProtoEnumFlags.a;
                    o5 = api.n7.Flags.e;
                    o5 = ((api.n7.Flags$d) o5).d(i3);
                    o5 = bridge.Runtime.cast(o5, api.l7.ProtoBuf$k.class);
                    o5 = ((api.E7.ProtoEnumFlags) o9).b(o5);
                    o6 = api.n7.Flags.d;
                    o6 = ((api.n7.Flags$d) o6).d(i3);
                    o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$x.class);
                    o6 = api.E7.ProtoEnumFlagsUtils.a(o9, o6);
                    o7 = api.n7.Flags.y;
                    o7 = ((api.n7.Flags$b) o7).f(i3);
                    o13 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o13);
                    i7 = ((api.java.lang.Boolean) o7).booleanValue();
                    o8 = ((api.E7.MemberDeserializer) o0).a;
                    o8 = ((api.E7.m) o8).g();
                    i10 = ((api.l7.ProtoBuf$n) arg1).d0();
                    o8 = api.E7.NameResolverUtil.b(o8, i10);
                    o10 = api.n7.Flags.p;
                    o10 = ((api.n7.Flags$d) o10).d(i3);
                    o10 = bridge.Runtime.cast(o10, api.l7.ProtoBuf$j.class);
                    o9 = api.E7.ProtoEnumFlagsUtils.b(o9, o10);
                    o10 = api.n7.Flags.C;
                    o10 = ((api.n7.Flags$b) o10).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o10, o13);
                    i10 = ((api.java.lang.Boolean) o10).booleanValue();
                    o11 = api.n7.Flags.B;
                    o11 = ((api.n7.Flags$b) o11).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o13);
                    i11 = ((api.java.lang.Boolean) o11).booleanValue();
                    o12 = api.n7.Flags.E;
                    o12 = ((api.n7.Flags$b) o12).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o13);
                    i12 = ((api.java.lang.Boolean) o12).booleanValue();
                    o16 = o14;
                    o14 = api.n7.Flags.F;
                    o14 = ((api.n7.Flags$b) o14).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o14, o13);
                    i14 = ((api.java.lang.Boolean) o14).booleanValue();
                    o20 = o1;
                    o1 = o13;
                    i13 = i14;
                    o14 = api.n7.Flags.G;
                    o14 = ((api.n7.Flags$b) o14).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o14, o1);
                    i14 = ((api.java.lang.Boolean) o14).booleanValue();
                    o21 = o16;
                    o22 = o1;
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o16 = ((api.E7.m) o1).g();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o17 = ((api.E7.m) o1).j();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o18 = ((api.E7.m) o1).k();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o19 = ((api.E7.m) o1).d();
                    i1 = 0;
                    o1 = null;
                    i23 = i3;
                    o3 = o1;
                    o1 = o15;
                    o15 = arg1;
                    o1 = o20;
                    o24 = o22;
                    ((api.G7.DeserializedMemberDescriptor$j) o1).$init(o2, o3, o4, o5, o6, i7, o8, o9, i10, i11, i12, i13, i14, o15, o16, o17, o18, o19);
                    o4 = ((api.E7.MemberDeserializer) o0).a;
                    o6 = ((api.l7.ProtoBuf$n) arg1).n0();
                    o1 = "getTypeParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o1);
                    i11 = 60;
                    i12 = 0;
                    o12 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o5 = o21;
                    o1 = api.E7.m.b(o4, o5, o6, o7, o8, o9, o10, i11, o12);
                    o2 = api.n7.Flags.z;
                    i3 = i23;
                    o2 = ((api.n7.Flags$b) o2).f(i3);
                    o15 = o24;
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o15);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    i4 = api.n7.f.h(arg1);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = api.E7.AnnotatedCallableKind.PROPERTY_GETTER;
                    o14 = arg1;
                    o4 = ((api.E7.MemberDeserializer) o0).g(o14, o4);
                    block = 8; continue;
                case 7:
                    o14 = arg1;
                    o4 = api.S6.Annotations$g.b;
                    o4 = ((api.S6.Annotations$a$g$a) o4).b();
                case 8:
                    o5 = ((api.E7.m) o1).i();
                    o6 = ((api.E7.MemberDeserializer) o0).a;
                    o6 = ((api.E7.m) o6).j();
                    o6 = api.n7.f.n(o14, o6);
                    o5 = ((api.E7.TypeDeserializer$E) o5).q(o6);
                    o6 = ((api.E7.m) o1).i();
                    o6 = ((api.E7.TypeDeserializer$E) o6).j();
                    o7 = ((api.E7.MemberDeserializer) self).e();
                    o8 = ((api.E7.MemberDeserializer) o0).a;
                    o8 = ((api.E7.m) o8).j();
                    o8 = api.n7.f.l(o14, o8);
                    i16 = 0;
                    o16 = null;
                    if (o8 == null) { block = 11; continue; }
                case 9:
                    o9 = ((api.E7.m) o1).i();
                    o8 = ((api.E7.TypeDeserializer$E) o9).q(o8);
                    if (o8 == null) { block = 11; continue; }
                case 10:
                    o13 = o21;
                    o4 = api.u7.DescriptorFactory.i(o13, o8, o4);
                    o8 = o4;
                    block = 12; continue;
                case 11:
                    o13 = o21;
                    o8 = o16;
                case 12:
                    o4 = ((api.E7.MemberDeserializer) o0).a;
                    o4 = ((api.E7.m) o4).j();
                    o4 = api.n7.f.d(o14, o4);
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = 10;
                    i10 = api.n6.q.x(o4, i10);
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                    i12 = 0;
                    o12 = null;
                    i10 = i12;
                case 13:
                    i11 = ((api.java.util.Iterator) o4).hasNext();
                    if (i11 == 0) { block = 17; continue; }
                case 14:
                    o11 = ((api.java.util.Iterator) o4).next();
                    i17 = i10 + 1;
                    if (i10 >= 0) { block = 16; continue; }
                case 15:
                    api.n6.q.w();
                case 16:
                    o11 = bridge.Runtime.cast(o11, api.l7.ProtoBuf$q.class);
                    o10 = ((api.E7.MemberDeserializer) o0).n(o11, o1, o13, i10);
                    ((api.java.util.Collection) o9).add(o10);
                    i10 = i17;
                    block = 13; continue;
                case 17:
                    o4 = o13;
                    ((api.U6.PropertyDescriptorImpl) o4).Y0(o5, o6, o7, o8, o9);
                    o4 = api.n7.Flags.c;
                    o4 = ((api.n7.Flags$b) o4).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o15);
                    i5 = ((api.java.lang.Boolean) o4).booleanValue();
                    o11 = api.n7.Flags.d;
                    o4 = ((api.n7.Flags$d) o11).d(i3);
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.l7.ProtoBuf$x.class);
                    o4 = api.n7.Flags.e;
                    o7 = ((api.n7.Flags$d) o4).d(i3);
                    o7 = bridge.Runtime.cast(o7, api.l7.ProtoBuf$k.class);
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    i17 = api.n7.Flags.b(i5, o6, o7, i8, i9, i10);
                    i10 = 1;
                    if (i2 == 0) { block = 25; continue; }
                case 18:
                    i2 = ((api.l7.ProtoBuf$n) arg1).q0();
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    i2 = ((api.l7.ProtoBuf$n) arg1).c0();
                    block = 21; continue;
                case 20:
                    i2 = i17;
                case 21:
                    o5 = api.n7.Flags.K;
                    o5 = ((api.n7.Flags$b) o5).f(i2);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o15);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    o6 = api.n7.Flags.L;
                    o6 = ((api.n7.Flags$b) o6).f(i2);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o15);
                    i18 = ((api.java.lang.Boolean) o6).booleanValue();
                    o6 = api.n7.Flags.M;
                    o6 = ((api.n7.Flags$b) o6).f(i2);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o15);
                    i19 = ((api.java.lang.Boolean) o6).booleanValue();
                    o6 = api.E7.AnnotatedCallableKind.PROPERTY_GETTER;
                    o6 = ((api.E7.MemberDeserializer) o0).d(o14, i2, o6);
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o20 = api.U6.PropertyGetterDescriptorImpl.$allocate();
                    o7 = api.E7.ProtoEnumFlags.a;
                    o8 = ((api.n7.Flags$d) o4).d(i2);
                    o8 = bridge.Runtime.cast(o8, api.l7.ProtoBuf$k.class);
                    o8 = ((api.E7.ProtoEnumFlags) o7).b(o8);
                    o2 = ((api.n7.Flags$d) o11).d(i2);
                    o2 = bridge.Runtime.cast(o2, api.l7.ProtoBuf$x.class);
                    o2 = api.E7.ProtoEnumFlagsUtils.a(o7, o2);
                    i9 = i5 ^ 1;
                    o21 = ((api.U6.PropertyDescriptorImpl) o13).j();
                    i22 = 0;
                    o22 = null;
                    o23 = api.R6.SourceElement.a;
                    o7 = o4;
                    o4 = o20;
                    o5 = o13;
                    o34 = o7;
                    o7 = o8;
                    o8 = o2;
                    i2 = i10;
                    i10 = i18;
                    o2 = o11;
                    i11 = i19;
                    o12 = o21;
                    o19 = o1;
                    o1 = o13;
                    o13 = o22;
                    o21 = o2;
                    o2 = o14;
                    o14 = o23;
                    ((api.U6.PropertyGetterDescriptorImpl) o4).$init(o5, o6, o7, o8, i9, i10, i11, o12, o13, o14);
                    block = 24; continue;
                case 23:
                    o19 = o1;
                    o34 = o4;
                    o21 = o11;
                    o1 = o13;
                    o2 = o14;
                    o20 = api.u7.DescriptorFactory.d(o1, o6);
                    api.kotlin.jvm.internal.Intrinsics.c(o20);
                    o4 = o20;
                case 24:
                    o5 = ((api.U6.PropertyDescriptorImpl) o1).getReturnType();
                    ((api.U6.PropertyGetterDescriptorImpl) o4).N0(o5);
                    o14 = o4;
                    block = 26; continue;
                case 25:
                    o19 = o1;
                    o34 = o4;
                    o21 = o11;
                    o1 = o13;
                    o2 = o14;
                    o14 = o16;
                case 26:
                    o4 = api.n7.Flags.A;
                    o4 = ((api.n7.Flags$b) o4).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o15);
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    if (i4 == 0) { block = 32; continue; }
                case 27:
                    i4 = ((api.l7.ProtoBuf$n) arg1).x0();
                    if (i4 == 0) { block = 29; continue; }
                case 28:
                    i17 = ((api.l7.ProtoBuf$n) arg1).j0();
                case 29:
                    i4 = i17;
                    o5 = api.n7.Flags.K;
                    o5 = ((api.n7.Flags$b) o5).f(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o15);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    o6 = api.n7.Flags.L;
                    o6 = ((api.n7.Flags$b) o6).f(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o15);
                    i10 = ((api.java.lang.Boolean) o6).booleanValue();
                    o6 = api.n7.Flags.M;
                    o6 = ((api.n7.Flags$b) o6).f(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o15);
                    i11 = ((api.java.lang.Boolean) o6).booleanValue();
                    o13 = api.E7.AnnotatedCallableKind.PROPERTY_SETTER;
                    o6 = ((api.E7.MemberDeserializer) o0).d(o2, i4, o13);
                    if (i5 == 0) { block = 31; continue; }
                case 30:
                    o12 = api.U6.PropertySetterDescriptorImpl.$allocate();
                    o7 = api.E7.ProtoEnumFlags.a;
                    o8 = o34;
                    o8 = ((api.n7.Flags$d) o8).d(i4);
                    o8 = bridge.Runtime.cast(o8, api.l7.ProtoBuf$k.class);
                    o8 = ((api.E7.ProtoEnumFlags) o7).b(o8);
                    o9 = o21;
                    o4 = ((api.n7.Flags$d) o9).d(i4);
                    o4 = bridge.Runtime.cast(o4, api.l7.ProtoBuf$x.class);
                    o9 = api.E7.ProtoEnumFlagsUtils.a(o7, o4);
                    i4 = 1;
                    i17 = i5 ^ 1;
                    o20 = ((api.U6.PropertyDescriptorImpl) o1).j();
                    i21 = 0;
                    o21 = null;
                    o22 = api.R6.SourceElement.a;
                    o4 = o12;
                    o5 = o1;
                    o7 = o8;
                    o8 = o9;
                    i9 = i17;
                    o17 = o12;
                    o12 = o20;
                    o0 = o13;
                    o13 = o21;
                    o35 = o14;
                    o14 = o22;
                    ((api.U6.PropertySetterDescriptorImpl) o4).$init(o5, o6, o7, o8, i9, i10, i11, o12, o13, o14);
                    o27 = api.n6.q.m();
                    i32 = 60;
                    i33 = 0;
                    o33 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    o25 = o19;
                    o26 = o17;
                    o4 = api.E7.m.b(o25, o26, o27, o28, o29, o30, o31, i32, o33);
                    o4 = ((api.E7.m) o4).f();
                    o5 = ((api.l7.ProtoBuf$n) arg1).k0();
                    o5 = api.n6.q.e(o5);
                    o0 = ((api.E7.MemberDeserializer) o4).o(o5, o2, o0);
                    o0 = api.n6.q.M0(o0);
                    o0 = bridge.Runtime.cast(o0, api.R6.ValueParameterDescriptor.class);
                    o4 = o17;
                    ((api.U6.PropertySetterDescriptorImpl) o4).O0(o0);
                    o12 = o4;
                    block = 33; continue;
                case 31:
                    o35 = o14;
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                    o12 = api.u7.DescriptorFactory.e(o1, o6, o0);
                    api.kotlin.jvm.internal.Intrinsics.c(o12);
                    block = 33; continue;
                case 32:
                    o35 = o14;
                    o12 = o16;
                case 33:
                    o0 = api.n7.Flags.D;
                    o0 = ((api.n7.Flags$b) o0).f(i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o15);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = api.E7.MemberDeserializer$d.$allocate();
                    o3 = self;
                    ((api.E7.MemberDeserializer$d) o0).$init(o3, o2, o1);
                    ((api.U6.VariableDescriptorWithInitializerImpl) o1).I0(o0);
                    block = 36; continue;
                case 35:
                    o3 = self;
                case 36:
                    o0 = ((api.E7.MemberDeserializer) o3).a;
                    o0 = ((api.E7.m) o0).e();
                    i4 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 38; continue; }
                case 37:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 39; continue;
                case 38:
                    o0 = o16;
                case 39:
                    if (o0 == null) { block = 41; continue; }
                case 40:
                    o16 = ((api.R6.ClassDescriptor) o0).j();
                case 41:
                    o0 = o16;
                    o4 = api.R6.ClassKind.ANNOTATION_CLASS;
                    if (o0 != o4) { block = 43; continue; }
                case 42:
                    o0 = api.E7.MemberDeserializer$e.$allocate();
                    ((api.E7.MemberDeserializer$e) o0).$init(o3, o2, o1);
                    ((api.U6.VariableDescriptorWithInitializerImpl) o1).I0(o0);
                case 43:
                    o0 = api.U6.FieldDescriptorImpl.$allocate();
                    i4 = 0;
                    o4 = null;
                    o4 = ((api.E7.MemberDeserializer) o3).f(o2, i4);
                    ((api.U6.FieldDescriptorImpl) o0).$init(o4, o1);
                    o4 = api.U6.FieldDescriptorImpl.$allocate();
                    i5 = 1;
                    o2 = ((api.E7.MemberDeserializer) o3).f(o2, i5);
                    ((api.U6.FieldDescriptorImpl) o4).$init(o2, o1);
                    o2 = o35;
                    ((api.U6.PropertyDescriptorImpl) o1).S0(o2, o12, o0, o4);
                    return o1;
            }
        }
    }

    /** m(Ll7/r;)LR6/f0; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o21 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o12 = arg1;
                    o1 = "proto";
                    api.kotlin.jvm.internal.Intrinsics.f(o12, o1);
                    o1 = api.S6.Annotations$g.b;
                    o2 = ((api.l7.ProtoBuf$r) arg1).Q();
                    o3 = "getAnnotationList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.l7.ProtoBuf$b.class);
                    o5 = ((api.E7.MemberDeserializer) o0).b;
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o6 = ((api.E7.MemberDeserializer) o0).a;
                    o6 = ((api.E7.m) o6).g();
                    o4 = ((api.E7.AnnotationDeserializer) o5).a(o4, o6);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 3:
                    o4 = ((api.S6.Annotations$a$g$a) o1).a(o3);
                    o1 = api.E7.ProtoEnumFlags.a;
                    o2 = api.n7.Flags.d;
                    i3 = ((api.l7.ProtoBuf$r) arg1).V();
                    o2 = ((api.n7.Flags$d) o2).d(i3);
                    o2 = bridge.Runtime.cast(o2, api.l7.ProtoBuf$x.class);
                    o6 = api.E7.ProtoEnumFlagsUtils.a(o1, o2);
                    o15 = api.G7.DeserializedMemberDescriptor$l.$allocate();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o2 = ((api.E7.m) o1).h();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o3 = ((api.E7.m) o1).e();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o1 = ((api.E7.m) o1).g();
                    i5 = ((api.l7.ProtoBuf$r) arg1).X();
                    o5 = api.E7.NameResolverUtil.b(o1, i5);
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o8 = ((api.E7.m) o1).g();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o9 = ((api.E7.m) o1).j();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o10 = ((api.E7.m) o1).k();
                    o1 = ((api.E7.MemberDeserializer) o0).a;
                    o11 = ((api.E7.m) o1).d();
                    o1 = o15;
                    o7 = arg1;
                    ((api.G7.DeserializedMemberDescriptor$l) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11);
                    o13 = ((api.E7.MemberDeserializer) o0).a;
                    o1 = ((api.l7.ProtoBuf$r) arg1).a0();
                    o2 = "getTypeParameterList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i20 = 60;
                    i21 = 0;
                    o21 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o14 = o15;
                    o2 = o15;
                    o15 = o1;
                    o1 = api.E7.m.b(o13, o14, o15, o16, o17, o18, o19, i20, o21);
                    o3 = ((api.E7.m) o1).i();
                    o3 = ((api.E7.TypeDeserializer$E) o3).j();
                    o4 = ((api.E7.m) o1).i();
                    o5 = ((api.E7.MemberDeserializer) o0).a;
                    o5 = ((api.E7.m) o5).j();
                    o5 = api.n7.f.r(o12, o5);
                    i6 = 0;
                    o6 = null;
                    o4 = ((api.E7.TypeDeserializer$E) o4).l(o5, i6);
                    o1 = ((api.E7.m) o1).i();
                    o5 = ((api.E7.MemberDeserializer) o0).a;
                    o5 = ((api.E7.m) o5).j();
                    o5 = api.n7.f.e(o12, o5);
                    o1 = ((api.E7.TypeDeserializer$E) o1).l(o5, i6);
                    ((api.G7.DeserializedMemberDescriptor$l) o2).N0(o3, o4, o1);
                    return o2;
            }
        }
    }

    /** n(Ll7/q;LE7/m;LR6/a;I)LR6/Y; */
    public static Object n(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = ((api.E7.m) arg2).i();
        arg1 = ((api.E7.TypeDeserializer$E) arg2).q(arg1);
        arg2 = api.S6.Annotations$g.b;
        arg2 = ((api.S6.Annotations$a$g$a) arg2).b();
        i0 = 0;
        o0 = null;
        arg1 = api.u7.DescriptorFactory.b(arg3, arg1, o0, arg2, arg4);
        return arg1;
    }

    /** o(Ljava/util/List;Ls7/q;LE7/b;)Ljava/util/List; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i15 = 0, i16 = 0, i17 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o0 = ((api.E7.MemberDeserializer) o7).a;
                    o0 = ((api.E7.m) o0).e();
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o20 = o0;
                    o20 = bridge.Runtime.cast(o20, api.R6.CallableDescriptor.class);
                    o0 = ((api.R6.DeclarationDescriptorNonRoot) o20).b();
                    o1 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o21 = ((api.E7.MemberDeserializer) o7).c(o0);
                    o15 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    o1 = arg1;
                    i0 = api.n6.q.x(o1, i0);
                    ((api.java.util.ArrayList) o15).$init(i0);
                    o22 = ((api.java.lang.Iterable) arg1).iterator();
                    i23 = 0;
                    o23 = null;
                    i11 = i23;
                case 1:
                    i0 = ((api.java.util.Iterator) o22).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o22).next();
                    i24 = i11 + 1;
                    if (i11 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o8 = o0;
                    o8 = bridge.Runtime.cast(o8, api.l7.ProtoBuf$u.class);
                    i0 = ((api.l7.ProtoBuf$u) o8).Q();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.l7.ProtoBuf$u) o8).K();
                    i9 = i0;
                    block = 7; continue;
                case 6:
                    i9 = i23;
                case 7:
                    o10 = "get(...)";
                    if (o21 == null) { block = 10; continue; }
                case 8:
                    o0 = api.n7.Flags.c;
                    o0 = ((api.n7.Flags$b) o0).f(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o10);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o12 = api.G7.DeserializedAnnotations$n.$allocate();
                    o0 = ((api.E7.MemberDeserializer) o7).a;
                    o13 = ((api.E7.m) o0).h();
                    o14 = api.E7.MemberDeserializer$f.$allocate();
                    o0 = o14;
                    o1 = self;
                    o2 = o21;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = i11;
                    o6 = o8;
                    ((api.E7.MemberDeserializer$f) o0).$init(o1, o2, o3, o4, i5, o6);
                    ((api.G7.DeserializedAnnotations$n) o12).$init(o13, o14);
                    block = 11; continue;
                case 10:
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                    o12 = o0;
                case 11:
                    o0 = ((api.E7.MemberDeserializer) o7).a;
                    o0 = ((api.E7.m) o0).g();
                    i1 = ((api.l7.ProtoBuf$u) o8).L();
                    o13 = api.E7.NameResolverUtil.b(o0, i1);
                    o0 = ((api.E7.MemberDeserializer) o7).a;
                    o0 = ((api.E7.m) o0).i();
                    o1 = ((api.E7.MemberDeserializer) o7).a;
                    o1 = ((api.E7.m) o1).j();
                    o1 = api.n7.f.q(o8, o1);
                    o14 = ((api.E7.TypeDeserializer$E) o0).q(o1);
                    o0 = api.n7.Flags.H;
                    o0 = ((api.n7.Flags$b) o0).f(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o10);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.n7.Flags.I;
                    o1 = ((api.n7.Flags$b) o1).f(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o10);
                    i16 = ((api.java.lang.Boolean) o1).booleanValue();
                    o1 = api.n7.Flags.J;
                    o1 = ((api.n7.Flags$b) o1).f(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o10);
                    i17 = ((api.java.lang.Boolean) o1).booleanValue();
                    o1 = ((api.E7.MemberDeserializer) o7).a;
                    o1 = ((api.E7.m) o1).j();
                    o1 = api.n7.f.t(o8, o1);
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    o2 = ((api.E7.MemberDeserializer) o7).a;
                    o2 = ((api.E7.m) o2).i();
                    o1 = ((api.E7.TypeDeserializer$E) o2).q(o1);
                case 13:
                    o18 = o1;
                    block = 15; continue;
                case 14:
                    i1 = 0;
                    o1 = null;
                    block = 13; continue;
                case 15:
                    o1 = api.R6.SourceElement.a;
                    o2 = "NO_SOURCE";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    i10 = 0;
                    o10 = null;
                    o8 = o2;
                    o9 = o20;
                    o3 = o15;
                    i15 = i0;
                    o19 = o1;
                    ((api.U6.ValueParameterDescriptorImpl) o8).$init(o9, o10, i11, o12, o13, o14, i15, i16, i17, o18, o19);
                    ((api.java.util.Collection) o3).add(o2);
                    o15 = o3;
                    i11 = i24;
                    block = 1; continue;
                case 16:
                    o3 = o15;
                    o0 = api.n6.q.Z0(o3);
                    return o0;
            }
        }
    }
}
