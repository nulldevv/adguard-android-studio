package lowered.e1;

/** FiltersUpdater.kt (e1.a$c$b) */
public final class FiltersUpdater$c$b {
    /** Le1/a$c; */
    public Object e;
    /** Le1/a; */
    public Object i;

    /** <init>(Le1/a$c;Le1/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.e1.FiltersUpdater$c$b) self).e = arg1;
        ((api.e1.FiltersUpdater$c$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.FiltersUpdater$c$b) self).invoke();
        return o0;
    }

    /** invoke()Lm6/n; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e1.a.f();
                    o1 = ((api.e1.FiltersUpdater$c$b) self).e;
                    i1 = api.e1.a$c.V1(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Standard filters: update by IDs via FLM (forceFullUpdate=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$3(i1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.e1.FiltersUpdater$c$b) self).i;
                    o0 = api.e1.a.d(o0);
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).U0();
                    i0 = ((api.java.util.List) o2).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.e1.FiltersUpdater$c$b) self).i;
                    o1 = api.e1.a.e(o0);
                    o0 = ((api.e1.FiltersUpdater$c$b) self).e;
                    i3 = api.e1.a$c.V1(o0);
                    i6 = 12;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.C.FlmUpdateDelegate.h(o1, o2, i3, i4, i5, i6, o7);
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o2 = ((api.com.adguard.flm.protobuf.UpdateResult) o0).getUpdated_list();
                    if (o2 == null) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.FullFilterList.class);
                    i3 = ((api.com.adguard.flm.protobuf.FullFilterList) o3).getId();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o1).put(o3, o4);
                    block = 6; continue;
                case 8:
                    if (o0 == null) { block = 13; continue; }
                case 9:
                    o0 = ((api.com.adguard.flm.protobuf.UpdateResult) o0).getFilters_errors();
                    if (o0 == null) { block = 13; continue; }
                case 10:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.flm.protobuf.UpdateFilterError.class);
                    i2 = ((api.com.adguard.flm.protobuf.UpdateFilterError) o2).getFilter_id();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.HashMap) o1).putIfAbsent(o2, o3);
                    block = 11; continue;
                case 13:
                    i0 = ((api.java.util.Map) o1).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    block = 26; continue;
                case 15:
                    o0 = ((api.java.util.Map) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 16:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 26; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    if (i3 == 0) { block = 16; continue; }
                case 18:
                    o0 = api.e1.a.f();
                    i3 = ((api.java.util.Map) o1).isEmpty();
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    i4 = i2;
                    block = 24; continue;
                case 20:
                    o3 = ((api.java.util.Map) o1).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                    i4 = i2;
                case 21:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    i5 = ((api.java.lang.Boolean) o5).booleanValue();
                    if (i5 == 0) { block = 21; continue; }
                case 23:
                    i4 = i4 + 1;
                    block = 21; continue;
                case 24:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "Standard filters updated (";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = "), requesting protection restart";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o0).debug(o3);
                    o0 = ((api.e1.FiltersUpdater$c$b) self).i;
                    o0 = ((api.e1.a) o0).getOnStandardFiltersUpdated();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.B6.Functions$a) o0).invoke();
                case 26:
                    o0 = api.e1.FiltersUpdater$b.$allocate();
                    ((api.e1.FiltersUpdater$b) o0).$init(i2, o1);
                    o1 = api.java.lang.Boolean.TRUE;
                    o0 = api.m6.Tuples$t.a(o0, o1);
                    return o0;
            }
        }
    }
}
