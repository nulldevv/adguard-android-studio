package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$l$a) */
public final class UpdatesViewModel$l$a {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$l$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LM3/d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.k1.FiltersUpdater$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I2.UpdatesViewModel$d$c.a;
                    block = 24; continue;
                case 2:
                    i0 = (arg1 instanceof api.k1.FiltersUpdater$b ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.UpdatesViewModel$d$b.$allocate();
                    o0 = api.f7.q.m();
                    ((api.I2.UpdatesViewModel$d$b) arg1).$init(o0);
                    block = 24; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.k1.FiltersUpdater$b.class);
                    o0 = ((api.k1.FiltersUpdater$b) arg1).b();
                    o1 = ((api.I2.UpdatesViewModel$l$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 14; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    ((api.java.lang.Boolean) o3).booleanValue();
                    o6 = ((api.I2.UpdatesViewModel) o1).getDnsFilteringManager();
                    o5 = ((api.y.DnsFilteringManager) o6).L3(i5);
                    if (o5 == null) { block = 9; continue; }
                case 7:
                    o5 = ((api.o1.DnsFilterWithMeta) o5).a();
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    o5 = ((api.p1.Filter) o5).getName();
                    block = 10; continue;
                case 9:
                    o5 = o4;
                case 10:
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o4 = api.e7.Tuples$t.a(o5, o3);
                case 12:
                    if (o4 == null) { block = 5; continue; }
                case 13:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 5; continue;
                case 14:
                    iA1 = ((api.k1.FiltersUpdater$b) arg1).a();
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.I2.UpdatesViewModel$d$b.$allocate();
                    ((api.I2.UpdatesViewModel$d$b) arg1).$init(o2);
                    block = 24; continue;
                case 16:
                    arg1 = ((api.java.lang.Iterable) o2).iterator();
                case 17:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 17; continue; }
                case 19:
                    o4 = o0;
                case 20:
                    if (o4 != null) { block = 23; continue; }
                case 21:
                    iA1 = ((api.java.util.Collection) o2).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg1 = api.I2.UpdatesViewModel$d$b.$allocate();
                    ((api.I2.UpdatesViewModel$d$b) arg1).$init(o2);
                    block = 24; continue;
                case 23:
                    arg1 = api.I2.UpdatesViewModel$d$d.$allocate();
                    ((api.I2.UpdatesViewModel$d$d) arg1).$init(o2);
                case 24:
                    o0 = ((api.I2.UpdatesViewModel$l$a) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getDnsFiltersLiveData();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(arg1);
                    iA1 = (arg1 instanceof api.I2.UpdatesViewModel$d$c ? 1 : 0);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.I2.UpdatesViewModel$l$a) self).e;
                    o0 = api.I2.UpdatesViewModel$i.DnsFilters;
                    api.I2.UpdatesViewModel.j(arg1, o0);
                case 26:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M3.UpdateState.class);
        ((api.I2.UpdatesViewModel$l$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
