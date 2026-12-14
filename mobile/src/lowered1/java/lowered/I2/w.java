package lowered.I2;

/** I2.w */
public final class w {
    /** LK0/a; */
    public Object c;
    /** LC/d; */
    public Object d;
    /** LF5/f; */
    public Object e;
    /** Lm3/e; */
    public Object f;
    /** Lg5/l; */
    public Object g;
    /** LC5/b; */
    public Object h;
    /** Ljava/util/ArrayList; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;

    /** <init>(LK0/a;LC/d;LF5/f;Lo2/r;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o7 = self;
        o8 = arg1;
        o9 = arg2;
        o10 = arg3;
        o11 = arg5;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "catalog";
        o5 = arg4;
        api.kotlin.jvm.internal.p.g(o5, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(o11, o0);
        o0 = "eventsManager";
        o1 = arg6;
        api.kotlin.jvm.internal.p.g(o1, o0);
        o0 = "store";
        o3 = arg7;
        api.kotlin.jvm.internal.p.g(o3, o0);
        o0 = "threading";
        o6 = arg8;
        api.kotlin.jvm.internal.p.g(o6, o0);
        o4 = "extensions-view-model";
        o0 = self;
        o2 = arg5;
        ((api.I2.p) o0).$init$2(o1, o2, o3, o4, o5, o6);
        ((api.I2.w) o7).c = o8;
        ((api.I2.w) o7).d = o9;
        ((api.I2.w) o7).e = o10;
        ((api.I2.w) o7).f = o11;
        o0 = api.g5.l.$allocate();
        ((api.g5.l) o0).$init();
        ((api.I2.w) o7).g = o0;
        o0 = api.C5.b.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.C5.b) o0).$init(o1, i2, o1);
        ((api.I2.w) o7).h = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.I2.w) o7).i = o0;
        o1 = api.I2.w$a.$allocate();
        ((api.I2.w$a) o1).$init(self);
        o2 = api.C.d$b.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        i3 = 0;
        o3 = null;
        i4 = 1;
        i5 = 1;
        arg1 = arg5;
        arg2 = o2;
        iA3 = i3;
        iA4 = i4;
        iA5 = i5;
        arg6 = o1;
        o1 = ((api.m3.e) arg1).b(arg2, iA3, iA4, iA5, arg6);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** g(LI2/w;)Lm3/e; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.w) arg1).f;
        return arg1;
    }

    /** h(LI2/w;)LC/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.w) arg1).d;
        return arg1;
    }

    /** i(LI2/w;LC/d$b;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.w) arg1).o(arg2);
        return;
    }

    /** j(LI2/w;Ljava/lang/Boolean;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.I2.w) arg1).j = arg2;
        return;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.I2.w) self).d;
                    o2 = ((api.C.d) o0).U8();
                    o0 = ((api.I2.w) self).d;
                    o0 = ((api.C.d) o0).I7();
                    o8 = ((api.I2.w) self).h;
                    o1 = ((api.I2.w) self).d;
                    i3 = ((api.C.d) o1).V0();
                    o1 = ((api.I2.w) self).c;
                    i4 = 0;
                    o4 = null;
                    i5 = 3;
                    o1 = api.K0.a$b.a(o1, o4, o4, i5, o4);
                    i4 = api.M0.a.a(o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o5 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.C.a.class);
                    o7 = ((api.C.a) o6).d();
                    o9 = ((api.I2.w) self).e;
                    o7 = ((api.C.c) o7).g(o9);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    o6 = ((api.C.a) o6).d();
                    o7 = ((api.C.c) o6).j();
                case 4:
                    if (o7 == null) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 1; continue;
                case 6:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.C.a.class);
                    o7 = ((api.C.a) o6).d();
                    o9 = ((api.I2.w) self).e;
                    o7 = ((api.C.c) o7).g(o9);
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    o6 = ((api.C.a) o6).d();
                    o7 = ((api.C.c) o6).j();
                case 10:
                    if (o7 == null) { block = 7; continue; }
                case 11:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 7; continue;
                case 12:
                    o0 = api.f7.q.d1(o5);
                    o5 = api.f7.q.D0(o1, o0);
                    o0 = ((api.I2.w) self).j;
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 14:
                    i6 = i0;
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 16:
                    o7 = ((api.o2.n) arg1).b();
                    arg1 = api.I2.w$b.$allocate();
                    o1 = arg1;
                    ((api.I2.w$b) o1).$init(o2, i3, i4, o5, i6, o7);
                    ((api.C5.b) o8).e(arg1);
                    arg1 = ((api.I2.w) self).g;
                    o0 = ((api.I2.w) self).h;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** k(LC/a;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$c.$allocate();
        ((api.I2.w$c) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(Ljava/lang/String;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$d.$allocate();
        ((api.I2.w$d) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA1;
    }

    /** m()Lg5/l; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.w) self).g;
        return o0;
    }

    /** n()Lm3/L; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.p) self).d();
        o0 = ((api.o2.m) o0).s();
        return o0;
    }

    /** o(LC/d$b;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$e.$allocate();
        ((api.I2.w$e) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.I2.w) self).f;
        o1 = ((api.I2.w) self).i;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.e$a.c(o0, o1, i4, i2, o3);
        ((api.I2.p) self).$parent$onCleared();
        return;
    }

    /** p(LC/a;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$f.$allocate();
        ((api.I2.w$f) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$g.$allocate();
        ((api.I2.w$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** r(LC/a;)I */
    public static int r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$h.$allocate();
        ((api.I2.w$h) o1).$init(self, arg1);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$i.$allocate();
        ((api.I2.w$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** t(LC/a;I)V */
    public static void t(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$j.$allocate();
        ((api.I2.w$j) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        ((api.m3.s) arg1).c();
        return;
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.w) self).n();
        o1 = api.I2.w$k.$allocate();
        ((api.I2.w$k) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
