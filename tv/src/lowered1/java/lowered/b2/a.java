package lowered.b2;

/** b2.a */
public final class a {
    /** Ls1/h; */
    public Object a;
    /** LE0/a; */
    public Object b;
    /** Lp2/e; */
    public Object c;
    /** Lc4/h; */
    public Object d;
    /** Lp2/K; */
    public Object e;
    /** Ljava/util/ArrayList; */
    public Object f;

    /** <init>(Ls1/h;LE0/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.a) self).a = arg1;
        ((api.b2.a) self).b = arg2;
        ((api.b2.a) self).c = arg3;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.a) self).d = arg1;
        arg1 = "tv-about-license";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.a) self).e = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.b2.a) self).f = arg1;
        o5 = api.b2.a$a.$allocate();
        ((api.b2.a$a) o5).$init(self);
        arg2 = api.H0.j.class;
        o1 = api.kotlin.jvm.internal.G.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        o5 = api.b2.a$b.$allocate();
        ((api.b2.a$b) o5).$init(self);
        arg2 = api.E0.a$c.class;
        o1 = api.kotlin.jvm.internal.G.b(arg2);
        i2 = 1;
        i3 = 1;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(Lb2/a;)Ls1/h; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.a) arg1).a;
        return arg1;
    }

    /** b(Lb2/a;)LE0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.a) arg1).b;
        return arg1;
    }

    /** c(Lb2/a;LH0/i;)Lb2/a$c; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b2.a) arg1).g(arg2);
        return arg1;
    }

    /** d(Lb2/a;LE0/a$c;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.a) arg1).h(arg2);
        return;
    }

    /** e(Lb2/a;LH0/j;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.b2.a) arg1).i(arg2);
        return;
    }

    /** f()Lc4/h; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.a) self).d;
        return o0;
    }

    /** g(LH0/i;)Lb2/a$c; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b2.a$d.$allocate();
                    ((api.b2.a$d) o0).$init(self);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.b2.a$c$d.a;
                    block = 36; continue;
                case 4:
                    i1 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i1 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.b2.a$c$c$b.a;
                    block = 36; continue;
                case 10:
                    i1 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.b2.a$c$c$d.a;
                    block = 36; continue;
                case 14:
                    i1 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.b2.a$c$c$c.a;
                    block = 36; continue;
                case 18:
                    i1 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    if (i1 == 0) { block = 21; continue; }
                case 19:
                    o0 = api.b2.a$c$c$h.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$f.class);
                    o3 = ((api.H0.i$f) arg1).a();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = o0;
                    ((api.b2.a$c$c$h) o2).$init(o3, o4, o5, o6, o7);
                case 20:
                    arg1 = o0;
                    block = 36; continue;
                case 21:
                    i1 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.b2.a$c$c$h.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$s.class);
                    o3 = ((api.H0.i$s) arg1).a();
                    i1 = ((api.H0.i$s) arg1).b();
                    o4 = api.java.lang.Integer.valueOf(i1);
                    i1 = ((api.H0.i$s) arg1).e();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o6 = ((api.H0.i$s) arg1).d();
                    o7 = ((api.H0.i$s) arg1).c();
                    o2 = o0;
                    ((api.b2.a$c$c$h) o2).$init(o3, o4, o5, o6, o7);
                    block = 20; continue;
                case 23:
                    i1 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.b2.a$c$c$f.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$o.class);
                    o3 = ((api.H0.i$o) arg1).g();
                    o4 = ((api.H0.i$o) arg1).f();
                    o5 = ((api.H0.i$o) arg1).a();
                    i6 = ((api.H0.i$o) arg1).b();
                    i7 = ((api.H0.i$o) arg1).e();
                    o8 = ((api.H0.i$o) arg1).d();
                    o9 = ((api.H0.i$o) arg1).c();
                    o2 = ((api.b2.a) self).d;
                    o2 = ((api.androidx.lifecycle.LiveData) o2).getValue();
                    i10 = (o2 instanceof api.b2.a$c$c$h ? 1 : 0);
                    arg1 = ((api.H0.i$o) arg1).c();
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o11 = arg1;
                    o11 = bridge.Runtime.cast(o11, api.java.lang.String.class);
                    o2 = o1;
                    ((api.b2.a$c$c$f) o2).$init(o3, o4, o5, i6, i7, o8, o9, i10, o11);
                    arg1 = o1;
                    block = 36; continue;
                case 25:
                    i1 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$n.class);
                    o3 = ((api.H0.i$n) arg1).b();
                    i4 = ((api.H0.i$n) arg1).a();
                    i5 = ((api.H0.i$n) arg1).e();
                    o6 = ((api.H0.i$n) arg1).d();
                    o7 = ((api.H0.i$n) arg1).c();
                    o2 = ((api.H0.i$n) arg1).f();
                    o1 = ((api.b2.a) self).d;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    i8 = (o1 instanceof api.b2.a$c$c$h ? 1 : 0);
                    o1 = ((api.H0.i$n) arg1).f();
                    o9 = api.H0.i$m.Family;
                    if (o1 != o9) { block = 30; continue; }
                case 27:
                    o1 = ((api.H0.i$n) arg1).b();
                    o9 = api.H0.i$l$a.e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o9);
                    if (i1 == 0) { block = 30; continue; }
                case 28:
                    i1 = 1;
                case 29:
                    i9 = i1;
                    block = 31; continue;
                case 30:
                    i1 = 0;
                    o1 = null;
                    block = 29; continue;
                case 31:
                    arg1 = ((api.H0.i$n) arg1).c();
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o10 = arg1;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    arg1 = api.b2.a$c$c$e.$allocate();
                    o1 = arg1;
                    ((api.b2.a$c$c$e) o1).$init(o2, o3, i4, i5, o6, o7, i8, i9, o10);
                    block = 36; continue;
                case 32:
                    i1 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o0 = api.b2.a$c$c$a.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$e.class);
                    arg1 = ((api.H0.i$e) arg1).a();
                    ((api.b2.a$c$c$a) o0).$init(arg1);
                    block = 20; continue;
                case 34:
                    i1 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (i1 == 0) { block = 37; continue; }
                case 35:
                    arg1 = bridge.Runtime.cast(arg1, api.H0.i$p.class);
                    i3 = ((api.H0.i$p) arg1).a();
                    i4 = ((api.H0.i$p) arg1).d();
                    o5 = ((api.H0.i$p) arg1).c();
                    o6 = ((api.H0.i$p) arg1).b();
                    o2 = ((api.H0.i$p) arg1).g();
                    o7 = ((api.H0.i$p) arg1).e();
                    o8 = ((api.H0.i$p) arg1).f();
                    o1 = ((api.b2.a) self).d;
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    i9 = (o1 instanceof api.b2.a$c$c$h ? 1 : 0);
                    arg1 = ((api.H0.i$p) arg1).b();
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o10 = arg1;
                    o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                    arg1 = api.b2.a$c$c$g.$allocate();
                    o1 = arg1;
                    ((api.b2.a$c$c$g) o1).$init(o2, i3, i4, o5, o6, o7, o8, i9, o10);
                case 36:
                    return arg1;
                case 37:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(LE0/a$c;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.a) self).c;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = api.kotlin.jvm.internal.G.b(arg1);
        ((api.p2.e) o0).e(arg1);
        arg1 = ((api.b2.a) self).d;
        o0 = api.b2.a$c$a.a;
        ((api.androidx.lifecycle.MutableLiveData) arg1).setValue(o0);
        return;
    }

    /** i(LH0/j;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.a) self).e;
        o1 = api.b2.a$e.$allocate();
        ((api.b2.a$e) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.a) self).d;
        o1 = api.b2.a$c$b.a;
        ((api.androidx.lifecycle.MutableLiveData) o0).setValue(o1);
        o0 = ((api.b2.a) self).e;
        o1 = api.b2.a$f.$allocate();
        ((api.b2.a$f) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.a) self).e;
        o1 = api.b2.a$g.$allocate();
        ((api.b2.a$g) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.a) self).c;
        o1 = ((api.b2.a) self).f;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
