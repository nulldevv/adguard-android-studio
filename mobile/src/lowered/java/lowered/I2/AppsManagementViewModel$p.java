package lowered.I2;

/** AppsManagementViewModel.kt (I2.k$p) */
public final class AppsManagementViewModel$p {
    /** LI2/k; */
    public Object e;

    /** <init>(LI2/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppsManagementViewModel$p) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LI2/k$g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o0 = api.I2.AppsManagementViewModel.j(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 3;
                    o0 = api.K0.PlusManager$b.a(o0, o1, o1, i2, o1);
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    o1 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o1 = api.I2.AppsManagementViewModel.f(o1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getFilterTrafficDefaultExclusions();
                    o2 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o2 = api.I2.AppsManagementViewModel.c(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).a(i3);
                    o3 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o4 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i7 = 1;
                    if (i5 == 0) { block = 4; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o8 = o5;
                    o8 = bridge.Runtime.cast(o8, api.h.AppsProvider$d.class);
                    i8 = ((api.h.AppsProvider$d) o8).c();
                    i8 = api.I2.AppsManagementViewModel.l(o3, i8);
                    i7 = i7 ^ i8;
                    if (i7 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o6).add(o5);
                    block = 1; continue;
                case 4:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o3 = ((api.java.lang.Iterable) o6).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i8 = 10;
                    if (i4 == 0) { block = 15; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o9 = o4;
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o11 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i12 = ((api.java.util.Iterator) o11).hasNext();
                    if (i12 == 0) { block = 10; continue; }
                case 8:
                    o12 = ((api.java.util.Iterator) o11).next();
                    o13 = o12;
                    o13 = bridge.Runtime.cast(o13, api.h.AppsProvider$d.class);
                    o13 = ((api.h.AppsProvider$d) o13).b();
                    i13 = ((api.java.util.List) o1).contains(o13);
                    if (i13 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o10).add(o12);
                    block = 7; continue;
                case 10:
                    o11 = api.java.util.ArrayList.$allocate();
                    i8 = api.f7.q.x(o10, i8);
                    ((api.java.util.ArrayList) o11).$init(i8);
                    o8 = ((api.java.lang.Iterable) o10).iterator();
                case 11:
                    i10 = ((api.java.util.Iterator) o8).hasNext();
                    if (i10 == 0) { block = 13; continue; }
                case 12:
                    o10 = ((api.java.util.Iterator) o8).next();
                    o10 = bridge.Runtime.cast(o10, api.h.AppsProvider$d.class);
                    i10 = ((api.h.AppsProvider$d) o10).c();
                    o10 = api.java.lang.Integer.valueOf(i10);
                    ((api.java.util.Collection) o11).add(o10);
                    block = 11; continue;
                case 13:
                    i8 = ((api.h.AppsProvider$d) o9).c();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    i8 = ((api.java.util.List) o11).contains(o8);
                    if (i8 != 0) { block = 5; continue; }
                case 14:
                    ((api.java.util.Collection) o5).add(o4);
                    block = 5; continue;
                case 15:
                    o1 = api.f7.q.D0(o6, o5);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o3 = ((api.java.lang.Iterable) o1).iterator();
                case 16:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 17:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o9 = o4;
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    i9 = ((api.h.AppsProvider$d) o9).c();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    o10 = ((api.java.util.Map) o2).get(o9);
                    if (o10 != null) { block = 19; continue; }
                case 18:
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    ((api.java.util.Map) o2).put(o9, o10);
                case 19:
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    ((api.java.util.List) o10).add(o4);
                    block = 16; continue;
                case 20:
                    o3 = api.e7.Tuples$n.$allocate();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o9 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o9).$init();
                    ((api.e7.Tuples$n) o3).$init(o4, o9);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 21:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 26; continue; }
                case 22:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o9 = ((api.java.util.Map$Entry) o4).getKey();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Number.class);
                    i9 = ((api.java.lang.Number) o9).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    i10 = ((api.java.util.List) o4).size();
                    if (i10 <= i7) { block = 24; continue; }
                case 23:
                    o9 = api.java.lang.Integer.valueOf(i9);
                    o10 = ((api.e7.Tuples$n) o3).c();
                    o10 = bridge.Runtime.cast(o10, api.java.util.Map.class);
                    ((api.java.util.Map) o10).put(o9, o4);
                    block = 21; continue;
                case 24:
                    i9 = ((api.java.util.List) o4).size();
                    if (i9 != i7) { block = 21; continue; }
                case 25:
                    o9 = ((api.e7.Tuples$n) o3).d();
                    o9 = bridge.Runtime.cast(o9, api.java.util.ArrayList.class);
                    o4 = api.f7.q.l0(o4);
                    ((api.java.util.ArrayList) o9).add(o4);
                    block = 21; continue;
                case 26:
                    o2 = ((api.e7.Tuples$n) o3).a();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o3 = ((api.e7.Tuples$n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    o4 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 27:
                    i10 = ((api.java.util.Iterator) o2).hasNext();
                    if (i10 == 0) { block = 29; continue; }
                case 28:
                    o10 = ((api.java.util.Iterator) o2).next();
                    o10 = bridge.Runtime.cast(o10, api.java.util.Map$Entry.class);
                    o11 = ((api.java.util.Map$Entry) o10).getKey();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Number.class);
                    i11 = ((api.java.lang.Number) o11).intValue();
                    o10 = ((api.java.util.Map$Entry) o10).getValue();
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    o10 = api.I2.AppsManagementViewModel.p(o4, o10, i11, i0);
                    ((api.java.util.Collection) o9).add(o10);
                    block = 27; continue;
                case 29:
                    o2 = ((api.I2.AppsManagementViewModel$p) self).e;
                    o10 = api.java.util.ArrayList.$allocate();
                    i4 = api.f7.q.x(o3, i8);
                    ((api.java.util.ArrayList) o10).$init(i4);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 30:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 32; continue; }
                case 31:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = api.I2.AppsManagementViewModel.q(o2, o4, i0);
                    ((api.java.util.Collection) o10).add(o4);
                    block = 30; continue;
                case 32:
                    o0 = api.I2.AppsManagementViewModel$g.$allocate();
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ i7;
                    o4 = o0;
                    o7 = o9;
                    o8 = o10;
                    i9 = i1;
                    ((api.I2.AppsManagementViewModel$g) o4).$init(o5, o6, o7, o8, i9);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel$p) self).a();
        return o0;
    }
}
