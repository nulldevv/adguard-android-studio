package lowered.y0;

/** y0.a */
public final class a {
    /** Ly0/a$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lm0/a; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y0.a$a) o0).$init(o1);
        api.y0.a.e = o0;
        o0 = api.F2.q.a;
        o1 = api.y0.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.y0.a.f = o0;
        return;
    }

    /** <init>(Lm0/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "appAdapterFactory";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.q3.a) self).$init(arg1);
        ((api.y0.a) self).d = arg1;
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y0.a) self).d;
                    o1 = "base";
                    o0 = ((api.m0.a) o0).b(o1);
                    o1 = api.h3.d.$allocate();
                    o2 = "filters_list_meta";
                    ((api.h3.d) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.r3.b) o0).c(o1, o2);
                    o1 = ((api.y0.a) self).g(o1);
                    o3 = api.h3.d.$allocate();
                    o4 = "filters_list";
                    ((api.h3.d) o3).$init(o4);
                    o3 = ((api.r3.b) o0).c(o3, o2);
                    o3 = ((api.y0.a) self).f(o3);
                    o4 = api.h3.d.$allocate();
                    o5 = "dns_filters_meta";
                    ((api.h3.d) o4).$init(o5);
                    o4 = ((api.r3.b) o0).c(o4, o2);
                    o4 = ((api.y0.a) self).g(o4);
                    o5 = api.h3.d.$allocate();
                    o6 = "dns_filters_list";
                    ((api.h3.d) o5).$init(o6);
                    o0 = ((api.r3.b) o0).c(o5, o2);
                    o0 = ((api.y0.a) self).f(o0);
                    i5 = ((api.java.util.Collection) o1).isEmpty();
                    i6 = 1;
                    i5 = i5 ^ i6;
                    if (i5 != 0) { block = 4; continue; }
                case 1:
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    i5 = i5 ^ i6;
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.y0.a.f;
                    o1 = "No old filter data to migrate";
                    ((api.F2.n) o0).info(o1);
                    ((api.y0.a) self).d();
                    o0 = api.q3.b$a.a;
                    return o0;
                case 4:
                    o5 = ((api.y0.a) self).d;
                    o7 = api.m0.f.Filters;
                    o5 = ((api.m0.a) o5).e(o7);
                    i7 = 0;
                    o7 = null;
                    if (o5 == null) { block = 8; continue; }
                case 5:
                    try {
                        o8 = ((api.k2.d) o5).i();
                        ((api.com.adguard.flm.FlmAdapter) o8).pullMetadata();
                        o8 = ((api.k2.d) o5).i();
                        ((api.y0.a) self).e(o8, o3, o1, i6);
                        o3 = ((api.k2.d) o5).f();
                        ((api.y0.a) self).e(o3, o0, o4, i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.k2.d) o5).close();
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    ((api.k2.d) o5).close();
                    throw (Throwable) o0;
                case 8:
                    o0 = ((api.y0.a) self).d;
                    o3 = api.m0.f.DnsFilters;
                    o0 = ((api.m0.a) o0).e(o3);
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    try {
                        o3 = ((api.k2.d) o0).f();
                        ((api.com.adguard.flm.FlmAdapter) o3).pullMetadata();
                        o3 = ((api.k2.d) o0).f();
                        o5 = api.java.lang.Integer.valueOf(i6);
                        o5 = api.n6.q.e(o5);
                        i8 = 2;
                        api.com.adguard.flm.FlmAdapter$DefaultImpls.forceUpdateFiltersByIds$default(o3, o5, i7, i8, o2);
                        o2 = ((api.k2.d) o0).f();
                        o3 = api.java.lang.Integer.valueOf(i6);
                        o3 = api.n6.q.e(o3);
                        ((api.com.adguard.flm.FlmAdapter) o2).enableFilterLists(o3, i6);
                        o2 = api.y0.a.f;
                        o3 = "DNS preset filter initialized with rules";
                        ((api.F2.n) o2).info(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    ((api.k2.d) o0).close();
                    block = 12; continue;
                case 11:
                    o1 = caughtError;
                    ((api.k2.d) o0).close();
                    throw (Throwable) o1;
                case 12:
                    o0 = "enabled_ids";
                    o2 = "standard";
                    ((api.y0.a) self).h(o1, o0, o2);
                    o0 = "dns_enabled_ids";
                    o1 = "DNS";
                    ((api.y0.a) self).h(o4, o0, o1);
                    ((api.y0.a) self).d();
                    o0 = api.q3.b$a.a;
                    return o0;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.y0.a) self).d;
        o1 = "flm_bootstrap";
        o0 = ((api.m0.a) o0).b(o1);
        o1 = api.h3.d.$allocate();
        o2 = "initialized";
        ((api.h3.d) o1).$init(o2);
        o2 = api.java.lang.Boolean.TRUE;
        ((api.r3.b) o0).q(o1, o2);
        return;
    }

    /** e(Lcom/adguard/flm/FlmAdapter;Ljava/util/List;Ljava/util/List;Z)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i15 = 0, i16 = 0;
        long l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.y0.a$c.class);
                    i3 = ((api.y0.a$c) o3).b();
                    i4 = 10000;
                    if (i3 < i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 4:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = 10;
                    o2 = arg2;
                    i1 = api.n6.q.x(o2, i1);
                    i1 = api.n6.L.d(i1);
                    i3 = 16;
                    i1 = api.H6.l.c(i1, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i1);
                    o1 = ((api.java.lang.Iterable) arg2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.y0.a$b.class);
                    i4 = ((api.y0.a$b) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Map) o3).put(o4, o2);
                    block = 7; continue;
                case 9:
                    o2 = self;
                    o1 = ((api.y0.a) o2).d;
                    o1 = ((api.q3.g) o1).d();
                    o4 = ((api.o3.a) o1).q();
                    o5 = "files";
                    o4 = ((api.o3.c) o4).b(o5);
                    if (arg4 == 0) { block = 11; continue; }
                case 10:
                    o5 = "filters";
                    block = 12; continue;
                case 11:
                    o5 = "dns_filters";
                case 12:
                    o4 = ((api.o3.c) o4).b(o5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 40; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.y0.a$c.class);
                    i6 = ((api.y0.a$c) o5).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o3).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.y0.a$b.class);
                    i7 = ((api.y0.a$c) o5).b();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "filter_";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(i7);
                    o7 = ".txt";
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    o7 = ((api.o3.c) o4).b(o7);
                    o7 = ((api.o3.a) o1).g(o7);
                    i8 = 0;
                    o8 = null;
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o9 = ((api.y0.a$b) o6).d();
                    block = 17; continue;
                case 16:
                    o9 = o8;
                case 17:
                    o10 = "";
                    if (o9 != null) { block = 19; continue; }
                case 18:
                    o12 = o10;
                    block = 20; continue;
                case 19:
                    o12 = o9;
                case 20:
                    if (o7 == null) { block = 22; continue; }
                case 21:
                    i9 = ((api.java.lang.CharSequence) o7).length();
                    if (i9 != 0) { block = 25; continue; }
                case 22:
                    i9 = api.V7.o.y(o12);
                    if (i9 == 0) { block = 24; continue; }
                case 23:
                    o6 = api.y0.a.f;
                    i5 = ((api.y0.a$c) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Skipping custom filter id=";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = ": neither rules on disk nor a subscription URL";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.n) o6).warn(o5);
                    block = 13; continue;
                case 24:
                    o9 = api.y0.a.f;
                    i11 = ((api.y0.a$c) o5).b();
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    o14 = "Custom filter id=";
                    ((api.java.lang.StringBuilder) o13).append(o14);
                    ((api.java.lang.StringBuilder) o13).append(i11);
                    o11 = " has no rules on disk, keeping it by its subscription URL";
                    ((api.java.lang.StringBuilder) o13).append(o11);
                    o11 = ((api.java.lang.StringBuilder) o13).$toString();
                    ((api.F2.n) o9).warn(o11);
                case 25:
                    i15 = ((api.y0.a$c) o5).a();
                    i16 = ((api.y0.a$c) o5).c();
                    if (o7 != null) { block = 27; continue; }
                case 26:
                    o17 = o10;
                    block = 28; continue;
                case 27:
                    o17 = o7;
                case 28:
                    if (o6 == null) { block = 30; continue; }
                case 29:
                    o7 = ((api.y0.a$b) o6).c();
                    o18 = o7;
                    block = 31; continue;
                case 30:
                    o18 = o8;
                case 31:
                    if (o6 == null) { block = 33; continue; }
                case 32:
                    o7 = ((api.y0.a$b) o6).a();
                    o19 = o7;
                    block = 34; continue;
                case 33:
                    o19 = o8;
                case 34:
                    l13 = 0L;
                    o11 = arg1;
                    ((api.com.adguard.flm.FlmAdapter) o11).installCustomFilterFromString(o12, l13, i15, i16, o17, o18, o19);
                    o7 = api.y0.a.f;
                    if (arg4 == 0) { block = 36; continue; }
                case 35:
                    o9 = "CL";
                    block = 37; continue;
                case 36:
                    o9 = "DNS";
                case 37:
                    i5 = ((api.y0.a$c) o5).b();
                    if (o6 == null) { block = 39; continue; }
                case 38:
                    o8 = ((api.y0.a$b) o6).c();
                case 39:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o10 = "Migrated custom ";
                    ((api.java.lang.StringBuilder) o6).append(o10);
                    ((api.java.lang.StringBuilder) o6).append(o9);
                    o9 = " filter id=";
                    ((api.java.lang.StringBuilder) o6).append(o9);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " name=";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o7).info(o5);
                    block = 13; continue;
                case 40:
                    return;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "subscriptionUrl";
                    o1 = "description";
                    o2 = "name";
                    if (arg1 == null) { block = 29; continue; }
                case 1:
                    i3 = ((api.java.lang.CharSequence) arg1).length();
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    block = 29; continue;
                case 3:
                    try {
                        o3 = api.org.json.JSONArray.$allocate();
                        ((api.org.json.JSONArray) o3).$init(arg1);
                        iA1 = ((api.org.json.JSONArray) o3).length();
                        i4 = 0;
                        o4 = null;
                        arg1 = api.H6.l.o(i4, iA1);
                        o4 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o4).$init();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i5 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i5 == 0) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o5 = arg1;
                        o5 = bridge.Runtime.cast(o5, api.n6.I.class);
                        i5 = ((api.n6.I) o5).nextInt();
                        o5 = ((api.org.json.JSONArray) o3).optJSONObject(i5);
                        i6 = 0;
                        o6 = null;
                        if (o5 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        api.kotlin.jvm.internal.p.c(o5);
                        o7 = api.y0.a$b.$allocate();
                        o8 = "id";
                        i9 = -1;
                        i8 = ((api.org.json.JSONObject) o5).optInt(o8, i9);
                        i9 = ((api.org.json.JSONObject) o5).has(o2);
                        if (i9 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i9 = ((api.org.json.JSONObject) o5).isNull(o2);
                        if (i9 != 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o9 = ((api.org.json.JSONObject) o5).getString(o2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o9 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        i10 = ((api.org.json.JSONObject) o5).has(o1);
                        if (i10 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        i10 = ((api.org.json.JSONObject) o5).isNull(o1);
                        if (i10 != 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o10 = ((api.org.json.JSONObject) o5).getString(o1);
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        o10 = o6;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        i11 = ((api.org.json.JSONObject) o5).has(o0);
                        if (i11 == 0) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i11 = ((api.org.json.JSONObject) o5).isNull(o0);
                        if (i11 != 0) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        o6 = ((api.org.json.JSONObject) o5).getString(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        ((api.y0.a$b) o7).$init(i8, o9, o10, o6);
                        o6 = o7;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        if (o6 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        ((api.java.util.Collection) o4).add(o6);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        arg1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) arg1).$init();
                        o0 = ((api.java.lang.Iterable) o4).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 28; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.y0.a$b.class);
                        i2 = ((api.y0.a$b) o2).b();
                        if (i2 < 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        ((api.java.util.Collection) arg1).add(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    block = 23; continue;
                case 27:
                    o0 = api.y0.a.f;
                    o1 = "Failed to parse filters list JSON";
                    ((api.F2.n) o0).error(o1, arg1);
                    arg1 = api.n6.q.m();
                case 28:
                    return arg1;
                case 29:
                    arg1 = api.n6.q.m();
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 18; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 18; continue;
                case 3:
                    try {
                        o0 = api.org.json.JSONArray.$allocate();
                        ((api.org.json.JSONArray) o0).$init(arg1);
                        iA1 = ((api.org.json.JSONArray) o0).length();
                        i1 = 0;
                        o1 = null;
                        arg1 = api.H6.l.o(i1, iA1);
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i3 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i3 == 0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o3 = arg1;
                        o3 = bridge.Runtime.cast(o3, api.n6.I.class);
                        i3 = ((api.n6.I) o3).nextInt();
                        o3 = ((api.org.json.JSONArray) o0).optJSONObject(i3);
                        if (o3 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        i3 = 0;
                        o3 = null;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        api.kotlin.jvm.internal.p.c(o3);
                        o4 = api.y0.a$c.$allocate();
                        o5 = "id";
                        i6 = -1;
                        i5 = ((api.org.json.JSONObject) o3).optInt(o5, i6);
                        o6 = "enabled";
                        i6 = ((api.org.json.JSONObject) o3).optBoolean(o6, i1);
                        o7 = "trusted";
                        i3 = ((api.org.json.JSONObject) o3).optBoolean(o7, i1);
                        ((api.y0.a$c) o4).$init(i5, i6, i3);
                        o3 = o4;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        if (o3 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        ((api.java.util.Collection) o2).add(o3);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) arg1).$init();
                        o0 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.y0.a$c.class);
                        i2 = ((api.y0.a$c) o2).b();
                        if (i2 < 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        ((api.java.util.Collection) arg1).add(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    block = 12; continue;
                case 16:
                    o0 = api.y0.a.f;
                    o1 = "Failed to parse filter meta JSON";
                    ((api.F2.n) o0).error(o1, arg1);
                    arg1 = api.n6.q.m();
                case 17:
                    return arg1;
                case 18:
                    arg1 = api.n6.q.m();
                    return arg1;
            }
        }
    }

    /** h(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.y0.a$c.class);
                    i3 = ((api.y0.a$c) o2).b();
                    i4 = 1;
                    if (i4 > i3) { block = 1; continue; }
                case 3:
                    i4 = 10000;
                    if (i3 >= i4) { block = 1; continue; }
                case 4:
                    i2 = ((api.y0.a$c) o2).a();
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 6:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o0, i1);
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.y0.a$c.class);
                    i1 = ((api.y0.a$c) o1).b();
                    o1 = api.java.lang.String.valueOf$2(i1);
                    ((api.java.util.Collection) arg1).add(o1);
                    block = 7; continue;
                case 9:
                    arg1 = api.n6.q.d1(arg1);
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o0 = api.y0.a.f;
                    i1 = ((api.java.util.Set) arg1).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Staging ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " enabled ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    arg3 = " preset filter IDs";
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o0).info(arg3);
                    arg3 = ((api.y0.a) self).d;
                    o0 = "flm_staged_filter_states";
                    arg3 = ((api.m0.a) arg3).b(o0);
                    o0 = api.h3.d.$allocate();
                    ((api.h3.d) o0).$init(arg2);
                    ((api.r3.b) arg3).f(o0, arg1);
                    return;
            }
        }
    }
}
