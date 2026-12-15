package lowered.K2;

/** DnsProvidersParser.kt (K2.a) */
public final class DnsProvidersParser {
    /** LK2/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.K2.DnsProvidersParser.$allocate();
        ((api.K2.DnsProvidersParser) o0).$init();
        api.K2.DnsProvidersParser.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LK2/a;LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.DnsProvidersParser) arg1).g(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** b(LK2/a;LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.DnsProvidersParser) arg1).h(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** c(LK2/a;LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.DnsProvidersParser) arg1).i(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** d(LK2/a;LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.K2.DnsProvidersParser) arg1).j(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** e(LK2/a$a;LK2/a$d;Ljava/lang/String;)LL2/d; */
    public static Object e(Object self, Object featureJson, Object localizations, Object featureType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.K2.DnsProvidersParser$i.$allocate();
        ((api.K2.DnsProvidersParser$i) o0).$init(localizations, featureType, featureJson);
        o1 = api.K2.DnsProvidersParser$h.$allocate();
        ((api.K2.DnsProvidersParser$h) o1).$init(localizations, featureType, featureJson);
        localizations = api.L2.Feature.$allocate();
        featureJson = ((api.K2.DnsProvidersParser$a) featureJson).b();
        ((api.L2.Feature) localizations).$init(o0, o1, featureJson, featureType);
        return localizations;
    }

    /** f(LK2/a$e;LK2/a$d;Ljava/util/Map;LK2/b;)LL2/a; */
    public static Object f(Object self, Object providerJson, Object localizations, Object featureMap, Object resolver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i6 = 0, i8 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = providerJson;
                    o1 = localizations;
                    o2 = api.K2.DnsProvidersParser$k.$allocate();
                    ((api.K2.DnsProvidersParser$k) o2).$init(o1, o0);
                    o3 = api.K2.DnsProvidersParser$j.$allocate();
                    ((api.K2.DnsProvidersParser$j) o3).$init(o1, o0);
                    o4 = ((api.K2.DnsProvidersParser$e) providerJson).f();
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.n6.q.x(o4, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 10; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.K2.DnsProvidersParser$g.class);
                    o7 = ((api.K2.DnsProvidersParser$g) o6).a();
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 3:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 9; continue; }
                case 4:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o14 = featureMap;
                    o9 = ((api.java.util.Map) o14).get(o8);
                    o9 = bridge.Runtime.cast(o9, api.K2.DnsProvidersParser$a.class);
                    if (o9 == null) { block = 6; continue; }
                case 5:
                    o10 = api.K2.DnsProvidersParser.a;
                    o8 = ((api.K2.DnsProvidersParser) o10).e(o9, o1, o8);
                    block = 7; continue;
                case 6:
                    i8 = 0;
                    o8 = null;
                case 7:
                    if (o8 == null) { block = 3; continue; }
                case 8:
                    ((api.java.util.Collection) o13).add(o8);
                    block = 3; continue;
                case 9:
                    o14 = featureMap;
                    o7 = api.L2.FeaturedDnsServer.$allocate();
                    o9 = ((api.K2.DnsProvidersParser$g) o6).e();
                    o10 = ((api.K2.DnsProvidersParser$g) o6).c();
                    i11 = ((api.K2.DnsProvidersParser$g) o6).b();
                    o6 = ((api.K2.DnsProvidersParser$g) o6).d();
                    o15 = resolver;
                    o12 = ((api.K2.DnsServersDataResolver) o15).a(o6);
                    o8 = o7;
                    ((api.L2.FeaturedDnsServer) o8).$init(o9, o10, i11, o12, o13);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 1; continue;
                case 10:
                    o7 = api.L2.DnsProvider.$allocate();
                    i4 = ((api.K2.DnsProvidersParser$e) providerJson).e();
                    o6 = ((api.K2.DnsProvidersParser$e) providerJson).b();
                    o8 = ((api.K2.DnsProvidersParser$e) providerJson).c();
                    o0 = o7;
                    o1 = o2;
                    o2 = o3;
                    o3 = o5;
                    o5 = o6;
                    o6 = o8;
                    ((api.L2.DnsProvider) o0).$init(o1, o2, o3, i4, o5, o6);
                    return o7;
            }
        }
    }

    /** g(LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object localizations, Object featureType, Object locale, Object localeWithCountryCode) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    localizations = ((api.K2.DnsProvidersParser$d) localizations).a();
                    localizations = ((api.java.util.Map) localizations).get(featureType);
                    localizations = bridge.Runtime.cast(localizations, api.java.util.Map.class);
                    iA2 = 0;
                    featureType = null;
                    if (localizations == null) { block = 7; continue; }
                case 1:
                    localeWithCountryCode = ((api.java.util.Map) localizations).get(localeWithCountryCode);
                    localeWithCountryCode = bridge.Runtime.cast(localeWithCountryCode, api.K2.DnsProvidersParser$c.class);
                    if (localeWithCountryCode == null) { block = 5; continue; }
                case 2:
                    localeWithCountryCode = ((api.K2.DnsProvidersParser$c) localeWithCountryCode).a();
                    if (localeWithCountryCode != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    featureType = localeWithCountryCode;
                    block = 7; continue;
                case 5:
                    localizations = ((api.java.util.Map) localizations).get(locale);
                    localizations = bridge.Runtime.cast(localizations, api.K2.DnsProvidersParser$c.class);
                    if (localizations == null) { block = 7; continue; }
                case 6:
                    featureType = ((api.K2.DnsProvidersParser$c) localizations).a();
                case 7:
                    return featureType;
            }
        }
    }

    /** h(LK2/a$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object localizations, Object featureType, Object locale, Object localeWithCountryCode) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    localizations = ((api.K2.DnsProvidersParser$d) localizations).a();
                    localizations = ((api.java.util.Map) localizations).get(featureType);
                    localizations = bridge.Runtime.cast(localizations, api.java.util.Map.class);
                    iA2 = 0;
                    featureType = null;
                    if (localizations == null) { block = 7; continue; }
                case 1:
                    localeWithCountryCode = ((api.java.util.Map) localizations).get(localeWithCountryCode);
                    localeWithCountryCode = bridge.Runtime.cast(localeWithCountryCode, api.K2.DnsProvidersParser$c.class);
                    if (localeWithCountryCode == null) { block = 5; continue; }
                case 2:
                    localeWithCountryCode = ((api.K2.DnsProvidersParser$c) localeWithCountryCode).b();
                    if (localeWithCountryCode != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    featureType = localeWithCountryCode;
                    block = 7; continue;
                case 5:
                    localizations = ((api.java.util.Map) localizations).get(locale);
                    localizations = bridge.Runtime.cast(localizations, api.K2.DnsProvidersParser$c.class);
                    if (localizations == null) { block = 7; continue; }
                case 6:
                    featureType = ((api.K2.DnsProvidersParser$c) localizations).b();
                case 7:
                    return featureType;
            }
        }
    }

    /** i(LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object localizations, int providerId, Object locale, Object localeWithCountryCode) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    localizations = ((api.K2.DnsProvidersParser$d) localizations).b();
                    oA2 = api.java.lang.Integer.valueOf(providerId);
                    localizations = ((api.java.util.Map) localizations).get(oA2);
                    localizations = bridge.Runtime.cast(localizations, api.java.util.Map.class);
                    providerId = 0;
                    oA2 = null;
                    if (localizations == null) { block = 7; continue; }
                case 1:
                    localeWithCountryCode = ((api.java.util.Map) localizations).get(localeWithCountryCode);
                    localeWithCountryCode = bridge.Runtime.cast(localeWithCountryCode, api.K2.DnsProvidersParser$c.class);
                    if (localeWithCountryCode == null) { block = 5; continue; }
                case 2:
                    localeWithCountryCode = ((api.K2.DnsProvidersParser$c) localeWithCountryCode).a();
                    if (localeWithCountryCode != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA2 = localeWithCountryCode;
                    block = 7; continue;
                case 5:
                    localizations = ((api.java.util.Map) localizations).get(locale);
                    localizations = bridge.Runtime.cast(localizations, api.K2.DnsProvidersParser$c.class);
                    if (localizations == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.K2.DnsProvidersParser$c) localizations).a();
                case 7:
                    return oA2;
            }
        }
    }

    /** j(LK2/a$d;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object localizations, int providerId, Object locale, Object localeWithCountryCode) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    localizations = ((api.K2.DnsProvidersParser$d) localizations).b();
                    oA2 = api.java.lang.Integer.valueOf(providerId);
                    localizations = ((api.java.util.Map) localizations).get(oA2);
                    localizations = bridge.Runtime.cast(localizations, api.java.util.Map.class);
                    providerId = 0;
                    oA2 = null;
                    if (localizations == null) { block = 7; continue; }
                case 1:
                    localeWithCountryCode = ((api.java.util.Map) localizations).get(localeWithCountryCode);
                    localeWithCountryCode = bridge.Runtime.cast(localeWithCountryCode, api.K2.DnsProvidersParser$c.class);
                    if (localeWithCountryCode == null) { block = 5; continue; }
                case 2:
                    localeWithCountryCode = ((api.K2.DnsProvidersParser$c) localeWithCountryCode).b();
                    if (localeWithCountryCode != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    oA2 = localeWithCountryCode;
                    block = 7; continue;
                case 5:
                    localizations = ((api.java.util.Map) localizations).get(locale);
                    localizations = bridge.Runtime.cast(localizations, api.K2.DnsProvidersParser$c.class);
                    if (localizations == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.K2.DnsProvidersParser$c) localizations).b();
                case 7:
                    return oA2;
            }
        }
    }

    /** k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LK2/b;La3/c;)Ljava/util/List; */
    public static Object k(Object self, Object providersJson, Object localizationsJson, Object featuresJson, Object resolver, Object jsonSerializer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "providersJson";
                    api.kotlin.jvm.internal.Intrinsics.f(providersJson, o0);
                    o0 = "localizationsJson";
                    api.kotlin.jvm.internal.Intrinsics.f(localizationsJson, o0);
                    o0 = "featuresJson";
                    api.kotlin.jvm.internal.Intrinsics.f(featuresJson, o0);
                    o0 = "resolver";
                    api.kotlin.jvm.internal.Intrinsics.f(resolver, o0);
                    o0 = "jsonSerializer";
                    api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
                    o0 = api.d3.ListDeserializer.$allocate();
                    o1 = api.K2.DnsProvidersParser$e.g;
                    ((api.d3.ListDeserializer) o0).$init(o1);
                    providersJson = ((api.a3.JsonSerializer) jsonSerializer).a(providersJson, o0);
                    providersJson = bridge.Runtime.cast(providersJson, api.java.util.List.class);
                    if (providersJson != null) { block = 2; continue; }
                case 1:
                    providersJson = api.n6.q.m();
                    return providersJson;
                case 2:
                    o0 = api.K2.DnsProvidersParser$d.c;
                    localizationsJson = ((api.a3.JsonSerializer) jsonSerializer).a(localizationsJson, o0);
                    localizationsJson = bridge.Runtime.cast(localizationsJson, api.K2.DnsProvidersParser$d.class);
                    if (localizationsJson != null) { block = 4; continue; }
                case 3:
                    providersJson = api.n6.q.m();
                    return providersJson;
                case 4:
                    o0 = api.d3.ListDeserializer.$allocate();
                    o1 = api.K2.DnsProvidersParser$a.e;
                    ((api.d3.ListDeserializer) o0).$init(o1);
                    featuresJson = ((api.a3.JsonSerializer) jsonSerializer).a(featuresJson, o0);
                    featuresJson = bridge.Runtime.cast(featuresJson, api.java.util.List.class);
                    if (featuresJson != null) { block = 6; continue; }
                case 5:
                    providersJson = api.n6.q.m();
                    return providersJson;
                case 6:
                    iA5 = 10;
                    i0 = api.n6.q.x(featuresJson, iA5);
                    i0 = api.n6.L.d(i0);
                    i1 = 16;
                    i0 = api.H6.l.c(i0, i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init(i0);
                    featuresJson = ((api.java.lang.Iterable) featuresJson).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) featuresJson).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) featuresJson).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.K2.DnsProvidersParser$a.class);
                    o2 = ((api.K2.DnsProvidersParser$a) o2).d();
                    ((api.java.util.Map) o1).put(o2, o0);
                    block = 7; continue;
                case 9:
                    featuresJson = api.java.util.ArrayList.$allocate();
                    iA5 = api.n6.q.x(providersJson, iA5);
                    ((api.java.util.ArrayList) featuresJson).$init(iA5);
                    providersJson = ((api.java.lang.Iterable) providersJson).iterator();
                case 10:
                    iA5 = ((api.java.util.Iterator) providersJson).hasNext();
                    if (iA5 == 0) { block = 12; continue; }
                case 11:
                    jsonSerializer = ((api.java.util.Iterator) providersJson).next();
                    jsonSerializer = bridge.Runtime.cast(jsonSerializer, api.K2.DnsProvidersParser$e.class);
                    o0 = api.K2.DnsProvidersParser.a;
                    jsonSerializer = ((api.K2.DnsProvidersParser) o0).f(jsonSerializer, localizationsJson, o1, resolver);
                    ((api.java.util.Collection) featuresJson).add(jsonSerializer);
                    block = 10; continue;
                case 12:
                    providersJson = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) providersJson).$init();
                    localizationsJson = ((api.java.lang.Iterable) featuresJson).iterator();
                case 13:
                    iA3 = ((api.java.util.Iterator) localizationsJson).hasNext();
                    if (iA3 == 0) { block = 16; continue; }
                case 14:
                    featuresJson = ((api.java.util.Iterator) localizationsJson).next();
                    resolver = featuresJson;
                    resolver = bridge.Runtime.cast(resolver, api.L2.DnsProvider.class);
                    resolver = ((api.L2.DnsProvider) resolver).getServers();
                    iA4 = api.A2.CollectionExtensions.a(resolver);
                    if (iA4 == 0) { block = 13; continue; }
                case 15:
                    ((api.java.util.Collection) providersJson).add(featuresJson);
                    block = 13; continue;
                case 16:
                    return providersJson;
            }
        }
    }
}
