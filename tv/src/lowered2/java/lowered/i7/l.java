package lowered.i7;

/** signatureEnhancement.kt (i7.l) */
public final class l {
    /** Li7/d; */
    public Object a;

    /** <init>(Li7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "typeEnhancement";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i7.l) self).a = arg1;
        return;
    }

    /** d(Li7/l;LR6/b;LS6/a;ZLd7/g;La7/b;Li7/q;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LI7/G; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10 & 32;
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
                    i4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o9 = arg9;
                    o0 = ((api.i7.l) o1).b(o2, o3, i4, o5, o6, o7, i8, o9);
                    return o0;
            }
        }
    }

    /** e(Li7/l;Li7/n;LI7/G;Ljava/util/List;Li7/q;ZILjava/lang/Object;)LI7/G; */
    public static Object e(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null;
        int i5 = 0, iA4 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 4;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    iA4 = 0;
                    arg5 = null;
                case 2:
                    o4 = arg5;
                    iA4 = arg7 & 8;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    arg6 = 0;
                    oA5 = null;
                case 4:
                    i5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    arg1 = ((api.i7.l) o0).c(o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** a(LI7/G;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.i7.l$a.e;
        iA1 = api.I7.TypeUtils.c(arg1, o0);
        return iA1;
    }

    /** b(LR6/b;LS6/a;ZLd7/g;La7/b;Li7/q;ZLkotlin/jvm/functions/Function1;)LI7/G; */
    public static Object b(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg8;
                    o9 = api.i7.n.$allocate();
                    i7 = 16;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o9;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.i7.n) o1).$init(o2, i3, o4, o5, i6, i7, o8);
                    o1 = arg1;
                    o2 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o1 = ((api.R6.CallableMemberDescriptor) arg1).e();
                    o3 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.R6.CallableMemberDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o4 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o4);
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = self;
                    o1 = o9;
                    o4 = arg6;
                    i5 = arg7;
                    o0 = ((api.i7.l) o0).c(o1, o2, o3, o4, i5);
                    return o0;
            }
        }
    }

    /** c(Li7/n;LI7/G;Ljava/util/List;Li7/q;Z)LI7/G; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.i7.l) self).a;
        arg3 = ((api.i7.AbstractSignatureParts) arg1).b(arg2, arg3, arg4, arg5);
        iA1 = ((api.i7.n) arg1).u();
        arg1 = ((api.i7.d) o0).a(arg2, arg3, iA1);
        return arg1;
    }

    /** f(LR6/b;Ld7/g;)LR6/b; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = self;
                    o12 = arg1;
                    i0 = (o12 instanceof api.c7.JavaCallableMemberDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o12;
                case 2:
                    o13 = o12;
                    o13 = bridge.Runtime.cast(o13, api.c7.JavaCallableMemberDescriptor.class);
                    o0 = ((api.R6.CallableMemberDescriptor) o13).j();
                    o1 = api.R6.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    i7 = 1;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    o0 = ((api.R6.CallableMemberDescriptor) o13).a();
                    o0 = ((api.R6.CallableMemberDescriptor) o0).e();
                    i0 = ((api.java.util.Collection) o0).size();
                    if (i0 != i7) { block = 5; continue; }
                case 4:
                    return o12;
                case 5:
                    o0 = ((api.i7.l) self).k(arg1, arg2);
                    o8 = arg2;
                    o9 = api.d7.a.h(o8, o0);
                    i0 = (o12 instanceof api.c7.JavaPropertyDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = o12;
                    o0 = bridge.Runtime.cast(o0, api.c7.JavaPropertyDescriptor.class);
                    o1 = ((api.U6.PropertyDescriptorImpl) o0).O0();
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    i1 = ((api.U6.PropertyAccessorDescriptorImpl) o1).S();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.U6.PropertyDescriptorImpl) o0).O0();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o10 = o0;
                    block = 10; continue;
                case 9:
                    o10 = o12;
                case 10:
                    o0 = ((api.R6.CallableDescriptor) o13).h0();
                    i14 = 0;
                    o14 = null;
                    if (o0 == null) { block = 18; continue; }
                case 11:
                    i0 = (o10 instanceof api.R6.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = o10;
                    o0 = bridge.Runtime.cast(o0, api.R6.FunctionDescriptor.class);
                    block = 14; continue;
                case 13:
                    o0 = o14;
                case 14:
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.c7.JavaMethodDescriptor.N;
                    o0 = ((api.R6.CallableDescriptor) o0).W(o1);
                    o0 = bridge.Runtime.cast(o0, api.R6.ValueParameterDescriptor.class);
                    o2 = o0;
                    block = 17; continue;
                case 16:
                    o2 = o14;
                case 17:
                    i5 = 0;
                    o5 = null;
                    o6 = api.i7.l$b.e;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    o1 = arg1;
                    o3 = o9;
                    o0 = ((api.i7.l) o0).j(o1, o2, o3, o4, i5, o6);
                    o15 = o0;
                    block = 19; continue;
                case 18:
                    o15 = o14;
                case 19:
                    i0 = (o12 instanceof api.c7.JavaMethodDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = o12;
                    o0 = bridge.Runtime.cast(o0, api.c7.JavaMethodDescriptor.class);
                    block = 22; continue;
                case 21:
                    o0 = o14;
                case 22:
                    i6 = 0;
                    o6 = null;
                    if (o0 == null) { block = 25; continue; }
                case 23:
                    o1 = api.j7.SignatureBuildingComponents.a;
                    o2 = ((api.U6.DeclarationDescriptorNonRootImpl) o0).b();
                    o3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassDescriptor.class);
                    i3 = 3;
                    o0 = api.j7.y.c(o0, i6, i6, i3, o14);
                    o0 = api.j7.x.a(o1, o2, o0);
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    o1 = api.i7.j.d();
                    o0 = ((api.java.util.Map) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.i7.k.class);
                    o16 = o0;
                    block = 26; continue;
                case 25:
                    o16 = o14;
                case 26:
                    if (o16 == null) { block = 28; continue; }
                case 27:
                    o0 = ((api.i7.k) o16).a();
                    ((api.java.util.List) o0).size();
                    o0 = ((api.R6.CallableDescriptor) o13).i();
                    ((api.java.util.List) o0).size();
                case 28:
                    o0 = ((api.d7.g) arg2).a();
                    o0 = ((api.d7.b) o0).i();
                    i0 = api.a7.J.c(o0);
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.d7.g) o9).a();
                    o0 = ((api.d7.b) o0).q();
                    i0 = ((api.d7.c) o0).b();
                    if (i0 == 0) { block = 32; continue; }
                case 30:
                    i0 = api.a7.J.b(arg1);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    i8 = i7;
                    block = 33; continue;
                case 32:
                    i8 = i6;
                case 33:
                    o0 = ((api.R6.CallableDescriptor) o10).i();
                    o5 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o5);
                    o4 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i1 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o4).$init(i1);
                    o17 = ((api.java.lang.Iterable) o0).iterator();
                case 34:
                    i0 = ((api.java.util.Iterator) o17).hasNext();
                    if (i0 == 0) { block = 40; continue; }
                case 35:
                    o0 = ((api.java.util.Iterator) o17).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.R6.ValueParameterDescriptor.class);
                    if (o16 == null) { block = 38; continue; }
                case 36:
                    o0 = ((api.i7.k) o16).a();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    i1 = ((api.R6.ValueParameterDescriptor) o2).f();
                    o0 = api.n6.q.p0(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.i7.q.class);
                    o18 = o0;
                    block = 39; continue;
                case 38:
                    o18 = o14;
                case 39:
                    o1 = api.i7.l$d.$allocate();
                    ((api.i7.l$d) o1).$init(o2);
                    o0 = self;
                    o19 = o1;
                    o1 = arg1;
                    i14 = i3;
                    o3 = o9;
                    o14 = o4;
                    o4 = o18;
                    o20 = o5;
                    i5 = i8;
                    i18 = i6;
                    o6 = o19;
                    o0 = ((api.i7.l) o0).j(o1, o2, o3, o4, i5, o6);
                    ((api.java.util.Collection) o14).add(o0);
                    o4 = o14;
                    i6 = i18;
                    o5 = o20;
                    i3 = 10;
                    i14 = 0;
                    o14 = null;
                    block = 34; continue;
                case 40:
                    o14 = o4;
                    o20 = o5;
                    i18 = i6;
                    i0 = (o12 instanceof api.R6.PropertyDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    o0 = o12;
                    o0 = bridge.Runtime.cast(o0, api.R6.PropertyDescriptor.class);
                    block = 43; continue;
                case 42:
                    i0 = 0;
                    o0 = null;
                case 43:
                    if (o0 == null) { block = 47; continue; }
                case 44:
                    i0 = api.e7.JavaDescriptorUtil.a(o0);
                    if (i0 != i7) { block = 47; continue; }
                case 45:
                    o0 = api.a7.AnnotationQualifierApplicabilityType.FIELD;
                case 46:
                    o5 = o0;
                    block = 48; continue;
                case 47:
                    o0 = api.a7.AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
                    block = 46; continue;
                case 48:
                    if (o16 == null) { block = 50; continue; }
                case 49:
                    o0 = ((api.i7.k) o16).b();
                    o6 = o0;
                    block = 51; continue;
                case 50:
                    i6 = 0;
                    o6 = null;
                case 51:
                    o8 = api.i7.l$c.e;
                    i16 = 32;
                    i17 = 0;
                    o17 = null;
                    i3 = 1;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = o10;
                    o4 = o9;
                    i9 = i16;
                    o10 = o17;
                    o0 = api.i7.l.d(o0, o1, o2, i3, o4, o5, o6, i7, o8, i9, o10);
                    o1 = ((api.R6.CallableDescriptor) o13).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    i1 = ((api.i7.l) o11).a(o1);
                    o2 = "getType(...)";
                    if (i1 != 0) { block = 63; continue; }
                case 52:
                    o1 = ((api.R6.CallableDescriptor) o13).h0();
                    if (o1 == null) { block = 55; continue; }
                case 53:
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    if (o1 == null) { block = 55; continue; }
                case 54:
                    i1 = ((api.i7.l) o11).a(o1);
                    if (i1 != 0) { block = 63; continue; }
                case 55:
                    o1 = ((api.R6.CallableDescriptor) o13).i();
                    o3 = o20;
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    i3 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 58; continue; }
                case 56:
                    i3 = ((api.java.util.Collection) o1).isEmpty();
                    if (i3 == 0) { block = 58; continue; }
                case 57:
                    block = 62; continue;
                case 58:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 59:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 62; continue; }
                case 60:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.ValueParameterDescriptor.class);
                    o3 = ((api.R6.ValueDescriptor) o3).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    i3 = ((api.i7.l) o11).a(o3);
                    if (i3 == 0) { block = 59; continue; }
                case 61:
                    block = 63; continue;
                case 62:
                    i1 = 0;
                    o1 = null;
                    block = 64; continue;
                case 63:
                    o1 = api.x7.DescriptorBasedDeprecationInfo$d.a();
                    o3 = api.a7.j.$allocate();
                    ((api.a7.j) o3).$init(o12);
                    o1 = api.m6.Tuples$t.a(o1, o3);
                case 64:
                    if (o15 != null) { block = 75; continue; }
                case 65:
                    if (o0 != null) { block = 75; continue; }
                case 66:
                    i3 = ((api.java.util.Collection) o14).isEmpty();
                    if (i3 == 0) { block = 68; continue; }
                case 67:
                    block = 72; continue;
                case 68:
                    o3 = ((api.java.lang.Iterable) o14).iterator();
                case 69:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 72; continue; }
                case 70:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    if (o4 == null) { block = 69; continue; }
                case 71:
                    block = 75; continue;
                case 72:
                    if (o1 == null) { block = 74; continue; }
                case 73:
                    block = 75; continue;
                case 74:
                    return o12;
                case 75:
                    if (o15 != null) { block = 79; continue; }
                case 76:
                    o3 = ((api.R6.CallableDescriptor) o13).h0();
                    if (o3 == null) { block = 78; continue; }
                case 77:
                    o3 = ((api.R6.ValueDescriptor) o3).getType();
                    o15 = o3;
                    block = 79; continue;
                case 78:
                    i15 = 0;
                    o15 = null;
                case 79:
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o14, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o4 = ((api.java.lang.Iterable) o14).iterator();
                    i6 = i18;
                case 80:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 86; continue; }
                case 81:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i7 = i6 + 1;
                    if (i6 >= 0) { block = 83; continue; }
                case 82:
                    api.n6.q.w();
                case 83:
                    o5 = bridge.Runtime.cast(o5, api.I7.KotlinType$G.class);
                    if (o5 != null) { block = 85; continue; }
                case 84:
                    o5 = ((api.R6.CallableDescriptor) o13).i();
                    o5 = ((api.java.util.List) o5).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.R6.ValueParameterDescriptor.class);
                    o5 = ((api.R6.ValueDescriptor) o5).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o2);
                case 85:
                    ((api.java.util.Collection) o3).add(o5);
                    i6 = i7;
                    block = 80; continue;
                case 86:
                    if (o0 != null) { block = 88; continue; }
                case 87:
                    o0 = ((api.R6.CallableDescriptor) o13).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 88:
                    o0 = ((api.c7.JavaCallableMemberDescriptor) o13).H(o15, o3, o0, o1);
                    o1 = "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    return o0;
            }
        }
    }

    /** g(Ld7/g;Ljava/util/Collection;)Ljava/util/Collection; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "platformSignatures";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.CallableMemberDescriptor.class);
                    o1 = ((api.i7.l) self).f(o1, arg1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** h(LI7/G;Ld7/g;)LI7/G; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.i7.n.$allocate();
                    o5 = api.a7.AnnotationQualifierApplicabilityType.TYPE_USE;
                    i6 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = o0;
                    o4 = arg2;
                    ((api.i7.n) o1).$init(o2, i3, o4, o5, i6);
                    o4 = api.n6.q.m();
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = o0;
                    o3 = arg1;
                    arg2 = api.i7.l.e(o1, o2, o3, o4, o5, i6, i7, o8);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** i(LR6/g0;Ljava/util/List;Ld7/g;)Ljava/util/List; */
    public static Object i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeParameter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "bounds";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$G.class);
                    o2 = api.i7.l$e.e;
                    i2 = api.N7.TypeUtils.b(o1, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o11 = api.i7.n.$allocate();
                    o7 = api.a7.AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                    i9 = 16;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i8 = 0;
                    o8 = null;
                    o3 = o11;
                    o4 = arg1;
                    o6 = arg3;
                    ((api.i7.n) o3).$init(o4, i5, o6, o7, i8, i9, o10);
                    o5 = api.n6.q.m();
                    i8 = 12;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o4 = o1;
                    o2 = api.i7.l.e(o2, o3, o4, o5, o6, i7, i8, o9);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** j(LR6/b;LR6/k0;Ld7/g;Li7/q;ZLkotlin/jvm/functions/Function1;)LI7/G; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.S6.Annotations$a) arg2).getAnnotations();
                    o0 = api.d7.a.h(arg3, o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o4 = o0;
                    block = 5; continue;
                case 4:
                    o4 = arg3;
                case 5:
                    o5 = api.a7.AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o6 = arg4;
                    i7 = arg5;
                    o8 = arg6;
                    o0 = ((api.i7.l) o0).b(o1, o2, i3, o4, o5, o6, i7, o8);
                    return o0;
            }
        }
    }

    /** k(LR6/b;Ld7/g;)LS6/g; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.s.a(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.S6.Annotations$a) arg1).getAnnotations();
                    return arg1;
                case 2:
                    i1 = (o0 instanceof api.e7.LazyJavaClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.e7.LazyJavaClassDescriptor.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.e7.LazyJavaClassDescriptor) o0).N0();
                case 7:
                    if (o2 == null) { block = 14; continue; }
                case 8:
                    i0 = ((api.java.util.Collection) o2).isEmpty();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h7.a.class);
                    o3 = api.e7.LazyJavaAnnotationDescriptor.$allocate();
                    i4 = 1;
                    ((api.e7.LazyJavaAnnotationDescriptor) o3).$init(arg2, o2, i4);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 11; continue;
                case 13:
                    arg2 = api.S6.Annotations$g.b;
                    arg1 = ((api.S6.Annotations$a) arg1).getAnnotations();
                    arg1 = api.n6.q.F0(arg1, o0);
                    arg1 = ((api.S6.Annotations$a$g$a) arg2).a(arg1);
                    return arg1;
                case 14:
                    arg1 = ((api.S6.Annotations$a) arg1).getAnnotations();
                    return arg1;
            }
        }
    }
}
