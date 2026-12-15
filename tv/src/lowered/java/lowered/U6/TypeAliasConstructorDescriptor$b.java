package lowered.U6;

/** TypeAliasConstructorDescriptor.kt (U6.J$b) */
public final class TypeAliasConstructorDescriptor$b {
    /** LU6/J; */
    public Object e;
    /** LR6/d; */
    public Object i;

    /** <init>(LU6/J;LR6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.U6.TypeAliasConstructorDescriptor$b) self).e = arg1;
        ((api.U6.TypeAliasConstructorDescriptor$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LU6/J; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i3 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = api.U6.TypeAliasConstructorDescriptor$J.$allocate();
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).e;
                    o1 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).e0();
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).e;
                    o2 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).l1();
                    o3 = ((api.U6.TypeAliasConstructorDescriptor$b) self).i;
                    o4 = ((api.U6.TypeAliasConstructorDescriptor$b) self).e;
                    o5 = ((api.S6.Annotations$a) o3).getAnnotations();
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).i;
                    o6 = ((api.R6.CallableMemberDescriptor) o0).j();
                    o0 = "getKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o0);
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).e;
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).l1();
                    o7 = ((api.R6.DeclarationDescriptorWithSource) o0).getSource();
                    o0 = "getSource(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
                    i8 = 0;
                    o8 = null;
                    o0 = o9;
                    ((api.U6.TypeAliasConstructorDescriptor$J) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).e;
                    o1 = ((api.U6.TypeAliasConstructorDescriptor$b) self).i;
                    o2 = api.U6.TypeAliasConstructorDescriptor$J.P;
                    o3 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).l1();
                    o2 = api.U6.TypeAliasConstructorDescriptor$a.a(o2, o3);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    o4 = ((api.R6.CallableDescriptor) o1).b0();
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.R6.ReceiverParameterDescriptor) o4).c(o2);
                case 4:
                    o1 = ((api.R6.CallableDescriptor) o1).m0();
                    o4 = "getContextReceiverParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.R6.ReceiverParameterDescriptor.class);
                    o5 = ((api.R6.ReceiverParameterDescriptor) o5).c(o2);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 5; continue;
                case 7:
                    o1 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).l1();
                    o5 = ((api.R6.ClassifierDescriptorWithTypeParameters) o1).t();
                    o6 = ((api.U6.FunctionDescriptorImpl) o0).i();
                    o7 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).getReturnType();
                    o8 = api.R6.Modality.FINAL;
                    o0 = ((api.U6.TypeAliasConstructorDescriptor$J) o0).l1();
                    o10 = ((api.R6.MemberDescriptor) o0).getVisibility();
                    i1 = 0;
                    o1 = null;
                    o0 = o9;
                    o2 = o3;
                    o3 = o4;
                    o4 = o5;
                    o5 = o6;
                    o6 = o7;
                    o7 = o8;
                    o8 = o10;
                    ((api.U6.FunctionDescriptorImpl) o0).O0(o1, o2, o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.TypeAliasConstructorDescriptor$b) self).a();
        return o0;
    }
}
