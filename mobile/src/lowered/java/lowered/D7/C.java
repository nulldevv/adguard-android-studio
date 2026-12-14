package lowered.D7;

/** D7.C */
public final class C {
    /** [LA7/k; */
    public static Object[] l;
    /** LA8/G; */
    public Object e;
    /** LD7/H$a; */
    public Object i;
    /** LD7/H$a; */
    public Object j;
    /** LD7/H$a; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.D7.C.class;
        o2 = api.kotlin.jvm.internal.H.b(o1);
        o3 = "classifier";
        o4 = "getClassifier()Lkotlin/reflect/KClassifier;";
        ((api.kotlin.jvm.internal.B) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        o2 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o3 = "arguments";
        o4 = "getArguments()Ljava/util/List;";
        ((api.kotlin.jvm.internal.B) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.H.h(o2);
        i2 = 2;
        o2 = new api.A7.k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.D7.C.l = o2;
        return;
    }

    /** <init>(LA8/G;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.D7.C) self).e = arg1;
                    iA1 = (arg2 instanceof api.D7.H$a ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.D7.H$a.class);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o0 = api.D7.H.c(arg2);
                    block = 7; continue;
                case 6:
                    o0 = arg1;
                case 7:
                    ((api.D7.C) self).i = o0;
                    arg1 = api.D7.C$b.$allocate();
                    ((api.D7.C$b) arg1).$init(self);
                    arg1 = api.D7.H.c(arg1);
                    ((api.D7.C) self).j = arg1;
                    arg1 = api.D7.C$a.$allocate();
                    ((api.D7.C$a) arg1).$init(self, arg2);
                    arg1 = api.D7.H.c(arg1);
                    ((api.D7.C) self).k = arg1;
                    return;
            }
        }
    }

    /** <init>(LA8/G;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.D7.C) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** b(LD7/C;LA8/G;)LA7/d; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.C) arg1).k(arg2);
        return arg1;
    }

    /** e()LA7/d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.C) self).j;
        o1 = api.D7.C.l;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.A7.d.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D7.C ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.D7.C) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.D7.C.class);
                    o1 = ((api.D7.C) arg1).e;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.D7.C) self).e();
                    o1 = ((api.D7.C) arg1).e();
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.D7.C) self).getArguments();
                    arg1 = ((api.D7.C) arg1).getArguments();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** getArguments()Ljava/util/List; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.C) self).k;
        o1 = api.D7.C.l;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.C) self).e;
                    i0 = ((api.A8.G) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.D7.C) self).e();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.D7.C) self).getArguments();
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** k(LA8/G;)LA7/d; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.G) arg1).J0();
                    o0 = ((api.A8.h0) o0).r();
                    i1 = (o0 instanceof api.J7.e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 17; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.e.class);
                    o0 = api.D7.N.s(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    i1 = ((api.java.lang.Class) o0).isArray();
                    if (i1 == 0) { block = 11; continue; }
                case 4:
                    arg1 = ((api.A8.G) arg1).H0();
                    arg1 = api.f7.q.O0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.l0.class);
                    if (arg1 == null) { block = 10; continue; }
                case 5:
                    arg1 = ((api.A8.l0) arg1).getType();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg1 = ((api.D7.C) self).k(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = api.D7.k.$allocate();
                    arg1 = api.C7.b.a(arg1);
                    arg1 = api.s7.a.b(arg1);
                    arg1 = api.D7.N.f(arg1);
                    ((api.D7.k) o0).$init(arg1);
                    return o0;
                case 9:
                    arg1 = api.D7.F.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot determine classifier for array element type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.F) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.D7.k.$allocate();
                    ((api.D7.k) arg1).$init(o0);
                    return arg1;
                case 11:
                    iA1 = api.A8.t0.l(arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 12:
                    arg1 = api.D7.k.$allocate();
                    o1 = api.P7.d.d(o0);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o0 = o1;
                case 15:
                    ((api.D7.k) arg1).$init(o0);
                    return arg1;
                case 16:
                    arg1 = api.D7.k.$allocate();
                    ((api.D7.k) arg1).$init(o0);
                    return arg1;
                case 17:
                    iA1 = (o0 instanceof api.J7.g0 ? 1 : 0);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.D7.D.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.J7.g0.class);
                    ((api.D7.D) arg1).$init(o2, o0);
                    return arg1;
                case 19:
                    iA1 = (o0 instanceof api.J7.f0 ? 1 : 0);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    return o2;
                case 21:
                    arg1 = api.e7.m.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "An operation is not implemented: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "Type alias classifiers are not yet supported";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.e7.m) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.C) self).e;
        i0 = ((api.A8.G) o0).K0();
        return i0;
    }

    /** n()LA8/G; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.C) self).e;
        return o0;
    }

    /** q()Ljava/lang/reflect/Type; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.C) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.D7.H$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.D7.J.a;
        o1 = ((api.D7.C) self).e;
        o0 = ((api.D7.J) o0).h(o1);
        return o0;
    }
}
