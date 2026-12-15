package lowered.w7;

/** IntegerLiteralTypeConstructor.kt (w7.n) */
public final class IntegerLiteralTypeConstructor {
    /** Lw7/n$a; */
    public static Object f;
    public long a;
    /** LR6/H; */
    public Object b;
    /** Ljava/util/Set; */
    public Object c;
    /** LI7/O; */
    public Object d;
    /** Lm6/g; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w7.IntegerLiteralTypeConstructor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w7.IntegerLiteralTypeConstructor$a) o0).$init(o1);
        api.w7.IntegerLiteralTypeConstructor.f = o0;
        return;
    }

    /** <init>(JLR6/H;Ljava/util/Set;)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.I7.TypeAttributes$d0.i;
        o0 = ((api.I7.TypeAttributes$a) o0).i();
        i1 = 0;
        o1 = null;
        o0 = api.I7.KotlinTypeFactory$H.e(o0, self, i1);
        ((api.w7.IntegerLiteralTypeConstructor) self).d = o0;
        o0 = api.w7.IntegerLiteralTypeConstructor$b.$allocate();
        ((api.w7.IntegerLiteralTypeConstructor$b) o0).$init(self);
        o0 = api.m6.h.a(o0);
        ((api.w7.IntegerLiteralTypeConstructor) self).e = o0;
        ((api.w7.IntegerLiteralTypeConstructor) self).a = arg1;
        ((api.w7.IntegerLiteralTypeConstructor) self).b = arg2;
        ((api.w7.IntegerLiteralTypeConstructor) self).c = arg3;
        return;
    }

    /** <init>(JLR6/H;Ljava/util/Set;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, long arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.w7.IntegerLiteralTypeConstructor) self).$init(arg1, arg2, arg3);
        return;
    }

    /** c(Lw7/n;)LR6/H; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.w7.IntegerLiteralTypeConstructor) arg1).b;
        return arg1;
    }

    /** d(Lw7/n;)LI7/O; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.w7.IntegerLiteralTypeConstructor) arg1).d;
        return arg1;
    }

    /** e(Lw7/n;)J */
    public static long e(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.w7.IntegerLiteralTypeConstructor) arg1).a;
        return l0;
    }

    /** f(Lw7/n;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.w7.IntegerLiteralTypeConstructor) arg1).i();
        return iA0;
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerLiteralTypeConstructor) self).e;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerLiteralTypeConstructor) self).c;
        return o0;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w7.IntegerLiteralTypeConstructor) self).b;
                    o0 = api.w7.PrimitiveTypeUtil.a(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$G.class);
                    o3 = ((api.w7.IntegerLiteralTypeConstructor) self).c;
                    i1 = ((api.java.util.Set) o3).contains(o1);
                    i1 = i1 ^ i2;
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    return i2;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 91;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = ((api.w7.IntegerLiteralTypeConstructor) self).c;
        o8 = api.w7.IntegerLiteralTypeConstructor$c.e;
        i9 = 30;
        i10 = 0;
        o10 = null;
        o3 = ",";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** n()LO6/h; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerLiteralTypeConstructor) self).b;
        o0 = ((api.R6.ModuleDescriptor) o0).n();
        return o0;
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.IntegerLiteralTypeConstructor) self).h();
        return o0;
    }

    /** p(LJ7/g;)LI7/h0; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return self;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "IntegerLiteralType";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.w7.IntegerLiteralTypeConstructor) self).j();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
