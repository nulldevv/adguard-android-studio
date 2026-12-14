package lowered.b2;

/** b2.e */
public final class e {
    /** Lh/d; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Lp2/e; */
    public Object c;
    /** Lc4/h; */
    public Object d;
    /** Ly4/b; */
    public Object e;
    /** Lp2/K; */
    public Object f;
    /** Ljava/util/ArrayList; */
    public Object g;

    /** <init>(Lh/d;Lcom/adguard/android/management/filtering/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.e) self).a = arg1;
        ((api.b2.e) self).b = arg2;
        ((api.b2.e) self).c = arg3;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.e) self).d = arg1;
        arg1 = api.y4.b.$allocate();
        iA2 = 0;
        arg2 = null;
        i0 = 1;
        ((api.y4.b) arg1).$init(arg2, i0, arg2);
        ((api.b2.e) self).e = arg1;
        arg1 = "tv-apps-management-vm";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.e) self).f = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.b2.e) self).g = arg1;
        o5 = api.b2.e$a.$allocate();
        ((api.b2.e$a) o5).$init(self);
        arg2 = api.l1.f$b.class;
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

    /** a(Lb2/e;)Ly4/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.e) arg1).e;
        return arg1;
    }

    /** b(Lb2/e;)Lcom/adguard/android/management/filtering/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.e) arg1).b;
        return arg1;
    }

    /** c(Lb2/e;Ll1/f$b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.b2.e) arg1).h(arg2);
        return;
    }

    /** d(Lb2/e;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.b2.e) arg1).j();
        return;
    }

    /** e()Lb2/e$d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.e) self).a;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h.d$d.class);
                    i3 = ((api.h.d$d) o3).c();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o1).get(o3);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.Map) o1).put(o3, o4);
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.m6.n.$allocate();
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.m6.n) o0).$init(o2, o3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i4 = ((api.java.util.List) o2).size();
                    i5 = 1;
                    if (i4 <= i5) { block = 9; continue; }
                case 8:
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.m6.n) o0).c();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    ((api.java.util.Map) o4).put(o3, o2);
                    block = 6; continue;
                case 9:
                    i3 = ((api.java.util.List) o2).size();
                    if (i3 != i5) { block = 6; continue; }
                case 10:
                    o3 = ((api.m6.n) o0).d();
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    o2 = api.n6.q.m0(o2);
                    ((api.java.util.ArrayList) o3).add(o2);
                    block = 6; continue;
                case 11:
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.util.HashMap.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o5 = api.b2.e$b.$allocate();
                    i6 = ((api.b2.e) self).g(i4);
                    ((api.b2.e$b) o5).$init(i4, o3, i6);
                    ((api.java.util.Collection) o2).add(o5);
                    block = 12; continue;
                case 14:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.d$d.class);
                    o4 = api.b2.e$c.$allocate();
                    i5 = ((api.h.d$d) o3).c();
                    i5 = ((api.b2.e) self).g(i5);
                    ((api.b2.e$c) o4).$init(o3, i5);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 15; continue;
                case 17:
                    o0 = api.b2.e$d.$allocate();
                    ((api.b2.e$d) o0).$init(o2, o1);
                    return o0;
            }
        }
    }

    /** f()Lc4/h; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.e) self).d;
        return o0;
    }

    /** g(I)Z */
    public static int g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.e) self).b;
                    o0 = ((api.com.adguard.android.management.filtering.a) o0).h1();
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.D.a.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.D.a) oA1).j();
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Ll1/f$b;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.b2.e) self).f;
        o0 = api.b2.e$e.$allocate();
        ((api.b2.e$e) o0).$init(self);
        ((api.p2.O) arg1).a(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.e) self).f;
        o1 = api.b2.e$f.$allocate();
        ((api.b2.e$f) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.e) self).e;
        o1 = ((api.b2.e) self).e();
        ((api.y4.b) o0).d(o1);
        o0 = ((api.b2.e) self).d;
        o1 = ((api.b2.e) self).e;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** k(IZ)V */
    public static void k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.e) self).f;
        o1 = api.b2.e$g.$allocate();
        ((api.b2.e$g) o1).$init(self, arg1, arg2);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.e) self).c;
        o1 = ((api.b2.e) self).g;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
