package lowered.V2;

/** V2.e$j */
public final class e$j {
    /** LV2/e; */
    public Object e;
    public String i;

    /** <init>(LV2/e;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.V2.e$j) self).e = arg1;
        ((api.V2.e$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.e$j) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.e$j) self).e;
                    o0 = api.V2.e.h(o0);
                    o5 = ((api.j1.c) o0).F2();
                    o0 = ((api.V2.e$j) self).e;
                    o0 = api.V2.e.b(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = api.h.l$a.a(o0, i1, i2, o3);
                    o1 = ((api.V2.e$j) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    o4 = ((api.h.d$d) o4).b();
                    i4 = api.kotlin.jvm.internal.p.b(o4, o1);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o3 = o2;
                case 4:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.d$d.class);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.V2.e$j) self).e;
                    o1 = api.V2.e.c(o0);
                    ((api.C5.b) o1).d();
                    o1 = ((api.V2.e) o0).j();
                    o0 = api.V2.e.c(o0);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
                case 6:
                    o1 = api.V2.e$b.$allocate();
                    ((api.V2.e$b) o1).$init();
                    o0 = api.C5.a.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    o2 = api.java.lang.Long.valueOf(l2);
                    ((api.C5.a) o0).$init(o2);
                    o2 = ((api.V2.e$j) self).e;
                    o2 = api.V2.e.f(o2);
                    o3 = api.g.e.b(o5);
                    o6 = ((api.V2.e$j) self).i;
                    o2 = ((api.c1.n) o2).T(o3, o6);
                    l6 = ((api.c1.d) o2).f();
                    o3 = api.java.lang.Long.valueOf(l6);
                    ((api.C5.a) o0).b(o3);
                    o3 = ((api.V2.e$b) o1).d();
                    o6 = ((api.c1.d) o2).a();
                    l6 = ((api.c1.j) o6).a();
                    ((api.V2.e$e) o3).d(l6);
                    o6 = ((api.c1.d) o2).a();
                    l6 = ((api.c1.j) o6).b();
                    ((api.V2.e$e) o3).e(l6);
                    o6 = ((api.c1.d) o2).a();
                    l6 = ((api.c1.j) o6).c();
                    ((api.V2.e$e) o3).f(l6);
                    o3 = ((api.V2.e$b) o1).c();
                    o6 = ((api.c1.d) o2).e();
                    l6 = ((api.c1.j) o6).a();
                    ((api.V2.e$c) o3).e(l6);
                    o6 = ((api.c1.d) o2).e();
                    l6 = ((api.c1.j) o6).b();
                    ((api.V2.e$c) o3).f(l6);
                    o6 = ((api.c1.d) o2).e();
                    l6 = ((api.c1.j) o6).c();
                    ((api.V2.e$c) o3).d(l6);
                    o3 = ((api.c1.d) o2).b();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.i.class);
                    o7 = ((api.V2.e$b) o1).h();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).b();
                    api.W2.d.a(o7, l8, l10);
                    o7 = ((api.V2.e$b) o1).i();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).c();
                    api.W2.d.a(o7, l8, l10);
                    o7 = ((api.V2.e$b) o1).j();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).d();
                    api.W2.d.a(o7, l8, l10);
                    block = 7; continue;
                case 9:
                    o3 = ((api.c1.d) o2).c();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.i.class);
                    o7 = ((api.V2.e$b) o1).f();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).b();
                    api.W2.d.a(o7, l8, l10);
                    o7 = ((api.V2.e$b) o1).e();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).c();
                    api.W2.d.a(o7, l8, l10);
                    o7 = ((api.V2.e$b) o1).g();
                    l8 = ((api.c1.i) o6).a();
                    l10 = ((api.c1.i) o6).d();
                    api.W2.d.a(o7, l8, l10);
                    block = 10; continue;
                case 12:
                    l6 = api.java.lang.System.currentTimeMillis();
                    o8 = ((api.V2.e$b) o1).h();
                    o9 = ((api.V2.e$b) o1).i();
                    o10 = ((api.V2.e$b) o1).j();
                    o11 = ((api.V2.e$b) o1).f();
                    o12 = ((api.V2.e$b) o1).g();
                    o13 = ((api.V2.e$b) o1).e();
                    o3 = new api.java.util.HashMap[] {(api.java.util.HashMap) o8, (api.java.util.HashMap) o9, (api.java.util.HashMap) o10, (api.java.util.HashMap) o11, (api.java.util.HashMap) o12, (api.java.util.HashMap) o13};
                    o3 = api.f7.q.p(o3);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 13:
                    i8 = ((api.java.util.Iterator) o3).hasNext();
                    if (i8 == 0) { block = 16; continue; }
                case 14:
                    o8 = ((api.java.util.Iterator) o3).next();
                    o8 = bridge.Runtime.cast(o8, api.java.util.HashMap.class);
                    i9 = ((api.java.util.HashMap) o8).size();
                    i10 = 2;
                    if (i9 >= i10) { block = 13; continue; }
                case 15:
                    l9 = 0L;
                    api.W2.d.a(o8, l6, l9);
                    block = 13; continue;
                case 16:
                    o2 = ((api.c1.d) o2).d();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 17:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o3).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.c1.e.class);
                    o7 = ((api.V2.e$b) o1).b();
                    ((api.java.util.Map) o7).put(o6, o3);
                    block = 17; continue;
                case 19:
                    o2 = ((api.V2.e$j) self).e;
                    o0 = ((api.C5.a) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l6 = ((api.java.lang.Number) o0).longValue();
                    o6 = api.V2.e.g(o2, o5, l6);
                    o0 = ((api.V2.e$j) self).e;
                    i2 = ((api.h.d$d) o4).c();
                    o7 = api.V2.e.a(o0, i2);
                    o0 = ((api.V2.e$j) self).e;
                    o0 = api.V2.e.c(o0);
                    o2 = ((api.V2.e$j) self).e;
                    o2 = api.V2.e.d(o2);
                    o3 = ((api.V2.e$j) self).i;
                    o1 = ((api.V2.e$b) o1).a(o2, o3, o4, o5, o6, o7);
                    ((api.C5.b) o0).e(o1);
                    o0 = ((api.V2.e$j) self).e;
                    o0 = ((api.V2.e) o0).j();
                    o1 = ((api.V2.e$j) self).e;
                    o1 = api.V2.e.c(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
