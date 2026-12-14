package lowered.R8;

/** R8.o */
public final class o {
    public int t;
    /** LR8/a; */
    public Object u;

    /** <init>(ILR8/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.R8.b) self).$init(arg1, arg3);
                    ((api.R8.o) self).t = arg1;
                    ((api.R8.o) self).u = arg2;
                    arg3 = api.R8.a.SUSPEND;
                    if (arg2 == arg3) { block = 4; continue; }
                case 1:
                    iA2 = 1;
                    if (arg1 < iA2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Buffered channel capacity must be at least 1, but ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    oA1 = " was specified";
                    ((api.java.lang.StringBuilder) arg2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(oA1);
                    throw (Throwable) arg2;
                case 4:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    arg2 = "This implementation does not support suspension for senders, use ";
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = api.R8.b.class;
                    arg2 = api.kotlin.jvm.internal.H.b(arg2);
                    arg2 = ((api.kotlin.reflect.KClass) arg2).o();
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    arg2 = " instead";
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(oA1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** J0(LR8/o;Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object J0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 1;
                    arg3 = ((api.R8.o) arg1).M0(arg2, iA2);
                    i0 = (arg3 instanceof api.R8.h$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    api.R8.h.e(arg3);
                    arg3 = ((api.R8.b) arg1).i;
                    if (arg3 == null) { block = 4; continue; }
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    arg2 = api.U8.x.d(arg3, arg2, o1, i0, o1);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.R8.b) arg1).P();
                    api.e7.a.a(arg2, arg1);
                    throw (Throwable) arg2;
                case 4:
                    arg1 = ((api.R8.b) arg1).P();
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.e7.E.a;
                    return arg1;
            }
        }
    }

    /** K0(Ljava/lang/Object;Z)Ljava/lang/Object; */
    public static Object K0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.b) self).$parent$l(arg1);
                    i1 = api.R8.h.i(o0);
                    if (i1 != 0) { block = 9; continue; }
                case 1:
                    i1 = api.R8.h.h(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    if (arg2 == 0) { block = 8; continue; }
                case 4:
                    oA2 = ((api.R8.b) self).i;
                    if (oA2 == null) { block = 8; continue; }
                case 5:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.U8.x.d(oA2, arg1, o1, i0, o1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.R8.h.b;
                    oA2 = api.e7.E.a;
                    arg1 = ((api.R8.h$b) arg1).c(oA2);
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** L0(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o8 = null, o9 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o9 = api.R8.c.d;
                    o0 = api.R8.b.n();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(o8);
                    o0 = bridge.Runtime.cast(o0, api.R8.j.class);
                case 1:
                    o1 = api.R8.b.o();
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(o8);
                    l3 = 1152921504606846975L;
                    l10 = l1 & l3;
                    i12 = api.R8.b.p(o8, l1);
                    i13 = api.R8.c.b;
                    l1 = (long) i13;
                    l1 = l10 / l1;
                    l3 = (long) i13;
                    l3 = l10 % l3;
                    i14 = (int) l3;
                    l3 = ((api.U8.C) o0).j;
                    i3 = Long.compare(l3, l1);
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o1 = api.R8.b.e(o8, l1, o0);
                    if (o1 != null) { block = 5; continue; }
                case 3:
                    if (i12 == 0) { block = 1; continue; }
                case 4:
                    o0 = api.R8.h.b;
                    o1 = ((api.R8.b) self).P();
                    o0 = ((api.R8.h$b) o0).a(o1);
                    return o0;
                case 5:
                    o15 = o1;
                    block = 7; continue;
                case 6:
                    o15 = o0;
                case 7:
                    o0 = self;
                    o1 = o15;
                    i2 = i14;
                    o3 = arg1;
                    l4 = l10;
                    o6 = o9;
                    i7 = i12;
                    i0 = api.R8.b.w(o0, o1, i2, o3, l4, o6, i7);
                    if (i0 == 0) { block = 29; continue; }
                case 8:
                    i1 = 1;
                    if (i0 == i1) { block = 28; continue; }
                case 9:
                    i1 = 2;
                    if (i0 == i1) { block = 20; continue; }
                case 10:
                    i1 = 3;
                    if (i0 == i1) { block = 19; continue; }
                case 11:
                    i1 = 4;
                    if (i0 == i1) { block = 16; continue; }
                case 12:
                    i1 = 5;
                    if (i0 == i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    ((api.U8.e) o15).b();
                case 15:
                    o0 = o15;
                    block = 1; continue;
                case 16:
                    l0 = ((api.R8.b) self).O();
                    i0 = Long.compare(l10, l0);
                    if (i0 >= 0) { block = 18; continue; }
                case 17:
                    ((api.U8.e) o15).b();
                case 18:
                    o0 = api.R8.h.b;
                    o1 = ((api.R8.b) self).P();
                    o0 = ((api.R8.h$b) o0).a(o1);
                    return o0;
                case 19:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "unexpected";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 20:
                    if (i12 == 0) { block = 22; continue; }
                case 21:
                    ((api.U8.C) o15).p();
                    o0 = api.R8.h.b;
                    o1 = ((api.R8.b) self).P();
                    o0 = ((api.R8.h$b) o0).a(o1);
                    return o0;
                case 22:
                    i0 = (o9 instanceof api.P8.M0 ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o9 = bridge.Runtime.cast(o9, api.P8.M0.class);
                    block = 25; continue;
                case 24:
                    i9 = 0;
                    o9 = null;
                case 25:
                    if (o9 == null) { block = 27; continue; }
                case 26:
                    api.R8.b.t(o8, o9, o15, i14);
                case 27:
                    l0 = ((api.U8.C) o15).j;
                    l2 = (long) i13;
                    l0 = l0 * l2;
                    l2 = (long) i14;
                    l0 = l0 + l2;
                    ((api.R8.b) o8).F(l0);
                    o0 = api.R8.h.b;
                    o1 = api.e7.E.a;
                    o0 = ((api.R8.h$b) o0).c(o1);
                    return o0;
                case 28:
                    o0 = api.R8.h.b;
                    o1 = api.e7.E.a;
                    o0 = ((api.R8.h$b) o0).c(o1);
                    return o0;
                case 29:
                    ((api.U8.e) o15).b();
                    o0 = api.R8.h.b;
                    o1 = api.e7.E.a;
                    o0 = ((api.R8.h$b) o0).c(o1);
                    return o0;
            }
        }
    }

    /** M0(Ljava/lang/Object;Z)Ljava/lang/Object; */
    public static Object M0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.o) self).u;
                    o1 = api.R8.a.DROP_LATEST;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R8.o) self).K0(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.R8.o) self).L0(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.R8.o.J0(self, arg1, arg2);
        return arg1;
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R8.o) self).u;
                    o1 = api.R8.a.DROP_OLDEST;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** l(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.R8.o) self).M0(arg1, i0);
        return arg1;
    }
}
