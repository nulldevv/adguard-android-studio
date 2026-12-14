package lowered.b2;

/** b2.s */
public final class s {
    /** Ls1/h; */
    public Object a;
    /** LE0/a; */
    public Object b;
    /** Lp2/M; */
    public Object c;
    /** Lc4/h; */
    public Object d;
    /** Lp2/G; */
    public Object e;
    /** Lp2/K; */
    public Object f;

    /** <init>(Ls1/h;LE0/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.s) self).a = arg1;
        ((api.b2.s) self).b = arg2;
        ((api.b2.s) self).c = arg3;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.s) self).d = arg1;
        arg1 = "tv-dialog-renew-vm";
        arg1 = ((api.p2.M) arg3).b(arg1);
        ((api.b2.s) self).f = arg1;
        return;
    }

    /** a(Lb2/s;)Lp2/G; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.s) arg1).e;
        return arg1;
    }

    /** b(Lb2/s;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.s) arg1).b;
        return arg1;
    }

    /** c(Lb2/s;)Lp2/K; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.s) arg1).f;
        return arg1;
    }

    /** d(Lb2/s;LH0/i;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.s) arg1).i(arg2);
        return;
    }

    /** e(Lb2/s;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.s) arg1).j();
        return;
    }

    /** f(Lb2/s;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.b2.s) arg1).l();
        return;
    }

    /** i(LH0/i;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 21; continue;
                case 2:
                    i0 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    i0 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    i0 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    i0 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 21; continue;
                case 10:
                    i0 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    i0 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 21; continue;
                case 14:
                    i0 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    i0 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    i0 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i0 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.b2.s) self).j();
                    block = 28; continue;
                case 22:
                    i0 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i0 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.b2.s) self).d;
                    o0 = api.b2.s$a$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    block = 28; continue;
                case 26:
                    iA1 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.b2.s) self).d;
                    o0 = api.b2.s$a$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                case 28:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.s) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    o0 = ((api.b2.s) self).c;
                    o0 = ((api.p2.M) o0).getBackground();
                    o1 = api.b2.s$d.$allocate();
                    ((api.b2.s$d) o1).$init(self);
                    l2 = 10000L;
                    o0 = ((api.p2.O) o0).d(l2, o1);
                    ((api.b2.s) self).e = o0;
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.s) self).d;
                    o1 = api.b2.s$a$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    o0 = ((api.b2.s) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    o0 = ((api.b2.s) self).f;
                    o1 = api.b2.s$b.$allocate();
                    ((api.b2.s$b) o1).$init(self);
                    ((api.p2.O) o0).a(o1);
                    return;
            }
        }
    }

    /** h()Lc4/h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.s) self).d;
        return o0;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.b2.s) self).b;
        i1 = 0;
        o1 = null;
        i2 = 3;
        o0 = api.E0.a$b.a(o0, o1, o1, i2, o1);
        o0 = api.g.e.a(o0);
        o1 = ((api.b2.s) self).a;
        o0 = ((api.s1.h) o1).D(o0);
        o1 = ((api.b2.s) self).d;
        o2 = api.b2.s$a$c.$allocate();
        ((api.b2.s$a$c) o2).$init(o0);
        ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.s) self).f;
        o1 = api.b2.s$c.$allocate();
        ((api.b2.s$c) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        ((api.b2.s) self).l();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
                    o0 = ((api.b2.s) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    return;
            }
        }
    }
}
