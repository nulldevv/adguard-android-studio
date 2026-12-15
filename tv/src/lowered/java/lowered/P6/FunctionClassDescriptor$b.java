package lowered.P6;

/** FunctionClassDescriptor.kt (P6.b$b) */
public final class FunctionClassDescriptor$b {
    /** LP6/b; */
    public Object d;

    /** <init>(LP6/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.P6.FunctionClassDescriptor$b) self).d = arg1;
        arg1 = api.P6.FunctionClassDescriptor.M0(arg1);
        ((api.I7.AbstractClassTypeConstructor) self).$init(arg1);
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P6.FunctionClassDescriptor$b) self).d;
        o0 = api.P6.FunctionClassDescriptor.L0(o0);
        return o0;
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P6.FunctionClassDescriptor$b) self).d;
                    o0 = ((api.P6.FunctionClassDescriptor) o0).R0();
                    o1 = api.P6.FunctionTypeKind$a.e;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.P6.FunctionClassDescriptor.J0();
                    o0 = api.n6.q.e(o0);
                    block = 8; continue;
                case 2:
                    o2 = api.P6.FunctionTypeKind$b.e;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.P6.FunctionClassDescriptor.K0();
                    o2 = api.q7.ClassId.$allocate();
                    o3 = api.O6.StandardNames.y;
                    o4 = ((api.P6.FunctionClassDescriptor$b) self).d;
                    i4 = ((api.P6.FunctionClassDescriptor) o4).N0();
                    o1 = ((api.P6.FunctionTypeKind) o1).c(i4);
                    ((api.q7.ClassId) o2).$init(o3, o1);
                    o0 = new api.q7.ClassId[] {(api.q7.ClassId) o0, (api.q7.ClassId) o2};
                    o0 = api.n6.q.p(o0);
                    block = 8; continue;
                case 4:
                    o1 = api.P6.FunctionTypeKind$d.e;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.P6.FunctionClassDescriptor.J0();
                    o0 = api.n6.q.e(o0);
                    block = 8; continue;
                case 6:
                    o2 = api.P6.FunctionTypeKind$c.e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 == 0) { block = 17; continue; }
                case 7:
                    o0 = api.P6.FunctionClassDescriptor.K0();
                    o2 = api.q7.ClassId.$allocate();
                    o3 = api.O6.StandardNames.q;
                    o4 = ((api.P6.FunctionClassDescriptor$b) self).d;
                    i4 = ((api.P6.FunctionClassDescriptor) o4).N0();
                    o1 = ((api.P6.FunctionTypeKind) o1).c(i4);
                    ((api.q7.ClassId) o2).$init(o3, o1);
                    o0 = new api.q7.ClassId[] {(api.q7.ClassId) o0, (api.q7.ClassId) o2};
                    o0 = api.n6.q.p(o0);
                case 8:
                    o1 = ((api.P6.FunctionClassDescriptor$b) self).d;
                    o1 = api.P6.FunctionClassDescriptor.I0(o1);
                    o1 = ((api.R6.PackageFragmentDescriptor) o1).b();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 16; continue; }
                case 10:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.q7.ClassId.class);
                    o5 = api.R6.x.a(o1, o4);
                    if (o5 == null) { block = 15; continue; }
                case 11:
                    o4 = ((api.P6.FunctionClassDescriptor$b) self).getParameters();
                    o6 = ((api.R6.ClassifierDescriptor) o5).h();
                    o6 = ((api.I7.TypeConstructor) o6).getParameters();
                    i6 = ((api.java.util.List) o6).size();
                    o4 = api.n6.q.V0(o4, i6);
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.n6.q.x(o4, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.R6.TypeParameterDescriptor.class);
                    o8 = api.I7.TypeProjectionImpl.$allocate();
                    o7 = ((api.R6.ClassifierDescriptor) o7).r();
                    ((api.I7.TypeProjectionImpl) o8).$init(o7);
                    ((api.java.util.Collection) o6).add(o8);
                    block = 12; continue;
                case 14:
                    o4 = api.I7.TypeAttributes$d0.i;
                    o4 = ((api.I7.TypeAttributes$a) o4).i();
                    o4 = api.I7.KotlinTypeFactory$H.g(o4, o5, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 9; continue;
                case 15:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Built-in class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o4);
                    o2 = " not found";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 16:
                    o0 = api.n6.q.Z0(o2);
                    return o0;
                case 17:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.T7.a.b(o1, i0, o1);
                    throw (Throwable) o1;
            }
        }
    }

    /** l()LR6/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.R6.SupertypeLoopChecker$a.a;
        return o0;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P6.FunctionClassDescriptor$b) self).x();
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P6.FunctionClassDescriptor$b) self).x();
        o0 = ((api.P6.FunctionClassDescriptor) o0).$toString();
        return o0;
    }

    /** w()LR6/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P6.FunctionClassDescriptor$b) self).x();
        return o0;
    }

    /** x()LP6/b; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P6.FunctionClassDescriptor$b) self).d;
        return o0;
    }
}
