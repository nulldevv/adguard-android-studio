package lowered.M;

/** ImpExDataConverterImpl.kt (M.c) */
public final class ImpExDataConverterImpl {
    /** La3/c; */
    public Object jsonSerializer;

    /** <init>(La3/c;)V */
    public static void initialize(Object self, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M.ImpExDataConverterImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object self, Object dnsFilters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = dnsFilters;
                    o1 = "dnsFilters";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) dnsFilters).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.g1.DnsFilterWithMeta.class);
                    o3 = api.P.DnsFilterImpExEntry.$allocate();
                    o15 = api.P.DnsFilterMetaImpExEntry.$allocate();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    i5 = ((api.h1.Filter) o4).getId();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    i6 = ((api.h1.Filter) o4).getDisplayOrder();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o7 = ((api.h1.Filter) o4).getName();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o8 = ((api.h1.Filter) o4).getDescription();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o9 = ((api.h1.Filter) o4).getVersion();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o4 = ((api.h1.Filter) o4).getGroup();
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.lang.Enum) o4).name();
                case 4:
                    o10 = o4;
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                    block = 4; continue;
                case 6:
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o11 = ((api.h1.Filter) o4).getSubscriptionUrl();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o12 = ((api.h1.Filter) o4).getHomepage();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o13 = ((api.h1.Filter) o4).getTags();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).a();
                    o14 = ((api.h1.Filter) o4).getLastTimeDownloaded();
                    o4 = ((api.g1.DnsFilterWithMeta) o2).c();
                    i4 = ((api.g1.DnsFilterMeta) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    dnsFilters = o0;
                    o0 = o15;
                    o15 = o16;
                    ((api.P.DnsFilterMetaImpExEntry) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    o4 = api.M.ImpExArchivePaths.a;
                    i2 = ((api.g1.DnsFilterWithMeta) o2).b();
                    o2 = ((api.M.ImpExArchivePaths) o4).a(i2);
                    ((api.P.DnsFilterImpExEntry) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = dnsFilters;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** b(Ljava/util/List;)Ljava/util/List; */
    public static Object b(Object self, Object filters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = filters;
                    o1 = "filters";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) filters).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.h1.FilterWithMeta.class);
                    o3 = api.R.FilterImpExEntry.$allocate();
                    o15 = api.R.FilterMetaImpExEntry.$allocate();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    i5 = ((api.h1.Filter) o4).getId();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    i6 = ((api.h1.Filter) o4).getDisplayOrder();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o7 = ((api.h1.Filter) o4).getName();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o8 = ((api.h1.Filter) o4).getDescription();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o9 = ((api.h1.Filter) o4).getVersion();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o4 = ((api.h1.Filter) o4).getGroup();
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.lang.Enum) o4).name();
                case 4:
                    o10 = o4;
                    block = 6; continue;
                case 5:
                    i4 = 0;
                    o4 = null;
                    block = 4; continue;
                case 6:
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o11 = ((api.h1.Filter) o4).getSubscriptionUrl();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o12 = ((api.h1.Filter) o4).getHomepage();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o13 = ((api.h1.Filter) o4).getTags();
                    o4 = ((api.h1.FilterWithMeta) o2).a();
                    o14 = ((api.h1.Filter) o4).getLastTimeDownloaded();
                    o4 = ((api.h1.FilterWithMeta) o2).c();
                    i4 = ((api.h1.FilterMeta) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = ((api.h1.FilterWithMeta) o2).c();
                    i4 = ((api.h1.FilterMeta) o4).c();
                    o17 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    filters = o0;
                    o0 = o15;
                    o15 = o16;
                    o16 = o17;
                    ((api.R.FilterMetaImpExEntry) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    o4 = api.M.ImpExArchivePaths.a;
                    i2 = ((api.h1.FilterWithMeta) o2).b();
                    o2 = ((api.M.ImpExArchivePaths) o4).b(i2);
                    ((api.R.FilterImpExEntry) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = filters;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** c(Ljava/util/List;)Ljava/util/List; */
    public static Object c(Object self, Object namedExtensionList) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i5 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "namedExtensionList";
                    api.kotlin.jvm.internal.Intrinsics.f(namedExtensionList, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(namedExtensionList, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    namedExtensionList = ((api.java.lang.Iterable) namedExtensionList).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) namedExtensionList).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) namedExtensionList).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.A.Extension.class);
                    o1 = ((api.m6.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.Q.ExtensionImpExEntry.$allocate();
                    o4 = api.Q.ExtensionMetaImpExEntry.$allocate();
                    i5 = ((api.A.Extension) o2).b();
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    o6 = ((api.A.Extension) o2).g();
                    l7 = ((api.A.Extension) o2).c();
                    o7 = api.java.lang.Long.valueOf(l7);
                    ((api.Q.ExtensionMetaImpExEntry) o4).$init(o1, o5, o6, o7);
                    o5 = api.M.ImpExArchivePaths.a;
                    o6 = ((api.M.ImpExArchivePaths) o5).c(o1);
                    o1 = ((api.M.ImpExArchivePaths) o5).d(o1);
                    ((api.Q.ExtensionImpExEntry) o3).$init(o4, o6, o1);
                    o1 = api.m6.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
