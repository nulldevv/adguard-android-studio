package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$n$a) */
public final class UpdatesViewModel$n$a {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$n$a) self).e = arg1;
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
                    arg1 = api.I2.UpdatesViewModel$f$c.a;
                    block = 25; continue;
                case 2:
                    i0 = (arg1 instanceof api.k1.FiltersUpdater$b ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.UpdatesViewModel$f$a.$allocate();
                    o0 = api.f7.q.m();
                    ((api.I2.UpdatesViewModel$f$a) arg1).$init(o0);
                    block = 25; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.k1.FiltersUpdater$b.class);
                    o0 = ((api.k1.FiltersUpdater$b) arg1).b();
                    o1 = ((api.I2.UpdatesViewModel$n$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 15; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    ((api.java.lang.Boolean) o3).booleanValue();
                    o6 = api.I2.UpdatesViewModel.f(o1, i5);
                    if (o6 != null) { block = 11; continue; }
                case 7:
                    o6 = ((api.I2.UpdatesViewModel) o1).getFilteringManager();
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManager) o6).L3(i5);
                    if (o5 == null) { block = 10; continue; }
                case 8:
                    o5 = ((api.p1.FilterWithMeta) o5).a();
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = ((api.p1.Filter) o5).getName();
                    block = 11; continue;
                case 10:
                    o6 = o4;
                case 11:
                    if (o6 == null) { block = 13; continue; }
                case 12:
                    o4 = api.e7.Tuples$t.a(o6, o3);
                case 13:
                    if (o4 == null) { block = 5; continue; }
                case 14:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 5; continue;
                case 15:
                    iA1 = ((api.k1.FiltersUpdater$b) arg1).a();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = api.I2.UpdatesViewModel$f$a.$allocate();
                    ((api.I2.UpdatesViewModel$f$a) arg1).$init(o2);
                    block = 25; continue;
                case 17:
                    arg1 = ((api.java.lang.Iterable) o2).iterator();
                case 18:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 18; continue; }
                case 20:
                    o4 = o0;
                case 21:
                    if (o4 != null) { block = 24; continue; }
                case 22:
                    iA1 = ((api.java.util.Collection) o2).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = api.I2.UpdatesViewModel$f$a.$allocate();
                    ((api.I2.UpdatesViewModel$f$a) arg1).$init(o2);
                    block = 25; continue;
                case 24:
                    arg1 = api.I2.UpdatesViewModel$f$d.$allocate();
                    ((api.I2.UpdatesViewModel$f$d) arg1).$init(o2);
                case 25:
                    o0 = ((api.I2.UpdatesViewModel$n$a) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getFiltersLiveData();
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(arg1);
                    iA1 = (arg1 instanceof api.I2.UpdatesViewModel$f$c ? 1 : 0);
                    if (iA1 != 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.I2.UpdatesViewModel$n$a) self).e;
                    o0 = api.I2.UpdatesViewModel$i.Filters;
                    api.I2.UpdatesViewModel.j(arg1, o0);
                case 27:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.M3.UpdateState.class);
        ((api.I2.UpdatesViewModel$n$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
