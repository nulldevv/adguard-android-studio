package lowered.Q;

/** ImpExDataConverterImpl.kt (Q.c) */
public final class ImpExDataConverterImpl {
    /** LX3/c; */
    public Object jsonSerializer;

    /** <init>(LX3/c;)V */
    public static void initialize(Object self, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Q.ImpExDataConverterImpl) self).jsonSerializer = jsonSerializer;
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
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) dnsFilters).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    o3 = api.T.DnsFilterImpExEntry.$allocate();
                    o15 = api.T.DnsFilterMetaImpExEntry.$allocate();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    i5 = ((api.p1.Filter) o4).getId();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    i6 = ((api.p1.Filter) o4).getDisplayOrder();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o7 = ((api.p1.Filter) o4).getName();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o8 = ((api.p1.Filter) o4).getDescription();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o9 = ((api.p1.Filter) o4).getVersion();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o4 = ((api.p1.Filter) o4).getGroup();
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
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o11 = ((api.p1.Filter) o4).getSubscriptionUrl();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o12 = ((api.p1.Filter) o4).getHomepage();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o13 = ((api.p1.Filter) o4).getTags();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).a();
                    o14 = ((api.p1.Filter) o4).getLastTimeDownloaded();
                    o4 = ((api.o1.DnsFilterWithMeta) o2).c();
                    i4 = ((api.o1.DnsFilterMeta) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    dnsFilters = o0;
                    o0 = o15;
                    o15 = o16;
                    ((api.T.DnsFilterMetaImpExEntry) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
                    o4 = api.Q.ImpExArchivePaths.a;
                    i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                    o2 = ((api.Q.ImpExArchivePaths) o4).a(i2);
                    ((api.T.DnsFilterImpExEntry) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = dnsFilters;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** b(Lz1/g;Ljava/lang/String;Ljava/lang/String;)LC/a; */
    public static Object b(Object self, Object info, Object sourceContent, Object metaContent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0;
        long l7 = 0L;
        o0 = "info";
        api.kotlin.jvm.internal.Intrinsics.g(info, o0);
        o0 = "sourceContent";
        api.kotlin.jvm.internal.Intrinsics.g(sourceContent, o0);
        o0 = "metaContent";
        api.kotlin.jvm.internal.Intrinsics.g(metaContent, o0);
        o1 = api.C.Extension.n;
        o2 = ((api.Q.ImpExDataConverterImpl) self).jsonSerializer;
        o3 = ((api.z1.ExtensionInfo) info).f();
        i4 = ((api.z1.ExtensionInfo) info).a();
        l7 = ((api.z1.ExtensionInfo) info).b();
        o5 = sourceContent;
        o6 = metaContent;
        info = ((api.C.Extension$a) o1).b(o2, o3, i4, o5, o6, l7);
        return info;
    }

    /** c(Ljava/util/List;)Ljava/util/List; */
    public static Object c(Object self, Object filters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = filters;
                    o1 = "filters";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) filters).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).a();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    o3 = api.V.FilterImpExEntry.$allocate();
                    o15 = api.V.FilterMetaImpExEntry.$allocate();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    i5 = ((api.p1.Filter) o4).getId();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    i6 = ((api.p1.Filter) o4).getDisplayOrder();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o7 = ((api.p1.Filter) o4).getName();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o8 = ((api.p1.Filter) o4).getDescription();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o9 = ((api.p1.Filter) o4).getVersion();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o4 = ((api.p1.Filter) o4).getGroup();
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
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o11 = ((api.p1.Filter) o4).getSubscriptionUrl();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o12 = ((api.p1.Filter) o4).getHomepage();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o13 = ((api.p1.Filter) o4).getTags();
                    o4 = ((api.p1.FilterWithMeta) o2).a();
                    o14 = ((api.p1.Filter) o4).getLastTimeDownloaded();
                    o4 = ((api.p1.FilterWithMeta) o2).c();
                    i4 = ((api.p1.FilterMeta) o4).a();
                    o16 = api.java.lang.Boolean.valueOf(i4);
                    o4 = ((api.p1.FilterWithMeta) o2).c();
                    i4 = ((api.p1.FilterMeta) o4).c();
                    o17 = api.java.lang.Boolean.valueOf(i4);
                    o4 = o15;
                    filters = o0;
                    o0 = o15;
                    o15 = o16;
                    o16 = o17;
                    ((api.V.FilterMetaImpExEntry) o4).$init(i5, i6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
                    o4 = api.Q.ImpExArchivePaths.a;
                    i2 = ((api.p1.FilterWithMeta) o2).b();
                    o2 = ((api.Q.ImpExArchivePaths) o4).b(i2);
                    ((api.V.FilterImpExEntry) o3).$init(o0, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    o0 = filters;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** d(Ljava/util/List;)Ljava/util/List; */
    public static Object d(Object self, Object namedExtensionList) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i5 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "namedExtensionList";
                    api.kotlin.jvm.internal.Intrinsics.g(namedExtensionList, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(namedExtensionList, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    namedExtensionList = ((api.java.lang.Iterable) namedExtensionList).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) namedExtensionList).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) namedExtensionList).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.U.ExtensionImpExEntry.$allocate();
                    o4 = api.U.ExtensionMetaImpExEntry.$allocate();
                    i5 = ((api.C.Extension) o2).b();
                    o5 = api.java.lang.Boolean.valueOf(i5);
                    o6 = ((api.C.Extension) o2).g();
                    l7 = ((api.C.Extension) o2).c();
                    o7 = api.java.lang.Long.valueOf(l7);
                    ((api.U.ExtensionMetaImpExEntry) o4).$init(o1, o5, o6, o7);
                    o5 = api.Q.ImpExArchivePaths.a;
                    o6 = ((api.Q.ImpExArchivePaths) o5).c(o1);
                    o1 = ((api.Q.ImpExArchivePaths) o5).d(o1);
                    ((api.U.ExtensionImpExEntry) o3).$init(o4, o6, o1);
                    o1 = api.e7.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
