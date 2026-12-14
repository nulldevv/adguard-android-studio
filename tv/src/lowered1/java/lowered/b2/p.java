package lowered.b2;

/** b2.p */
public final class p {
    /** Ls1/h; */
    public Object a;
    /** LE0/a; */
    public Object b;
    /** LU0/a; */
    public Object c;
    /** Lp2/M; */
    public Object d;
    /** Lc4/h; */
    public Object e;
    /** Lp2/K; */
    public Object f;
    /** Lp2/G; */
    public Object g;

    /** <init>(Ls1/h;LE0/a;LU0/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.p) self).a = arg1;
        ((api.b2.p) self).b = arg2;
        ((api.b2.p) self).c = arg3;
        ((api.b2.p) self).d = arg4;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.p) self).e = arg1;
        arg1 = "tv-dialog-purchase-vm";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.p) self).f = arg1;
        arg2 = api.b2.p$a.$allocate();
        ((api.b2.p$a) arg2).$init(self);
        ((api.p2.O) arg1).a(arg2);
        return;
    }

    /** a(Lb2/p;)Lp2/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.p) arg1).g;
        return arg1;
    }

    /** b(Lb2/p;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.p) arg1).b;
        return arg1;
    }

    /** c(Lb2/p;)Lp2/K; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.p) arg1).f;
        return arg1;
    }

    /** d(Lb2/p;LH0/i;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.p) arg1).h(arg2);
        return;
    }

    /** e(Lb2/p;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.p) arg1).i();
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.p) self).e;
                    o1 = api.b2.p$b$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.b2.p) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    o0 = ((api.b2.p) self).f;
                    o1 = api.b2.p$c.$allocate();
                    ((api.b2.p$c) o1).$init(self);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** g()Lc4/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.p) self).e;
        return o0;
    }

    /** h(LH0/i;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 19; continue;
                case 2:
                    i0 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 19; continue;
                case 4:
                    i0 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i0 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    i0 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 19; continue;
                case 10:
                    i0 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i0 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = ((api.b2.p) self).a;
                    arg1 = api.g.e.a(arg1);
                    o1 = ((api.b2.p) self).c;
                    o1 = ((api.U0.a) o1).A0();
                    o2 = ((api.b2.p) self).c;
                    i2 = ((api.U0.a) o2).v0();
                    arg1 = ((api.s1.h) o0).t(arg1, o1, i2);
                    o0 = ((api.b2.p) self).e;
                    o1 = api.b2.p$b$c.$allocate();
                    ((api.b2.p$b$c) o1).$init(arg1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    block = 28; continue;
                case 20:
                    i0 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    i0 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i0 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.b2.p) self).b;
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    api.E0.a$b.a(arg1, o1, o1, i0, o1);
                    arg1 = ((api.b2.p) self).e;
                    o0 = api.b2.p$b$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    block = 28; continue;
                case 26:
                    iA1 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.b2.p) self).e;
                    o0 = api.b2.p$b$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                case 28:
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.p) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    o0 = ((api.b2.p) self).d;
                    o0 = ((api.p2.M) o0).getBackground();
                    o1 = api.b2.p$d.$allocate();
                    ((api.b2.p$d) o1).$init(self);
                    l2 = 10000L;
                    o0 = ((api.p2.O) o0).d(l2, o1);
                    ((api.b2.p) self).g = o0;
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    o0 = ((api.b2.p) self).g;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    return;
            }
        }
    }
}
