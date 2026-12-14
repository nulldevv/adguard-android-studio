package lowered.b2;

/** b2.o */
public final class o {
    /** Lw/b; */
    public Object a;
    /** LK2/d; */
    public Object b;
    /** Lp2/e; */
    public Object c;
    /** Lc4/h; */
    public Object d;
    /** Ly4/b; */
    public Object e;
    /** Lp2/K; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** LL2/b; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Lw/b;LK2/d;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.o) self).a = arg1;
        ((api.b2.o) self).b = arg2;
        ((api.b2.o) self).c = arg3;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.o) self).d = arg1;
        arg1 = api.y4.b.$allocate();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        ((api.y4.b) arg1).$init(arg2, i0, arg2);
        ((api.b2.o) self).e = arg1;
        arg1 = "dns-servers-view-model";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.o) self).f = arg1;
        iA1 = 10001;
        arg1 = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        arg2 = api.java.lang.Integer.valueOf(iA2);
        iA4 = 10028;
        arg4 = api.java.lang.Integer.valueOf(iA4);
        arg1 = new api.java.lang.Integer[] {(api.java.lang.Integer) arg1, (api.java.lang.Integer) arg2, (api.java.lang.Integer) arg4};
        arg1 = api.n6.q.p(arg1);
        ((api.b2.o) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.b2.o) self).i = arg1;
        o5 = api.b2.o$a.$allocate();
        ((api.b2.o$a) o5).$init(self);
        arg2 = api.b2.h$b.class;
        o1 = api.kotlin.jvm.internal.G.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(Lb2/o;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.o) arg1).c;
        return arg1;
    }

    /** b(Lb2/o;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.o) arg1).a;
        return arg1;
    }

    /** c(Lb2/o;)LK2/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.o) arg1).b;
        return arg1;
    }

    /** d(Lb2/o;Lb2/h$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.o) arg1).i(arg2);
        return;
    }

    /** e(Lb2/o;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.o) arg1).k();
        return;
    }

    /** f(Lb2/o;LL2/b;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.b2.o) arg1).h = arg2;
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.o) self).a;
                    o0 = ((api.w.b) o0).p0();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.L2.a.class);
                    o4 = ((api.L2.a) o4).f();
                    i4 = ((api.java.util.Collection) o4).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.b2.o) self).a;
                    o9 = ((api.w.b) o0).g1();
                    o0 = ((api.b2.o) self).e;
                    o5 = api.b2.o$b.$allocate();
                    i2 = 0;
                    o2 = null;
                    if (o9 != null) { block = 6; continue; }
                case 5:
                    i4 = i3;
                    block = 7; continue;
                case 6:
                    i4 = i2;
                case 7:
                    ((api.b2.o$b) o5).$init(i4);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 11; continue; }
                case 9:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.L2.a.class);
                    o10 = ((api.b2.o) self).g;
                    i8 = ((api.L2.a) o8).c();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    i8 = ((api.java.util.List) o10).contains(o8);
                    if (i8 == 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o4).add(o7);
                    block = 8; continue;
                case 11:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i8 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o6).$init(i8);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 13:
                    o8 = ((api.java.util.Iterator) o4).next();
                    o8 = bridge.Runtime.cast(o8, api.L2.a.class);
                    o10 = api.b2.o$e.$allocate();
                    i11 = ((api.b2.o) self).g(o8, o9);
                    ((api.b2.o$e) o10).$init(o8, i11);
                    ((api.java.util.Collection) o6).add(o10);
                    block = 12; continue;
                case 14:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i8 = ((api.java.util.Iterator) o1).hasNext();
                    if (i8 == 0) { block = 18; continue; }
                case 16:
                    o8 = ((api.java.util.Iterator) o1).next();
                    o10 = o8;
                    o10 = bridge.Runtime.cast(o10, api.L2.a.class);
                    o11 = ((api.b2.o) self).g;
                    i10 = ((api.L2.a) o10).c();
                    o10 = api.java.lang.Integer.valueOf(i10);
                    i10 = ((api.java.util.List) o11).contains(o10);
                    i10 = i10 ^ i3;
                    if (i10 == 0) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o4).add(o8);
                    block = 15; continue;
                case 18:
                    o1 = api.java.util.ArrayList.$allocate();
                    i8 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o1).$init(i8);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 19:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 21; continue; }
                case 20:
                    o8 = ((api.java.util.Iterator) o4).next();
                    o8 = bridge.Runtime.cast(o8, api.L2.a.class);
                    o10 = api.b2.o$e.$allocate();
                    i11 = ((api.b2.o) self).g(o8, o9);
                    ((api.b2.o$e) o10).$init(o8, i11);
                    ((api.java.util.Collection) o1).add(o10);
                    block = 19; continue;
                case 21:
                    o4 = ((api.b2.o) self).a;
                    o4 = ((api.w.b) o4).L();
                    o8 = api.java.util.ArrayList.$allocate();
                    i7 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o8).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 22:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 28; continue; }
                case 23:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.L2.b.class);
                    o10 = api.b2.o$d.$allocate();
                    if (o9 == null) { block = 26; continue; }
                case 24:
                    i11 = ((api.L2.b) o7).a();
                    i12 = ((api.L2.b) o9).a();
                    if (i11 != i12) { block = 26; continue; }
                case 25:
                    i11 = i3;
                    block = 27; continue;
                case 26:
                    i11 = i2;
                case 27:
                    ((api.b2.o$d) o10).$init(o7, i11);
                    ((api.java.util.Collection) o8).add(o10);
                    block = 22; continue;
                case 28:
                    o10 = ((api.b2.o) self).h;
                    o2 = api.b2.o$c.$allocate();
                    o4 = o2;
                    o7 = o1;
                    ((api.b2.o$c) o4).$init(o5, o6, o7, o8, o9, o10);
                    ((api.y4.b) o0).d(o2);
                    i0 = 0;
                    o0 = null;
                    ((api.b2.o) self).h = o0;
                    o0 = ((api.b2.o) self).d;
                    o1 = ((api.b2.o) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** g(LL2/a;LL2/b;)Z */
    public static int g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.L2.a) arg1).f();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.L2.e.class);
                    if (arg2 == null) { block = 4; continue; }
                case 6:
                    i0 = ((api.L2.b) o0).a();
                    i2 = ((api.L2.b) arg2).a();
                    if (i0 != i2) { block = 4; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** h()Lc4/h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.o) self).d;
        return o0;
    }

    /** i(Lb2/h$b;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.o) self).f;
        o1 = api.b2.o$f.$allocate();
        ((api.b2.o$f) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.o) self).f;
        o1 = api.b2.o$g.$allocate();
        ((api.b2.o$g) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** l(LL2/a;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.o) self).f;
        o1 = api.b2.o$h.$allocate();
        ((api.b2.o$h) o1).$init(arg1, self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** m(LL2/b;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.o) self).f;
        o1 = api.b2.o$i.$allocate();
        ((api.b2.o$i) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.o) self).f;
        o1 = api.b2.o$j.$allocate();
        ((api.b2.o$j) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.o) self).c;
        o1 = ((api.b2.o) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
