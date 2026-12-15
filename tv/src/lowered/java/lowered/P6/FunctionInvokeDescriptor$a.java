package lowered.P6;

/** FunctionInvokeDescriptor.kt (P6.e$a) */
public final class FunctionInvokeDescriptor$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.P6.FunctionInvokeDescriptor$a) self).$init();
        return;
    }

    /** a(LP6/b;Z)LP6/e; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionClass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.P6.FunctionClassDescriptor) arg1).t();
                    o10 = api.P6.FunctionInvokeDescriptor.$allocate();
                    o4 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = o10;
                    o2 = arg1;
                    i5 = arg2;
                    ((api.P6.FunctionInvokeDescriptor) o1).$init(o2, o3, o4, i5, o6);
                    o3 = ((api.U6.AbstractClassDescriptor) arg1).F0();
                    o4 = api.n6.q.m();
                    o5 = api.n6.q.m();
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    oA2 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) oA2).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.R6.TypeParameterDescriptor.class);
                    o2 = ((api.R6.TypeParameterDescriptor) o2).m();
                    o6 = api.I7.Variance.IN_VARIANCE;
                    if (o2 != o6) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) arg1).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.n6.q.g1(arg1);
                    o6 = api.java.util.ArrayList.$allocate();
                    arg2 = 10;
                    arg2 = api.n6.q.x(arg1, arg2);
                    ((api.java.util.ArrayList) o6).$init(arg2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    arg2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    oA2 = ((api.java.util.Iterator) arg1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.n6.IndexedValue.class);
                    o1 = api.P6.FunctionInvokeDescriptor.L;
                    i2 = ((api.n6.IndexedValue) oA2).c();
                    oA2 = ((api.n6.IndexedValue) oA2).d();
                    oA2 = bridge.Runtime.cast(oA2, api.R6.TypeParameterDescriptor.class);
                    oA2 = ((api.P6.FunctionInvokeDescriptor$a) o1).b(o10, i2, oA2);
                    ((api.java.util.Collection) o6).add(oA2);
                    block = 5; continue;
                case 7:
                    arg1 = api.n6.q.x0(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeParameterDescriptor.class);
                    o7 = ((api.R6.ClassifierDescriptor) arg1).r();
                    o8 = api.R6.Modality.ABSTRACT;
                    o9 = api.R6.DescriptorVisibilities.e;
                    i2 = 0;
                    o2 = null;
                    o1 = o10;
                    ((api.U6.SimpleFunctionDescriptorImpl) o1).k1(o2, o3, o4, o5, o6, o7, o8, o9);
                    iA1 = 1;
                    ((api.U6.FunctionDescriptorImpl) o10).W0(iA1);
                    return o10;
            }
        }
    }

    /** b(LP6/e;ILR6/g0;)LR6/k0; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.Named) arg3).getName();
                    o0 = ((api.q7.Name) o0).e();
                    o1 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = "T";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = "instance";
                    block = 5; continue;
                case 2:
                    o1 = "E";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = "receiver";
                    block = 5; continue;
                case 4:
                    o1 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toLowerCase(o1);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 5:
                    o13 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o1 = api.S6.Annotations$g.b;
                    o5 = ((api.S6.Annotations$a$g$a) o1).b();
                    o6 = api.q7.Name.j(o0);
                    o0 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o0);
                    o7 = ((api.R6.ClassifierDescriptor) arg3).r();
                    o0 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o0);
                    o12 = api.R6.SourceElement.a;
                    o0 = "NO_SOURCE";
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o0);
                    i3 = 0;
                    o3 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = o13;
                    o2 = arg1;
                    i4 = arg2;
                    ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    return o13;
            }
        }
    }
}
