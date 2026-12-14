package lowered.s2;

/** s2.p$a */
public final class p$a {
    /** Ls2/o; */
    public Object a;
    /** LJ3/k; */
    public Object b;
    /** LJ3/k; */
    public Object c;
    /** LJ3/k; */
    public Object d;
    public boolean e;
    public boolean f;
    /** Ls2/p; */
    public Object g;

    /** <init>(Ls2/p;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.s2.p$a) self).g = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(IILjava/lang/String;)V */
    public static void a(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pageKey";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.s2.p$a) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.s2.p$a) self).d(arg1, arg2);
                    oA1 = api.s2.u.a;
                    oA1 = ((api.s2.u) oA1).a(arg3);
                    ((api.s2.p$a) self).d = oA1;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA2 = ((api.s2.p$a) self).g;
                    oA2 = api.s2.p.a(oA2);
                    arg3 = api.J3.h.$allocate();
                    o0 = ((api.J3.k) oA1).getTitle();
                    o1 = ((api.s2.p$a) self).c;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.s2.p$a) self).b;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.J3.k) o1).getTitle();
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    ((api.J3.h) arg3).$init(o0, o1);
                    ((api.J3.t) oA2).b(arg3);
                    ((api.s2.p$a) self).c = oA1;
                    return;
            }
        }
    }

    /** b(Ld5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reason";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.s2.p$a) self).f;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.d5.b.CloseButton;
                    if (arg1 != o0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.s2.p$a) self).d;
                    o0 = api.z.e.CrossPromoStoryModal;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.s2.p$a) self).g;
                    arg1 = api.s2.p.a(arg1);
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.CloseCrossPromoStoryClick;
                    o2 = ((api.z.d) o2).getTitle();
                    o0 = ((api.z.e) o0).getTitle();
                    ((api.J3.b) o1).$init(o2, o0);
                    ((api.J3.t) arg1).c(o1);
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    ((api.s2.p$a) self).e = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.s2.p$a) self).a = arg1;
                    ((api.s2.p$a) self).b = arg1;
                    ((api.s2.p$a) self).c = arg1;
                    ((api.s2.p$a) self).d = arg1;
                    return;
            }
        }
    }

    /** c(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onReady";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = ((api.s2.p$a) self).e;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    ((api.s2.p$a) self).f = i1;
                case 2:
                    try {
                        arg1 = api.e5.e.$allocate();
                        o0 = api.f7.q.m();
                        ((api.e5.e) arg1).$init(o0, i2);
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.s2.p$a) self).f = i2;
                    return;
                case 4:
                    arg1 = caughtError;
                    ((api.s2.p$a) self).f = i2;
                    throw (Throwable) arg1;
                case 5:
                    ((api.s2.p$a) self).e = i1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o1 = "arg_strategies";
                    o1 = ((api.android.os.Bundle) arg1).getSerializable(o1);
                    block = 8; continue;
                case 7:
                    o1 = o0;
                case 8:
                    i3 = (o1 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    block = 11; continue;
                case 10:
                    o1 = o0;
                case 11:
                    o1 = api.x3.g.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    if (o1 == null) { block = 32; continue; }
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 32; continue;
                case 14:
                    o3 = api.x3.c.f(arg1);
                    ((api.s2.p$a) self).b = o3;
                    ((api.s2.p$a) self).c = o0;
                    ((api.s2.p$a) self).d = o0;
                    o3 = "arg_stories_args";
                    o3 = ((api.android.os.Bundle) arg1).getSerializable(o3);
                    i4 = (o3 instanceof api.java.util.HashMap ? 1 : 0);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.java.util.HashMap.class);
                    block = 17; continue;
                case 16:
                    o3 = o0;
                case 17:
                    o4 = "arg_current_strategy";
                    arg1 = ((api.android.os.Bundle) arg1).getSerializable(o4);
                    i4 = (arg1 instanceof api.s2.n ? 1 : 0);
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.s2.n.class);
                case 19:
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    iA1 = ((api.java.util.ArrayList) o1).indexOf(o0);
                    i2 = api.z7.l.c(iA1, i2);
                case 22:
                    arg1 = ((api.s2.p$a) self).g;
                    arg1 = api.s2.p.b(arg1);
                    arg1 = ((api.s2.m) arg1).a(o1);
                    o0 = ((api.s2.p$a) self).g;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.f7.q.x(arg1, i5);
                    ((api.java.util.ArrayList) o4).$init(i6);
                    o6 = ((api.java.lang.Iterable) arg1).iterator();
                case 23:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 28; continue; }
                case 24:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.f7.q.x(o7, i5);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 25:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 27; continue; }
                case 26:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.s2.q.class);
                    o10 = api.e5.b.$allocate();
                    o11 = api.s2.s.a(o9);
                    o11 = ((api.java.lang.Class) o11).getName();
                    o12 = "getName(...)";
                    api.kotlin.jvm.internal.p.f(o11, o12);
                    o9 = api.s2.p.d(o0, o9, o3);
                    ((api.e5.b) o10).$init(o11, o9);
                    ((api.java.util.Collection) o8).add(o10);
                    block = 25; continue;
                case 27:
                    o7 = api.e5.a.$allocate();
                    ((api.e5.a) o7).$init(o8);
                    ((api.java.util.Collection) o4).add(o7);
                    block = 23; continue;
                case 28:
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(arg1, i5);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 29:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 31; continue; }
                case 30:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 29; continue;
                case 31:
                    arg1 = api.s2.o.$allocate();
                    ((api.s2.o) arg1).$init(o1, o0);
                    ((api.s2.p$a) self).a = arg1;
                    arg1 = api.e5.e.$allocate();
                    ((api.e5.e) arg1).$init(o4, i2);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    return;
                case 32:
                    arg1 = api.e5.e.$allocate();
                    o0 = api.f7.q.m();
                    ((api.e5.e) arg1).$init(o0, i2);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    return;
            }
        }
    }

    /** d(II)V */
    public static void d(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s2.p$a) self).a;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    oA1 = ((api.s2.o) o0).a(arg1, arg2);
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA2 = ((api.s2.p$a) self).g;
                    oA2 = api.s2.p.c(oA2);
                    ((api.I.a) oA2).a(oA1);
                case 4:
                    return;
            }
        }
    }
}
