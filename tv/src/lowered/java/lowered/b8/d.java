package lowered.b8;

/** b8.d */
public abstract class d {
    /** Lr6/g; */
    public Object e;
    public int i;
    /** LZ7/a; */
    public Object j;

    /** e(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public abstract Object e(Object arg1, Object arg2);

    /** f(Lr6/g;ILZ7/a;)Lb8/d; */
    public abstract Object f(Object arg1, int arg2, Object arg3);

    /** <init>(Lr6/g;ILZ7/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.b8.d) self).e = arg1;
        ((api.b8.d) self).i = arg2;
        ((api.b8.d) self).j = arg3;
        return;
    }

    /** d(Lb8/d;La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b8.d$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.b8.d$a) o0).$init(arg2, arg1, o1);
                    arg1 = api.X7.H.b(o0, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.m6.E.a;
                    return arg1;
            }
        }
    }

    /** b(Lr6/g;ILZ7/a;)La8/e; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b8.d) self).e;
                    arg1 = ((api.r6.g) arg1).plus(o0);
                    o0 = api.Z7.a.SUSPEND;
                    if (arg3 == o0) { block = 2; continue; }
                case 1:
                    block = 14; continue;
                case 2:
                    iA3 = ((api.b8.d) self).i;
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
                    arg3 = ((api.b8.d) self).j;
                case 14:
                    o0 = ((api.b8.d) self).e;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    i0 = ((api.b8.d) self).i;
                    if (arg2 != i0) { block = 18; continue; }
                case 16:
                    o0 = ((api.b8.d) self).j;
                    if (arg3 != o0) { block = 18; continue; }
                case 17:
                    return self;
                case 18:
                    arg1 = ((api.b8.d) self).f(arg1, arg2, arg3);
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

    /** collect(La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.b8.d.d(self, arg1, arg2);
        return arg1;
    }

    /** g()Lkotlin/jvm/functions/Function2; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b8.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b8.d$b) o0).$init(self, o1);
        return o0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b8.d) self).i;
                    i1 = -3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = -2;
                case 2:
                    return i0;
            }
        }
    }

    /** i(LX7/G;)LZ7/t; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        o1 = ((api.b8.d) self).e;
        i2 = ((api.b8.d) self).h();
        o3 = ((api.b8.d) self).j;
        o4 = api.X7.I.ATOMIC;
        o6 = ((api.b8.d) self).g();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        o0 = arg1;
        arg1 = api.Z7.p.c(o0, o1, i2, o3, o4, o5, o6, i7, o8);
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
                    o1 = ((api.b8.d) self).c();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).add(o1);
                case 2:
                    o1 = ((api.b8.d) self).e;
                    o2 = api.r6.h.e;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "context=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.b8.d) self).e;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 4:
                    i1 = ((api.b8.d) self).i;
                    i2 = -3;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "capacity=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.b8.d) self).i;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 6:
                    o1 = ((api.b8.d) self).j;
                    o2 = api.Z7.a.SUSPEND;
                    if (o1 == o2) { block = 8; continue; }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "onBufferOverflow=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.b8.d) self).j;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ArrayList) o0).add(o1);
                case 8:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o1 = api.X7.K.a(self);
                    ((api.java.lang.StringBuilder) o9).append(o1);
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o9).append$2(i1);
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
                    o0 = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.java.lang.StringBuilder) o9).append(o0);
                    i0 = 93;
                    ((api.java.lang.StringBuilder) o9).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o9).$toString();
                    return o0;
            }
        }
    }
}
