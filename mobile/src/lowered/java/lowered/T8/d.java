package lowered.T8;

/** T8.d */
public abstract class d {
    /** Lj7/g; */
    public Object e;
    public int i;
    /** LR8/a; */
    public Object j;

    /** e(LR8/r;Lj7/d;)Ljava/lang/Object; */
    public abstract Object e(Object arg1, Object arg2);

    /** f(Lj7/g;ILR8/a;)LT8/d; */
    public abstract Object f(Object arg1, int arg2, Object arg3);

    /** <init>(Lj7/g;ILR8/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T8.d) self).e = arg1;
        ((api.T8.d) self).i = arg2;
        ((api.T8.d) self).j = arg3;
        return;
    }

    /** d(LT8/d;LS8/f;Lj7/d;)Ljava/lang/Object; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T8.d$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.T8.d$a) o0).$init(arg2, arg1, o1);
                    arg1 = api.P8.H.b(o0, arg3);
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.e7.E.a;
                    return arg1;
            }
        }
    }

    /** b(Lj7/g;ILR8/a;)LS8/e; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T8.d) self).e;
                    arg1 = ((api.j7.g) arg1).plus(o0);
                    o0 = api.R8.a.SUSPEND;
                    if (arg3 == o0) { block = 2; continue; }
                case 1:
                    block = 14; continue;
                case 2:
                    iA3 = ((api.T8.d) self).i;
                    i0 = -3;
                    if (iA3 != i0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    arg2 = iA3;
                    block = 13; continue;
                case 6:
                    i0 = -2;
                    if (iA3 != i0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    if (arg2 != i0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    arg2 = arg2 + iA3;
                    if (arg2 < 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg2 = 0x7fffffff;
                case 13:
                    arg3 = ((api.T8.d) self).j;
                case 14:
                    o0 = ((api.T8.d) self).e;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    i0 = ((api.T8.d) self).i;
                    if (arg2 != i0) { block = 18; continue; }
                case 16:
                    o0 = ((api.T8.d) self).j;
                    if (arg3 != o0) { block = 18; continue; }
                case 17:
                    return self;
                case 18:
                    arg1 = ((api.T8.d) self).f(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** collect(LS8/f;Lj7/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.T8.d.d(self, arg1, arg2);
        return arg1;
    }

    /** g()Lkotlin/jvm/functions/Function2; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.T8.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.T8.d$b) o0).$init(self, o1);
        return o0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T8.d) self).i;
                    i1 = -3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = -2;
                case 2:
                    return i0;
            }
        }
    }

    /** i(LP8/G;)LR8/t; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        o1 = ((api.T8.d) self).e;
        i2 = ((api.T8.d) self).h();
        o3 = ((api.T8.d) self).j;
        o4 = api.P8.I.ATOMIC;
        o6 = ((api.T8.d) self).g();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        o0 = arg1;
        arg1 = api.R8.p.c(o0, o1, i2, o3, o4, o5, o6, i7, o8);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 4;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.T8.d) self).c();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).add(o1);
                case 2:
                    o1 = ((api.T8.d) self).e;
                    o2 = api.j7.h.e;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "context=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.T8.d) self).e;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    i1 = ((api.T8.d) self).i;
                    i2 = -3;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "capacity=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.T8.d) self).i;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 6:
                    o1 = ((api.T8.d) self).j;
                    o2 = api.R8.a.SUSPEND;
                    if (o1 == o2) { block = 8; continue; }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "onBufferOverflow=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.T8.d) self).j;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 8:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o1 = api.P8.K.a(self);
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o9).append$3(i1);
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = ", ";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    i0 = 93;
                    ((api.java.lang.StringBuilder) o9).append$3(i0);
                    o0 = ((api.java.lang.StringBuilder) o9).$toString();
                    return o0;
            }
        }
    }
}
