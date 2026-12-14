package lowered.I2;

/** I2.X */
public final class X {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object b;
    /** Lg5/l; */
    public Object c;
    /** Lm3/L; */
    public Object d;
    /** LC5/b; */
    public Object e;

    /** <init>(Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.M5.a) self).$init(arg2);
        ((api.I2.X) self).b = arg1;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.X) self).c = arg1;
        arg1 = "regional-lists-view-model";
        arg1 = ((api.m3.N) arg3).b(arg1);
        ((api.I2.X) self).d = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.X) self).e = arg1;
        return;
    }

    /** c(LI2/X;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.X) arg1).b;
        return arg1;
    }

    /** d(LI2/X;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.X) arg1).h();
        return arg1;
    }

    /** e(LI2/X;Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.I2.X) arg1).j(arg2);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.X) self).d;
        o1 = api.I2.X$c.$allocate();
        ((api.I2.X$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** g()Lg5/l; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.X) self).c;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.values();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 13; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.I2.X) self).b;
                    o4 = ((api.com.adguard.android.management.filtering.a) o5).X5(o4);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.p1.d.class);
                    o8 = ((api.p1.d) o7).a();
                    i8 = ((api.p1.a) o8).j();
                    if (i8 == 0) { block = 3; continue; }
                case 5:
                    o7 = ((api.p1.d) o7).a();
                    o7 = ((api.p1.a) o7).l();
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 6:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 9; continue; }
                case 7:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.p1.c.class);
                    i9 = ((api.p1.c) o9).c();
                    if (i9 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i8 = 0;
                    o8 = null;
                case 10:
                    if (o8 == null) { block = 3; continue; }
                case 11:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 3; continue;
                case 12:
                    api.f7.q.C(o1, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    return o1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.X) self).d;
        o1 = api.I2.X$d.$allocate();
        ((api.I2.X$d) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.X) self).h();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.d.class);
                    o3 = ((api.p1.d) o2).a();
                    o3 = ((api.p1.a) o3).f();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.c.class);
                    o5 = ((api.p1.c) o5).b();
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 5:
                    o3 = ((api.java.util.Map) o1).get(o4);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o1).put(o4, o3);
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o3).add(o2);
                    block = 1; continue;
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 18; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o5 = api.C5.b.$allocate();
                    i6 = 0;
                    o6 = null;
                    ((api.C5.b) o5).$init(o6, i4, o6);
                    o6 = ((api.java.util.Map$Entry) o2).getKey();
                    o6 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = ((api.java.util.Map$Entry) o2).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    i8 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.java.util.Collection.class);
                    i8 = ((api.java.util.Collection) o8).isEmpty();
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 14:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 17; continue; }
                case 15:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.p1.d.class);
                    o8 = ((api.p1.d) o8).c();
                    i8 = ((api.p1.b) o8).a();
                    if (i8 == 0) { block = 14; continue; }
                case 16:
                    i3 = i4;
                case 17:
                    o2 = api.java.lang.Boolean.valueOf(i3);
                    o3 = api.C5.a.$allocate();
                    ((api.C5.a) o3).$init(o2);
                    o2 = api.I2.X$b.$allocate();
                    ((api.I2.X$b) o2).$init(o6, o7, o3);
                    ((api.C5.b) o5).e(o2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 18:
                    arg1 = api.I2.X$e.$allocate();
                    ((api.I2.X$e) arg1).$init();
                    o1 = api.I2.X$f.$allocate();
                    ((api.I2.X$f) o1).$init(arg1);
                    arg1 = api.f7.q.S0(o0, o1);
                    o0 = ((api.I2.X) self).b;
                    i0 = ((api.com.adguard.android.management.filtering.a) o0).p0();
                    o1 = ((api.I2.X) self).b;
                    i1 = ((api.com.adguard.android.management.filtering.a) o1).T0();
                    o2 = ((api.I2.X) self).e;
                    o5 = api.I2.X$a.$allocate();
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    i3 = i4;
                case 21:
                    o3 = api.X4.b.j(i3);
                    ((api.I2.X$a) o5).$init(i0, o3, i1, arg1);
                    ((api.C5.b) o2).e(o5);
                    arg1 = ((api.I2.X) self).c;
                    o0 = ((api.I2.X) self).e;
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(o0);
                    return;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.X) self).d;
        o1 = api.I2.X$g.$allocate();
        ((api.I2.X$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** l(ZLkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.I2.X) self).d;
        o1 = api.I2.X$h.$allocate();
        ((api.I2.X$h) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** m(Ljava/util/List;Z)V */
    public static void m(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filtersWithMeta";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.X) self).d;
        o1 = api.I2.X$i.$allocate();
        ((api.I2.X$i) o1).$init(self, arg1, arg2);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
