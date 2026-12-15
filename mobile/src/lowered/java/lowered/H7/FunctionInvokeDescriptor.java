package lowered.H7;

/** FunctionInvokeDescriptor.kt (H7.e) */
public final class FunctionInvokeDescriptor {
    /** LH7/e$a; */
    public static Object L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H7.FunctionInvokeDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H7.FunctionInvokeDescriptor$a) o0).$init(o1);
        api.H7.FunctionInvokeDescriptor.L = o0;
        return;
    }

    /** <init>(LJ7/m;LH7/e;LJ7/b$a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA1 = 0;
        o0 = api.K7.Annotations$g.a;
        o4 = ((api.K7.Annotations$a$g$a) o0).b();
        o5 = api.H8.OperatorNameConventions.i;
        o7 = api.J7.SourceElement.a;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o6 = arg3;
        ((api.M7.SimpleFunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
        iA1 = 1;
        ((api.M7.FunctionDescriptorImpl) self).c1(iA1);
        ((api.M7.FunctionDescriptorImpl) self).e1(arg4);
        iA1 = 0;
        arg1 = null;
        ((api.M7.FunctionDescriptorImpl) self).V0(iA1);
        return;
    }

    /** <init>(LJ7/m;LH7/e;LJ7/b$a;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.H7.FunctionInvokeDescriptor) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        arg4 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "kind";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg4 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg4);
        arg4 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, arg4);
        arg4 = api.H7.FunctionInvokeDescriptor.$allocate();
        arg2 = bridge.Runtime.cast(arg2, api.H7.FunctionInvokeDescriptor.class);
        iA5 = ((api.M7.FunctionDescriptorImpl) self).isSuspend();
        ((api.H7.FunctionInvokeDescriptor) arg4).$init(arg1, arg2, arg3, iA5);
        return arg4;
    }

    /** J0(LM7/p$c;)LJ7/y; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.M7.FunctionDescriptorImpl) self).$parent$J0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.H7.FunctionInvokeDescriptor.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.M7.FunctionDescriptorImpl) arg1).i();
                    o1 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ValueParameterDescriptor.class);
                    o2 = ((api.J7.ValueDescriptor) o2).getType();
                    o3 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = api.G7.g.d(o2);
                    if (o2 == null) { block = 6; continue; }
                case 8:
                    o0 = ((api.M7.FunctionDescriptorImpl) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ValueParameterDescriptor.class);
                    o2 = ((api.J7.ValueDescriptor) o2).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = api.G7.g.d(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 9; continue;
                case 11:
                    arg1 = ((api.H7.FunctionInvokeDescriptor) arg1).m1(o1);
                case 12:
                    return arg1;
            }
        }
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** m1(Ljava/util/List;)LJ7/y; */
    public static Object m1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).i();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.java.util.List) arg1).size();
                    i0 = i0 - i1;
                    i1 = 1;
                    o2 = "getValueParameters(...)";
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o3 = ((api.M7.FunctionDescriptorImpl) self).i();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o3 = api.f7.q.h1(arg1, o3);
                    i4 = (o3 instanceof api.java.util.Collection ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.i8.Name.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.J7.ValueParameterDescriptor.class);
                    o4 = ((api.J7.Named) o4).getName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o5, o4);
                    if (i4 != 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    return self;
                case 9:
                    o3 = ((api.M7.FunctionDescriptorImpl) self).i();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.J7.ValueParameterDescriptor.class);
                    o5 = ((api.J7.Named) o4).getName();
                    o6 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    i6 = ((api.J7.ValueParameterDescriptor) o4).f();
                    i7 = i6 - i0;
                    if (i7 < 0) { block = 14; continue; }
                case 12:
                    o7 = ((api.java.util.List) arg1).get(i7);
                    o7 = bridge.Runtime.cast(o7, api.i8.Name.class);
                    if (o7 == null) { block = 14; continue; }
                case 13:
                    o5 = o7;
                case 14:
                    o4 = ((api.J7.ValueParameterDescriptor) o4).B0(self, o5, i6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 10; continue;
                case 15:
                    o0 = api.A8.TypeSubstitutor.b;
                    o0 = ((api.M7.FunctionDescriptorImpl) self).P0(o0);
                    i3 = ((api.java.util.Collection) arg1).isEmpty();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i1 = i4;
                    block = 20; continue;
                case 17:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 18:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 19:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.i8.Name.class);
                    if (o3 != null) { block = 18; continue; }
                case 20:
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) o0).G(i1);
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).U(o2);
                    o0 = ((api.M7.SimpleFunctionDescriptorImpl) self).j1();
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).N(o0);
                    o0 = "setOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.M7.FunctionDescriptorImpl) self).$parent$J0(arg1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }
}
