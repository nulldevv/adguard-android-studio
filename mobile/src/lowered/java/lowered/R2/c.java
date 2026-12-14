package lowered.R2;

/** R2.c */
public final class c {
    /** Lq2/e; */
    public Object c;
    /** Lq2/d; */
    public Object d;
    /** Lg5/l; */
    public Object e;
    /** LC5/b; */
    public Object f;
    /** Ljava/util/LinkedHashMap; */
    public Object g;
    /** Ljava/util/List; */
    public Object h;
    public String i;

    /** <init>(Lq2/e;Lq2/d;Lo2/I0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "textResolver";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "overlay";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "registry";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "store";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o6 = api.R2.c$a.$allocate();
        ((api.R2.c$a) o6).$init(arg3, arg6);
        o5 = "settings-search-view-model";
        o1 = self;
        o2 = arg5;
        o3 = arg4;
        o4 = arg6;
        o7 = arg7;
        ((api.I2.p) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.R2.c) self).c = arg1;
        ((api.R2.c) self).d = arg2;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.R2.c) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.R2.c) self).f = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.R2.c) self).g = arg1;
        arg1 = "";
        ((api.R2.c) self).i = arg1;
        return;
    }

    /** g(LR2/c;Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R2.c) arg1).l(arg2);
        return arg1;
    }

    /** h(LR2/c;)LC5/b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.R2.c) arg1).f;
        return arg1;
    }

    /** i(LR2/c;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.R2.c) arg1).i;
        return arg1;
    }

    /** j(LR2/c;)Ljava/util/LinkedHashMap; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.R2.c) arg1).g;
        return arg1;
    }

    /** k(LR2/c;Ljava/lang/String;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.R2.c) arg1).i = arg2;
        return;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.o2.n) arg1).b();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.o2.k.class);
                    o3 = ((api.o2.k) o3).a();
                    o3 = ((api.o2.y0) o3).e();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    i0 = ((api.o2.n) arg1).c();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.R2.c) self).g;
                    ((api.java.util.LinkedHashMap) o1).clear();
                case 5:
                    arg1 = ((api.o2.n) arg1).a();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.o2.A0.class);
                    o3 = ((api.java.util.Map) o2).get(o1);
                    o3 = bridge.Runtime.cast(o3, api.o2.k.class);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    o3 = ((api.R2.c) self).o(o3);
                    if (o3 == null) { block = 6; continue; }
                case 10:
                    o4 = ((api.R2.c) self).g;
                    ((api.java.util.Map) o4).put(o1, o3);
                    block = 6; continue;
                case 11:
                    arg1 = ((api.R2.c) self).g;
                    arg1 = ((api.java.util.LinkedHashMap) arg1).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    arg1 = api.f7.q.Z0(arg1);
                    o1 = ((api.R2.c) self).h;
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    if (o1 == null) { block = 15; continue; }
                case 13:
                    i0 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    ((api.R2.c) self).h = arg1;
                    o0 = ((api.R2.c) self).f;
                    o1 = api.R2.c$b.$allocate();
                    arg1 = ((api.R2.c) self).l(arg1);
                    ((api.R2.c$b) o1).$init(arg1);
                    ((api.C5.b) o0).e(o1);
                    arg1 = ((api.R2.c) self).e;
                    o0 = ((api.R2.c) self).f;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** l(Ljava/util/List;)Ljava/util/List; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R2.c) self).i;
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.q2.c.class);
                    o3 = ((api.R2.c) self).i;
                    i2 = ((api.q2.c) o2).d(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    arg1 = o0;
                case 7:
                    arg1 = ((api.R2.c) self).p(arg1);
                    return arg1;
            }
        }
    }

    /** m()Lg5/l; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R2.c) self).e;
        return o0;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.p) self).d();
        o0 = ((api.o2.m) o0).s();
        o1 = api.R2.c$d.$allocate();
        ((api.R2.c$d) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Lo2/k;)Lq2/c; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.e(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 22; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.k.class);
                    o2 = ((api.o2.k) arg1).a();
                    i2 = ((api.o2.y0) o2).h();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.o2.k) arg1).a();
                    o1 = ((api.R2.c) self).c;
                    o2 = ((api.o2.y0) o0).j();
                    o1 = ((api.q2.e) o1).a(o2);
                    o2 = ((api.o2.y0) o0).i();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.R2.c) self).c;
                    o2 = ((api.q2.e) o3).a(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = api.f7.q.m();
                case 7:
                    o1 = api.f7.q.H0(o1, o2);
                    o2 = ((api.R2.c) self).d;
                    o2 = ((api.q2.d) o2).a();
                    o3 = ((api.o2.y0) o0).e();
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.f7.q.m();
                case 9:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.F0.class);
                    o5 = ((api.R2.c) self).c;
                    o4 = ((api.q2.e) o5).a(o4);
                    api.f7.q.C(o3, o4);
                    block = 10; continue;
                case 12:
                    o1 = api.f7.q.H0(o1, o3);
                    o2 = ((api.R2.c) self).c;
                    o3 = ((api.o2.y0) o0).b();
                    o3 = ((api.o2.v0) o3).d();
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.o2.v0$a) o3).b();
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    o3 = ((api.o2.y0) o0).b();
                    o3 = ((api.o2.v0) o3).e();
                case 15:
                    o2 = ((api.q2.e) o2).a(o3);
                    o2 = api.f7.q.n0(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = "";
                case 17:
                    o0 = ((api.o2.y0) o0).b();
                    o0 = ((api.o2.v0) o0).d();
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = ((api.o2.v0$a) o0).a();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o3 = ((api.R2.c) self).c;
                    o0 = ((api.q2.e) o3).a(o0);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 21; continue;
                case 20:
                    i0 = 0;
                    o0 = null;
                case 21:
                    o1 = api.f7.q.c0(o1);
                    o3 = api.q2.c.$allocate();
                    ((api.q2.c) o3).$init(arg1, o2, o0, o1);
                    return o3;
                case 22:
                    arg1 = api.f7.q.n0(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.q2.c.class);
                    return arg1;
            }
        }
    }

    /** p(Ljava/util/List;)Ljava/util/List; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q2.c.class);
                    o2 = ((api.q2.c) o1).c();
                    o2 = ((api.o2.k) o2).a();
                    o2 = ((api.o2.y0) o2).b();
                    o3 = api.f7.q.y0(o0);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    o5 = api.f7.q.n0(o3);
                    o5 = bridge.Runtime.cast(o5, api.q2.c.class);
                    if (o5 == null) { block = 7; continue; }
                case 4:
                    o5 = ((api.q2.c) o5).c();
                    if (o5 == null) { block = 7; continue; }
                case 5:
                    o5 = ((api.o2.k) o5).a();
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    o5 = ((api.o2.y0) o5).b();
                    block = 8; continue;
                case 7:
                    o5 = o4;
                case 8:
                    if (o3 == null) { block = 19; continue; }
                case 9:
                    if (o5 == null) { block = 11; continue; }
                case 10:
                    o6 = ((api.o2.v0) o5).d();
                    block = 12; continue;
                case 11:
                    o6 = o4;
                case 12:
                    o7 = ((api.o2.v0) o2).d();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o7);
                    if (i6 == 0) { block = 19; continue; }
                case 13:
                    o6 = ((api.o2.v0) o2).d();
                    if (o6 != null) { block = 18; continue; }
                case 14:
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    o4 = ((api.o2.v0) o5).b();
                case 16:
                    o2 = ((api.o2.v0) o2).b();
                    i2 = api.kotlin.jvm.internal.p.b(o4, o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    ((api.java.util.ArrayList) o3).add(o1);
                    block = 1; continue;
                case 19:
                    o1 = new api.q2.c[] {(api.q2.c) o1};
                    o1 = api.f7.q.h(o1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 20:
                    arg1 = api.R2.c$e.$allocate();
                    ((api.R2.c$e) arg1).$init();
                    arg1 = api.f7.q.S0(o0, arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 26; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    o2 = api.f7.q.l0(o1);
                    o2 = bridge.Runtime.cast(o2, api.q2.c.class);
                    o3 = ((api.q2.c) o2).c();
                    o3 = ((api.o2.k) o3).a();
                    o3 = ((api.o2.y0) o3).b();
                    o4 = api.R2.c$c$a.$allocate();
                    o3 = ((api.o2.v0) o3).b();
                    o5 = ((api.q2.c) o2).b();
                    o2 = ((api.q2.c) o2).a();
                    ((api.R2.c$c$a) o4).$init(o3, o5, o2);
                    o2 = api.f7.q.e(o4);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.q2.c.class);
                    o5 = api.R2.c$c$b.$allocate();
                    ((api.R2.c$c$b) o5).$init(o4);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 23; continue;
                case 25:
                    o1 = api.f7.q.H0(o2, o3);
                    api.f7.q.C(o0, o1);
                    block = 21; continue;
                case 26:
                    return o0;
            }
        }
    }
}
