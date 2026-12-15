package lowered.T2;

/** RequestDetailsViewModel.kt (T2.g$g) */
public final class RequestDetailsViewModel$g {
    /** LT2/g; */
    public Object e;
    public long i;

    /** <init>(LT2/g;J)V */
    public static void initialize(Object self, Object arg1, long arg2) throws Throwable {
        int iA1 = 0;
        ((api.T2.RequestDetailsViewModel$g) self).e = arg1;
        ((api.T2.RequestDetailsViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.T2.RequestDetailsViewModel$g) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o0 = api.T2.RequestDetailsViewModel.a(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = api.java.lang.Integer.valueOf(i3);
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o1, o4);
                    block = 1; continue;
                case 6:
                    o0 = api.f7.L.s(o1);
                    o1 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o1 = api.T2.RequestDetailsViewModel.c(o1);
                    l2 = ((api.T2.RequestDetailsViewModel$g) self).i;
                    o1 = ((api.G.FilteringLogManager) o1).hc(l2);
                    i2 = (o1 instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.T2.RequestDetailsViewModel$b$b$a.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$c.class);
                    o3 = ((api.G.FilteringLogEvents$c) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$c) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$a) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 8:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.T2.RequestDetailsViewModel$b$b$b.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$d.class);
                    o3 = ((api.G.FilteringLogEvents$d) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$d) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$b) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 10:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.T2.RequestDetailsViewModel$b$b$c.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$f.class);
                    o3 = ((api.G.FilteringLogEvents$f) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$f) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$c) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 12:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = api.T2.RequestDetailsViewModel$b$b$d.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$h.class);
                    o3 = ((api.G.FilteringLogEvents$h) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$h) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$d) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 14:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = api.T2.RequestDetailsViewModel$b$b$e.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$k.class);
                    o3 = ((api.G.FilteringLogEvents$k) o1).b();
                    o3 = ((api.G.DnsRequestInfo) o3).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$k) o1).b();
                    o4 = ((api.G.DnsRequestInfo) o4).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$e) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 16:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = api.T2.RequestDetailsViewModel$b$b$f.$allocate();
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$n.class);
                    o3 = api.T2.RequestDetailsViewModel.h(o3, o1);
                    o4 = ((api.G.FilteringLogEvents$n) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o4);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o4 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o1 = ((api.G.FilteringLogEvents$n) o1).getPackageName();
                    o1 = api.T2.RequestDetailsViewModel.e(o4, o1);
                    ((api.T2.RequestDetailsViewModel$b$b$f) o2).$init(o3, o0, o1);
                    block = 31; continue;
                case 18:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i2 == 0) { block = 26; continue; }
                case 19:
                    o2 = api.T2.RequestDetailsViewModel$b$b$g.$allocate();
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$o.class);
                    o4 = api.T2.RequestDetailsViewModel.i(o3, o1);
                    o3 = ((api.G.FilteringLogEvents$o) o1).b();
                    o3 = ((api.G.ProxyRequestInfo) o3).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    o0 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o3 = ((api.G.FilteringLogEvents$o) o1).b();
                    o3 = ((api.G.ProxyRequestInfo) o3).getPackageName();
                    o6 = api.T2.RequestDetailsViewModel.e(o0, o3);
                    o0 = ((api.G.FilteringLogEvents$o) o1).b();
                    o0 = ((api.G.ProxyRequestInfo) o0).getTlsInfo();
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o7 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o0 = api.T2.RequestDetailsViewModel.g(o7, o0);
                    o7 = o0;
                    block = 22; continue;
                case 21:
                    o7 = o3;
                case 22:
                    o0 = ((api.G.FilteringLogEvents$o) o1).b();
                    o0 = ((api.G.ProxyRequestInfo) o0).getTlsInfo();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o0 = api.T2.RequestDetailsViewModel.f(o1, o0);
                    o8 = o0;
                    block = 25; continue;
                case 24:
                    o8 = o3;
                case 25:
                    o3 = o2;
                    ((api.T2.RequestDetailsViewModel$b$b$g) o3).$init(o4, o5, o6, o7, o8);
                    block = 31; continue;
                case 26:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    o2 = api.T2.RequestDetailsViewModel$b$b$h.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
                    o3 = ((api.G.FilteringLogEvents$r) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$r) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$h) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 28:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i2 == 0) { block = 30; continue; }
                case 29:
                    o2 = api.T2.RequestDetailsViewModel$b$b$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$s.class);
                    o3 = ((api.G.FilteringLogEvents$s) o1).getPackageName();
                    o0 = ((api.java.util.Map) o0).get(o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o3 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o4 = ((api.G.FilteringLogEvents$s) o1).getPackageName();
                    o3 = api.T2.RequestDetailsViewModel.e(o3, o4);
                    ((api.T2.RequestDetailsViewModel$b$b$i) o2).$init(o1, o0, o3);
                    block = 31; continue;
                case 30:
                    o2 = api.T2.RequestDetailsViewModel$b$a.a;
                case 31:
                    o0 = ((api.T2.RequestDetailsViewModel$g) self).e;
                    o0 = ((api.T2.RequestDetailsViewModel) o0).getLiveData();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o2);
                    return;
            }
        }
    }
}
