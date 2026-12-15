package lowered.k1;

/** FiltersUpdater.kt (k1.a$b$b) */
public final class FiltersUpdater$b$b {
    /** Lk1/a$b; */
    public Object e;
    /** Lk1/a; */
    public Object i;

    /** <init>(Lk1/a$b;Lk1/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.k1.FiltersUpdater$b$b) self).e = arg1;
        ((api.k1.FiltersUpdater$b$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Le7/n; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.FiltersUpdater$b$b) self).e;
                    i0 = api.k1.a$b.O2(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 25; continue; }
                case 1:
                    o0 = api.k1.a.f();
                    o2 = ((api.k1.FiltersUpdater$b$b) self).e;
                    i2 = api.k1.a$b.e2(o2);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "DNS filters: updateAll via FLM (forceFullUpdate=";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(i2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).debug(o2);
                    o0 = ((api.k1.FiltersUpdater$b$b) self).i;
                    o2 = api.k1.a.e(o0);
                    o0 = ((api.k1.FiltersUpdater$b$b) self).e;
                    i3 = api.k1.a$b.e2(o0);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.E.FlmUpdateDelegate.d(o2, i3, i4, i5, i6, o7);
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o3 = ((api.com.adguard.flm.protobuf.UpdateResult) o0).getUpdated_list();
                    if (o3 == null) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.FullFilterList.class);
                    i4 = ((api.com.adguard.flm.protobuf.FullFilterList) o4).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o2).put(o4, o5);
                    block = 4; continue;
                case 6:
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    o0 = ((api.com.adguard.flm.protobuf.UpdateResult) o0).getFilters_errors();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.UpdateFilterError.class);
                    i3 = ((api.com.adguard.flm.protobuf.UpdateFilterError) o3).getFilter_id();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.HashMap) o2).putIfAbsent(o3, o4);
                    block = 9; continue;
                case 11:
                    i0 = ((api.java.util.Map) o2).isEmpty();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    o0 = ((api.java.util.Map) o2).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 24; continue; }
                case 15:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 14; continue; }
                case 16:
                    o0 = api.k1.a.f();
                    i3 = ((api.java.util.Map) o2).isEmpty();
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    i4 = i1;
                    block = 22; continue;
                case 18:
                    o3 = ((api.java.util.Map) o2).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                    i4 = i1;
                case 19:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 22; continue; }
                case 20:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    if (i5 == 0) { block = 19; continue; }
                case 21:
                    i4 = i4 + 1;
                    block = 19; continue;
                case 22:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "DNS filters updated (";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = "), requesting protection restart";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).debug(o3);
                    o0 = ((api.k1.FiltersUpdater$b$b) self).i;
                    o0 = ((api.k1.a) o0).getOnDnsFiltersUpdated();
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.t7.Functions$a) o0).invoke();
                case 24:
                    o0 = api.k1.FiltersUpdater$b.$allocate();
                    ((api.k1.FiltersUpdater$b) o0).$init(i1, o2);
                    o1 = api.java.lang.Boolean.TRUE;
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    block = 26; continue;
                case 25:
                    o0 = api.k1.a.f();
                    o2 = "DNS filtering disabled, skipping DNS filters update";
                    ((api.C3.Logger) o0).debug(o2);
                    o0 = api.k1.FiltersUpdater$b.$allocate();
                    o2 = api.f7.L.h();
                    ((api.k1.FiltersUpdater$b) o0).$init(i1, o2);
                    o1 = api.java.lang.Boolean.TRUE;
                    o0 = api.e7.Tuples$t.a(o0, o1);
                case 26:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.FiltersUpdater$b$b) self).invoke();
        return o0;
    }
}
