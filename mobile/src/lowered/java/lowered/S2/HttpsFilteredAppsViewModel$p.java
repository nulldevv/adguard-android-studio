package lowered.S2;

/** HttpsFilteredAppsViewModel.kt (S2.b$p) */
public final class HttpsFilteredAppsViewModel$p {
    /** LS2/b; */
    public Object e;

    /** <init>(LS2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.S2.HttpsFilteredAppsViewModel$p) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LS2/b$h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o1 = api.S2.HttpsFilteredAppsViewModel.f(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    o1 = api.K0.PlusManager$b.a(o1, o2, o2, i3, o2);
                    i1 = api.M0.PlusStateExtensions.a(o1);
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o2 = api.S2.HttpsFilteredAppsViewModel.a(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).a(i3);
                    o4 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.h.AppsProvider$d.class);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o8 = api.S2.HttpsFilteredAppsViewModel.b(o4);
                    o7 = ((api.h.AppsProvider$d) o7).b();
                    i7 = ((api.r.BrowsersManager) o8).a(o7);
                    if (i7 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 1; continue;
                case 5:
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o4 = ((api.java.lang.Iterable) o5).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.h.AppsProvider$d.class);
                    i7 = ((api.h.AppsProvider$d) o7).c();
                    i7 = api.S2.HttpsFilteredAppsViewModel.g(o2, i7);
                    i6 = i6 ^ i7;
                    if (i6 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o8).add(o5);
                    block = 6; continue;
                case 9:
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o2 = api.S2.HttpsFilteredAppsViewModel.c(o2);
                    if (o2 == null) { block = 16; continue; }
                case 10:
                    i2 = ((api.J.HttpsFilteringChecker) o2).b();
                    if (i2 != i6) { block = 16; continue; }
                case 11:
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o2 = api.S2.HttpsFilteredAppsViewModel.e(o2);
                    o2 = ((api.J.HttpsFilteringManager) o2).S8();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o8).iterator();
                case 12:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 13:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o9 = o7;
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    o9 = ((api.h.AppsProvider$d) o9).b();
                    i9 = ((api.java.util.List) o2).contains(o9);
                    if (i9 != 0) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o4).add(o7);
                    block = 12; continue;
                case 15:
                    o7 = o4;
                    block = 20; continue;
                case 16:
                    o2 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o2 = api.S2.HttpsFilteredAppsViewModel.e(o2);
                    o2 = ((api.J.HttpsFilteringManager) o2).a4();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.java.lang.Iterable) o8).iterator();
                case 17:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 18:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o9 = o7;
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    o9 = ((api.h.AppsProvider$d) o9).b();
                    i9 = ((api.java.util.List) o2).contains(o9);
                    if (i9 == 0) { block = 17; continue; }
                case 19:
                    ((api.java.util.Collection) o4).add(o7);
                    block = 17; continue;
                case 20:
                    o2 = api.f7.q.D0(o8, o7);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i9 = ((api.java.util.Iterator) o5).hasNext();
                    if (i9 == 0) { block = 25; continue; }
                case 22:
                    o9 = ((api.java.util.Iterator) o5).next();
                    o10 = o9;
                    o10 = bridge.Runtime.cast(o10, api.h.AppsProvider$d.class);
                    i10 = ((api.h.AppsProvider$d) o10).c();
                    o10 = api.java.lang.Integer.valueOf(i10);
                    o11 = ((api.java.util.Map) o4).get(o10);
                    if (o11 != null) { block = 24; continue; }
                case 23:
                    o11 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o11).$init();
                    ((api.java.util.Map) o4).put(o10, o11);
                case 24:
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    ((api.java.util.List) o11).add(o9);
                    block = 21; continue;
                case 25:
                    o5 = api.e7.Tuples$n.$allocate();
                    o9 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o9).$init();
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    ((api.e7.Tuples$n) o5).$init(o9, o10);
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 26:
                    i9 = ((api.java.util.Iterator) o4).hasNext();
                    if (i9 == 0) { block = 31; continue; }
                case 27:
                    o9 = ((api.java.util.Iterator) o4).next();
                    o9 = bridge.Runtime.cast(o9, api.java.util.Map$Entry.class);
                    o10 = ((api.java.util.Map$Entry) o9).getKey();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Number.class);
                    i10 = ((api.java.lang.Number) o10).intValue();
                    o9 = ((api.java.util.Map$Entry) o9).getValue();
                    o9 = bridge.Runtime.cast(o9, api.java.util.List.class);
                    i11 = ((api.java.util.List) o9).size();
                    if (i11 <= i6) { block = 29; continue; }
                case 28:
                    o10 = api.java.lang.Integer.valueOf(i10);
                    o11 = ((api.e7.Tuples$n) o5).c();
                    o11 = bridge.Runtime.cast(o11, api.java.util.Map.class);
                    ((api.java.util.Map) o11).put(o10, o9);
                    block = 26; continue;
                case 29:
                    i10 = ((api.java.util.List) o9).size();
                    if (i10 != i6) { block = 26; continue; }
                case 30:
                    o10 = ((api.e7.Tuples$n) o5).d();
                    o10 = bridge.Runtime.cast(o10, api.java.util.ArrayList.class);
                    o9 = api.f7.q.l0(o9);
                    ((api.java.util.ArrayList) o10).add(o9);
                    block = 26; continue;
                case 31:
                    o4 = ((api.e7.Tuples$n) o5).a();
                    o4 = bridge.Runtime.cast(o4, api.java.util.HashMap.class);
                    o5 = ((api.e7.Tuples$n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.java.util.ArrayList.class);
                    o9 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o10 = api.java.util.ArrayList.$allocate();
                    i11 = ((api.java.util.Map) o4).size();
                    ((api.java.util.ArrayList) o10).$init(i11);
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 32:
                    i11 = ((api.java.util.Iterator) o4).hasNext();
                    if (i11 == 0) { block = 44; continue; }
                case 33:
                    o11 = ((api.java.util.Iterator) o4).next();
                    o11 = bridge.Runtime.cast(o11, api.java.util.Map$Entry.class);
                    o12 = ((api.java.util.Map$Entry) o11).getKey();
                    o12 = bridge.Runtime.cast(o12, api.java.lang.Number.class);
                    i14 = ((api.java.lang.Number) o12).intValue();
                    o11 = ((api.java.util.Map$Entry) o11).getValue();
                    o15 = o11;
                    o15 = bridge.Runtime.cast(o15, api.java.util.List.class);
                    i16 = api.S2.HttpsFilteredAppsViewModel.h(o9, i14);
                    i17 = api.S2.HttpsFilteredAppsViewModel.g(o9, i14);
                    if (i1 != 0) { block = 42; continue; }
                case 34:
                    i11 = (o15 instanceof api.java.util.Collection ? 1 : 0);
                    if (i11 == 0) { block = 37; continue; }
                case 35:
                    i11 = ((api.java.util.Collection) o15).isEmpty();
                    if (i11 == 0) { block = 37; continue; }
                case 36:
                    block = 41; continue;
                case 37:
                    o11 = ((api.java.lang.Iterable) o15).iterator();
                case 38:
                    i12 = ((api.java.util.Iterator) o11).hasNext();
                    if (i12 == 0) { block = 41; continue; }
                case 39:
                    o12 = ((api.java.util.Iterator) o11).next();
                    o12 = bridge.Runtime.cast(o12, api.h.AppsProvider$d.class);
                    o13 = api.S2.HttpsFilteredAppsViewModel.b(o9);
                    o12 = ((api.h.AppsProvider$d) o12).b();
                    i12 = ((api.r.BrowsersManager) o13).a(o12);
                    if (i12 == 0) { block = 38; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    i18 = i3;
                    block = 43; continue;
                case 42:
                    i18 = i6;
                case 43:
                    o11 = api.S2.HttpsFilteredAppsViewModel$d.$allocate();
                    o13 = o11;
                    ((api.S2.HttpsFilteredAppsViewModel$d) o13).$init(i14, o15, i16, i17, i18);
                    ((api.java.util.Collection) o10).add(o11);
                    block = 32; continue;
                case 44:
                    o4 = ((api.S2.HttpsFilteredAppsViewModel$p) o0).e;
                    o11 = api.java.util.ArrayList.$allocate();
                    i9 = 10;
                    i9 = api.f7.q.x(o5, i9);
                    ((api.java.util.ArrayList) o11).$init(i9);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 45:
                    i9 = ((api.java.util.Iterator) o5).hasNext();
                    if (i9 == 0) { block = 52; continue; }
                case 46:
                    o9 = ((api.java.util.Iterator) o5).next();
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    o12 = api.S2.HttpsFilteredAppsViewModel$e.$allocate();
                    i13 = ((api.h.AppsProvider$d) o9).c();
                    i13 = api.S2.HttpsFilteredAppsViewModel.h(o4, i13);
                    i14 = ((api.h.AppsProvider$d) o9).c();
                    i14 = api.S2.HttpsFilteredAppsViewModel.g(o4, i14);
                    if (i1 != 0) { block = 50; continue; }
                case 47:
                    o15 = api.S2.HttpsFilteredAppsViewModel.b(o4);
                    o3 = ((api.h.AppsProvider$d) o9).b();
                    i3 = ((api.r.BrowsersManager) o15).a(o3);
                    if (i3 == 0) { block = 49; continue; }
                case 48:
                    block = 50; continue;
                case 49:
                    i3 = 0;
                    o3 = null;
                    block = 51; continue;
                case 50:
                    i3 = i6;
                case 51:
                    ((api.S2.HttpsFilteredAppsViewModel$e) o12).$init(o9, i13, i14, i3);
                    ((api.java.util.Collection) o11).add(o12);
                    i3 = 0;
                    o3 = null;
                    block = 45; continue;
                case 52:
                    o1 = api.S2.HttpsFilteredAppsViewModel$h.$allocate();
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ i6;
                    o6 = o1;
                    o9 = o10;
                    o10 = o11;
                    i11 = i2;
                    ((api.S2.HttpsFilteredAppsViewModel$h) o6).$init(o7, o8, o9, o10, i11);
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel$p) self).a();
        return o0;
    }
}
