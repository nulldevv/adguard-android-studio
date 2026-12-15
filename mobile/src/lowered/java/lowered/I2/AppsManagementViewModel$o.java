package lowered.I2;

/** AppsManagementViewModel.kt (I2.k$o) */
public final class AppsManagementViewModel$o {
    /** LI2/k; */
    public Object e;

    /** <init>(LI2/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppsManagementViewModel$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LI2/k$f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o0 = api.I2.AppsManagementViewModel.j(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    o0 = api.K0.PlusManager$b.a(o0, o1, o1, i2, o1);
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    o1 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o1 = api.I2.AppsManagementViewModel.f(o1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getBlockAdsDefaultExclusions();
                    o2 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o2 = api.I2.AppsManagementViewModel.c(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).a(i3);
                    o3 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o7 = api.I2.AppsManagementViewModel.d(o3);
                    o6 = ((api.h.AppsProvider$d) o6).b();
                    i6 = ((api.r.BrowsersManager) o7).a(o6);
                    if (i6 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 1; continue;
                case 5:
                    o2 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 1;
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o6 = o4;
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    i6 = ((api.h.AppsProvider$d) o6).c();
                    i6 = api.I2.AppsManagementViewModel.k(o2, i6);
                    i5 = i5 ^ i6;
                    if (i5 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o7).add(o4);
                    block = 6; continue;
                case 9:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o2 = ((api.java.lang.Iterable) o7).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o4).b();
                    i4 = ((api.java.util.List) o1).contains(o4);
                    if (i4 != 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o6).add(o3);
                    block = 10; continue;
                case 13:
                    o1 = api.f7.q.D0(o7, o6);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o3 = ((api.java.lang.Iterable) o1).iterator();
                case 14:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 18; continue; }
                case 15:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o8 = o4;
                    o8 = bridge.Runtime.cast(o8, api.h.AppsProvider$d.class);
                    i8 = ((api.h.AppsProvider$d) o8).c();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o9 = ((api.java.util.Map) o2).get(o8);
                    if (o9 != null) { block = 17; continue; }
                case 16:
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    ((api.java.util.Map) o2).put(o8, o9);
                case 17:
                    o9 = bridge.Runtime.cast(o9, api.java.util.List.class);
                    ((api.java.util.List) o9).add(o4);
                    block = 14; continue;
                case 18:
                    o3 = api.e7.Tuples$n.$allocate();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    ((api.e7.Tuples$n) o3).$init(o4, o8);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 19:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 24; continue; }
                case 20:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o4).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Number.class);
                    i8 = ((api.java.lang.Number) o8).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    i9 = ((api.java.util.List) o4).size();
                    if (i9 <= i5) { block = 22; continue; }
                case 21:
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o9 = ((api.e7.Tuples$n) o3).c();
                    o9 = bridge.Runtime.cast(o9, api.java.util.Map.class);
                    ((api.java.util.Map) o9).put(o8, o4);
                    block = 19; continue;
                case 22:
                    i8 = ((api.java.util.List) o4).size();
                    if (i8 != i5) { block = 19; continue; }
                case 23:
                    o8 = ((api.e7.Tuples$n) o3).d();
                    o8 = bridge.Runtime.cast(o8, api.java.util.ArrayList.class);
                    o4 = api.f7.q.l0(o4);
                    ((api.java.util.ArrayList) o8).add(o4);
                    block = 19; continue;
                case 24:
                    o2 = ((api.e7.Tuples$n) o3).a();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o3 = ((api.e7.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    o4 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 25:
                    i9 = ((api.java.util.Iterator) o2).hasNext();
                    if (i9 == 0) { block = 27; continue; }
                case 26:
                    o9 = ((api.java.util.Iterator) o2).next();
                    o9 = bridge.Runtime.cast(o9, api.java.util.Map$Entry.class);
                    o10 = ((api.java.util.Map$Entry) o9).getKey();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Number.class);
                    i10 = ((api.java.lang.Number) o10).intValue();
                    o9 = ((api.java.util.Map$Entry) o9).getValue();
                    o9 = bridge.Runtime.cast(o9, api.java.util.List.class);
                    o9 = api.I2.AppsManagementViewModel.p(o4, o9, i10, i0);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 25; continue;
                case 27:
                    o2 = ((api.I2.AppsManagementViewModel$o) self).e;
                    o9 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o9).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 28:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 30; continue; }
                case 29:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = api.I2.AppsManagementViewModel.q(o2, o4, i0);
                    ((api.java.util.Collection) o9).add(o4);
                    block = 28; continue;
                case 30:
                    o0 = api.I2.AppsManagementViewModel$f.$allocate();
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i10 = i1 ^ 1;
                    o5 = o0;
                    ((api.I2.AppsManagementViewModel$f) o5).$init(o6, o7, o8, o9, i10);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel$o) self).a();
        return o0;
    }
}
