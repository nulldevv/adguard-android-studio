package lowered.U6;

/** TypeAliasConstructorDescriptor.kt (U6.J$a) */
public final class TypeAliasConstructorDescriptor$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.U6.TypeAliasConstructorDescriptor$a) self).$init();
        return;
    }

    /** a(LU6/J$a;LR6/f0;)LI7/q0; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.U6.TypeAliasConstructorDescriptor$a) arg1).c(arg2);
        return arg1;
    }

    /** b(LH7/n;LR6/f0;LR6/d;)LU6/I; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = arg2;
                    o10 = arg3;
                    o0 = "storageManager";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o0 = "typeAliasDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
                    o0 = "constructor";
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o0);
                    o11 = self;
                    o12 = ((api.U6.TypeAliasConstructorDescriptor$a) o11).c(o9);
                    i13 = 0;
                    o13 = null;
                    if (o12 != null) { block = 2; continue; }
                case 1:
                    return o13;
                case 2:
                    o14 = ((api.R6.ClassConstructorDescriptor) o10).c(o12);
                    if (o14 != null) { block = 4; continue; }
                case 3:
                    return o13;
                case 4:
                    o15 = api.U6.TypeAliasConstructorDescriptor$J.$allocate();
                    o5 = ((api.S6.Annotations$a) arg3).getAnnotations();
                    o6 = ((api.R6.CallableMemberDescriptor) arg3).j();
                    o0 = "getKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o0);
                    o7 = ((api.R6.DeclarationDescriptorWithSource) arg2).getSource();
                    o0 = "getSource(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o15;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = o14;
                    ((api.U6.TypeAliasConstructorDescriptor$J) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = ((api.R6.CallableDescriptor) arg3).i();
                    o5 = api.U6.FunctionDescriptorImpl.L0(o15, o0, o12);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    return o13;
                case 6:
                    o0 = ((api.R6.ConstructorDescriptor) o14).getReturnType();
                    o0 = ((api.I7.KotlinType$G) o0).M0();
                    o0 = api.I7.D.c(o0);
                    o1 = ((api.R6.ClassifierDescriptor) arg2).r();
                    o2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o6 = api.I7.SpecialTypes$T.j(o0, o1);
                    o0 = ((api.R6.CallableDescriptor) arg3).b0();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.R6.ValueDescriptor) o0).getType();
                    o1 = api.I7.Variance.INVARIANT;
                    o0 = ((api.I7.TypeSubstitutor) o12).n(o0, o1);
                    o1 = api.S6.Annotations$g.b;
                    o1 = ((api.S6.Annotations$a$g$a) o1).b();
                    o13 = api.u7.DescriptorFactory.i(o15, o0, o1);
                case 8:
                    o1 = o13;
                    o0 = ((api.R6.TypeAliasDescriptor) arg2).p();
                    if (o0 == null) { block = 14; continue; }
                case 9:
                    o2 = ((api.R6.CallableDescriptor) arg3).m0();
                    o3 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                    i4 = 0;
                    o4 = null;
                case 10:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 11:
                    o7 = ((api.java.util.Iterator) o2).next();
                    i8 = i4 + 1;
                    if (i4 >= 0) { block = 13; continue; }
                case 12:
                    api.n6.q.w();
                case 13:
                    o7 = bridge.Runtime.cast(o7, api.R6.ReceiverParameterDescriptor.class);
                    o10 = ((api.R6.ValueDescriptor) o7).getType();
                    o13 = api.I7.Variance.INVARIANT;
                    o10 = ((api.I7.TypeSubstitutor) o12).n(o10, o13);
                    o7 = ((api.R6.ReceiverParameterDescriptor) o7).getValue();
                    o13 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver";
                    api.kotlin.jvm.internal.Intrinsics.d(o7, o13);
                    o7 = bridge.Runtime.cast(o7, api.C7.ImplicitReceiver.class);
                    o7 = ((api.C7.ImplicitReceiver) o7).a();
                    o13 = api.S6.Annotations$g.b;
                    o13 = ((api.S6.Annotations$a$g$a) o13).b();
                    o4 = api.u7.DescriptorFactory.c(o0, o10, o7, o13, i4);
                    ((api.java.util.Collection) o3).add(o4);
                    i4 = i8;
                    block = 10; continue;
                case 14:
                    o0 = api.n6.q.m();
                    o3 = o0;
                case 15:
                    o4 = ((api.R6.ClassifierDescriptorWithTypeParameters) arg2).t();
                    o7 = api.R6.Modality.FINAL;
                    o8 = ((api.R6.MemberDescriptor) arg2).getVisibility();
                    i2 = 0;
                    o2 = null;
                    o0 = o15;
                    ((api.U6.FunctionDescriptorImpl) o0).O0(o1, o2, o3, o4, o5, o6, o7, o8);
                    return o15;
            }
        }
    }

    /** c(LR6/f0;)LI7/q0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.TypeAliasDescriptor) arg1).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.R6.TypeAliasDescriptor) arg1).T();
                    arg1 = api.I7.TypeSubstitutor.f(arg1);
                    return arg1;
            }
        }
    }
}
