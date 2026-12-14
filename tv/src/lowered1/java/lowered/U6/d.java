package lowered.U6;

/** U6.d */
public abstract class d {
    /** [LI6/k; */
    public static Object[] q;
    /** LH7/n; */
    public Object l;
    /** LR6/u; */
    public Object m;
    /** LH7/i; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    /** LU6/d$d; */
    public Object p;

    /** J0()Ljava/util/List; */
    public abstract Object J0();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.U6.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o2 = "constructors";
        o3 = "getConstructors()Ljava/util/Collection;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.G.h(o0);
        i1 = 1;
        o1 = new api.I6.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.U6.d.q = o1;
        return;
    }

    /** <init>(LH7/n;LR6/m;LS6/g;Lq7/f;LR6/b0;LR6/u;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "containingDeclaration";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "annotations";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "sourceElement";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "visibilityImpl";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.U6.k) self).$init(arg2, arg3, arg4, arg5);
        ((api.U6.d) self).l = arg1;
        ((api.U6.d) self).m = arg6;
        arg2 = api.U6.d$b.$allocate();
        ((api.U6.d$b) arg2).$init(self);
        arg1 = ((api.H7.n) arg1).a(arg2);
        ((api.U6.d) self).n = arg1;
        arg1 = api.U6.d$d.$allocate();
        ((api.U6.d$d) arg1).$init(self);
        ((api.U6.d) self).p = arg1;
        return;
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** G0()LI7/O; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.f0) self).p();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.R6.e) o0).B0();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.B7.h$b.b;
                case 3:
                    o1 = api.U6.d$a.$allocate();
                    ((api.U6.d$a) o1).$init(self);
                    o0 = api.I7.t0.v(self, o0, o1);
                    o1 = "makeUnsubstitutedType(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
            }
        }
    }

    /** H0()LR6/f0; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.k) self).$parent$y0();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor";
        api.kotlin.jvm.internal.p.d(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.f0.class);
        return o0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I0()Ljava/util/Collection; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.f0) self).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o0 = ((api.R6.e) o0).g();
                    o1 = "getConstructors(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.d.class);
                    o3 = api.U6.J.P;
                    o4 = ((api.U6.d) self).l;
                    api.kotlin.jvm.internal.p.c(o2);
                    o2 = ((api.U6.J$a) o3).b(o4, self, o2);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.R6.f0) self).d0();
        o1 = api.U6.d$c.$allocate();
        ((api.U6.d$c) o1).$init(self);
        i0 = api.I7.t0.c(o0, o1);
        return i0;
    }

    /** K0(Ljava/util/List;)V */
    public static void K0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "declaredTypeParameters";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.U6.d) self).o = arg1;
        return;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.R6.o) arg1).h(self, arg2);
        return arg1;
    }

    /** a()LR6/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).H0();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).H0();
        return o0;
    }

    /** e0()LH7/n; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).l;
        return o0;
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).m;
        return o0;
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).p;
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.d) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "declaredTypeParametersImpl";
                    api.kotlin.jvm.internal.p.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "typealias ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U6.j) self).getName();
        o1 = ((api.q7.f) o1).e();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.d) self).H0();
        return o0;
    }
}
