package lowered.z0;

/** Adaptation_N97.kt (z0.a) */
public final class Adaptation_N97 {
    /** Lz0/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lm0/a; */
    public Object appAdapterFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z0.Adaptation_N97$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z0.Adaptation_N97$a) o0).$init(o1);
        api.z0.Adaptation_N97.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.z0.Adaptation_N97.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.z0.Adaptation_N97.f = o0;
        return;
    }

    /** <init>(Lm0/a;)V */
    public static void initialize(Object self, Object appAdapterFactory) throws Throwable {
        Object o0 = null;
        o0 = "appAdapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(appAdapterFactory, o0);
        ((api.q3.Adaptation) self).$init(appAdapterFactory);
        ((api.z0.Adaptation_N97) self).appAdapterFactory = appAdapterFactory;
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.z0.Adaptation_N97.f;
                    o1 = "Applying N97 recovery (b4ffe63840): reinstall custom filters with download_url=\'null\' via FLM API";
                    ((api.F2.Logger) o0).info(o1);
                    o1 = ((api.z0.Adaptation_N97) self).appAdapterFactory;
                    o2 = api.m0.FlmMigrationPreset.Filters;
                    o1 = ((api.m0.AppMigrationAdapterFactory) o1).e(o2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "The storage has no FLM, nothing to repair";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
                case 2:
                    try {
                        o0 = ((api.k2.FlmAdapters) o1).getStandard();
                        o2 = "standard";
                        ((api.z0.Adaptation_N97) self).d(o0, o2);
                        o0 = ((api.k2.FlmAdapters) o1).getDns();
                        o2 = "dns";
                        ((api.z0.Adaptation_N97) self).d(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.k2.FlmAdapters) o1).close();
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
                case 4:
                    o0 = caughtError;
                    ((api.k2.FlmAdapters) o1).close();
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Lcom/adguard/flm/FlmAdapter;Ljava/lang/String;)V */
    public static void d(Object self, Object arg1, Object label) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L, l5 = 0L, l16 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = arg1;
                    o11 = label;
                    o12 = " filter id=";
                    o0 = ((api.com.adguard.flm.FlmAdapter) arg1).getStoredFiltersMetadata();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    o4 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getDownload_url();
                    o5 = "null";
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i4 == 0) { block = 3; continue; }
                case 5:
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).is_custom();
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 7:
                    i0 = ((api.java.util.List) o1).isEmpty();
                    o2 = " adapter";
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.z0.Adaptation_N97.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "No broken custom filters found in ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(o11);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    return;
                case 9:
                    o0 = api.z0.Adaptation_N97.f;
                    i3 = ((api.java.util.List) o1).size();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Found ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = " broken custom filters in ";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o11);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o0).info(o2);
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o3 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i4 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o4).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o0).add(o4);
                    block = 10; continue;
                case 12:
                    try {
                        o3 = api.m6.Result$o.e;
                        o0 = ((api.com.adguard.flm.FlmAdapter) o10).getFilterRulesAsStrings(o0);
                        if (o0 != null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o0 = api.n6.q.m();
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = caughtError;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        i2 = api.n6.q.x(o0, i2);
                        i2 = api.n6.L.d(i2);
                        i3 = 16;
                        i2 = api.H6.l.c(i2, i3);
                        o3 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o3).$init(i2);
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        if (i2 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o4 = o2;
                        o4 = bridge.Runtime.cast(o4, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                        i4 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o4).getFilter_id();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Map) o3).put(o4, o2);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    try {
                        o0 = api.m6.Result$o.a(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 19:
                    block = 21; continue;
                case 20:
                    o2 = api.m6.Result$o.e;
                    o0 = api.m6.Result$p.a(o0);
                    o0 = api.m6.Result$o.a(o0);
                case 21:
                    o2 = api.m6.Result$o.b(o0);
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    o0 = api.z0.Adaptation_N97.f;
                    o3 = ((api.java.lang.Throwable) o2).getMessage();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to batch-extract rules for ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o11);
                    o5 = " adapter: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o0).warn(o3, o2);
                    o0 = api.n6.L.h();
                case 24:
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.java.util.Map.class);
                    o14 = ((api.java.util.List) o1).iterator();
                case 25:
                    i0 = ((api.java.util.Iterator) o14).hasNext();
                    if (i0 == 0) { block = 43; continue; }
                case 26:
                    o0 = ((api.java.util.Iterator) o14).next();
                    o15 = o0;
                    o15 = bridge.Runtime.cast(o15, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                case 27:
                    try {
                        i0 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getId();
                        o0 = api.java.lang.Integer.valueOf(i0);
                        o0 = ((api.java.util.Map) o13).get(o0);
                        o0 = bridge.Runtime.cast(o0, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                        if (o0 == null) { block = 31; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 28:
                    try {
                        o0 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o0).getRules();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        o9 = o0;
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    try {
                        o0 = caughtError;
                        block = 42; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 31:
                    try {
                        i0 = 0;
                        o0 = null;
                        block = 29; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 32:
                    try {
                        if (o9 == null) { block = 40; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 33:
                    try {
                        i0 = ((api.java.lang.CharSequence) o9).length();
                        if (i0 != 0) { block = 35; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 34:
                    try {
                        block = 40; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 35:
                    try {
                        o0 = api.B1.Filter_N97_b4ffe63840.$allocate();
                        i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getId();
                        o3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getTitle();
                        o4 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getDescription();
                        o5 = "";
                        i6 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).is_enabled();
                        i7 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).is_trusted();
                        l16 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getLast_download_time();
                        o8 = api.java.lang.Long.valueOf(l16);
                        o1 = o0;
                        ((api.B1.Filter_N97_b4ffe63840) o1).$init(i2, o3, o4, o5, i6, i7, o8, o9);
                        i1 = ((api.B1.Filter_N97_b4ffe63840) o0).d();
                        o1 = api.java.lang.Integer.valueOf(i1);
                        o1 = api.n6.q.e(o1);
                        ((api.com.adguard.flm.FlmAdapter) o10).deleteCustomFilterLists(o1);
                        o9 = api.z0.Adaptation_N97.f;
                        i1 = ((api.B1.Filter_N97_b4ffe63840) o0).d();
                        o2 = ((api.B1.Filter_N97_b4ffe63840) o0).f();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Deleted ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o11);
                        ((api.java.lang.StringBuilder) o3).append(o12);
                        ((api.java.lang.StringBuilder) o3).append(i1);
                        o1 = " title=";
                        ((api.java.lang.StringBuilder) o3).append(o1);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.Logger) o9).debug(o1);
                        o2 = ((api.B1.Filter_N97_b4ffe63840) o0).b();
                        o1 = ((api.B1.Filter_N97_b4ffe63840) o0).e();
                        if (o1 == null) { block = 37; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 36:
                    try {
                        l3 = ((api.java.lang.Long) o1).longValue();
                        block = 38; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 37:
                    try {
                        l3 = api.java.lang.System.currentTimeMillis();
                        i1 = 1000;
                        l5 = (long) i1;
                        l3 = l3 / l5;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 38:
                    try {
                        i5 = ((api.B1.Filter_N97_b4ffe63840) o0).g();
                        i6 = ((api.B1.Filter_N97_b4ffe63840) o0).h();
                        o7 = ((api.B1.Filter_N97_b4ffe63840) o0).c();
                        o8 = ((api.B1.Filter_N97_b4ffe63840) o0).f();
                        o16 = ((api.B1.Filter_N97_b4ffe63840) o0).a();
                        o1 = arg1;
                        o10 = o9;
                        o9 = o16;
                        ((api.com.adguard.flm.FlmAdapter) o1).installCustomFilterFromString(o2, l3, i5, i6, o7, o8, o9);
                        i1 = ((api.B1.Filter_N97_b4ffe63840) o0).d();
                        o0 = ((api.B1.Filter_N97_b4ffe63840) o0).f();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Reinstalled ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o11);
                        o3 = " filter (old id=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o1 = ") title=";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o10).info(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 39:
                    try {
                        o10 = arg1;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 40:
                    try {
                        o0 = api.z0.Adaptation_N97.f;
                        i1 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getId();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Skipping ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o11);
                        ((api.java.lang.StringBuilder) o2).append(o12);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o1 = ": no rules found";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o0).warn(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 41:
                    block = 39; continue;
                case 42:
                    o1 = api.z0.Adaptation_N97.f;
                    i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o15).getId();
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to reinstall ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o11);
                    ((api.java.lang.StringBuilder) o4).append(o12);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.F2.Logger) o1).warn(o2, o0);
                    block = 39; continue;
                case 43:
                    return;
            }
        }
    }
}
