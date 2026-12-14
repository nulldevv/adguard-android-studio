package lowered.E;

/** E.c */
public final class c {
    /** LE/c$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Landroid/content/Context; */
    public Object a;
    /** Lf3/f; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E.c$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E.c$a) o0).$init(o1);
        api.E.c.c = o0;
        o0 = api.C3.q.a;
        o1 = api.E.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.E.c.d = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lf3/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "env";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E.c) self).a = arg1;
        ((api.E.c) self).b = arg2;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.E.c) self).a;
                        o1 = "flm_bootstrap";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                        o1 = "initialized";
                        i1 = ((api.android.content.SharedPreferences) o0).getBoolean(o1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o1 = api.E.c.d;
                        o2 = "FlmBootstrap: first launch, initializing preset filters";
                        ((api.C3.n) o1).debug(o2);
                        o2 = api.java.io.File.$allocate();
                        o3 = ((api.E.c) self).a;
                        o3 = ((api.android.content.Context) o3).getFilesDir();
                        o4 = "flm_preset";
                        ((api.java.io.File) o2).$init(o3, o4);
                        i3 = ((api.java.io.File) o2).mkdirs();
                        if (i3 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i3 = ((api.java.io.File) o2).isDirectory();
                        if (i3 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.io.File) o2).getAbsolutePath();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "FlmBootstrap: failed to create preset directory: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o1).error(o3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o1 = "preset/filters.json";
                        o3 = api.java.io.File.$allocate();
                        o4 = "filters.json";
                        ((api.java.io.File) o3).$init(o2, o4);
                        o1 = ((api.E.c) self).c(o1, o3);
                        o3 = "preset/filters_i18n.json";
                        o4 = api.java.io.File.$allocate();
                        o5 = "filters_i18n.json";
                        ((api.java.io.File) o4).$init(o2, o5);
                        o3 = ((api.E.c) self).c(o3, o4);
                        o4 = api.f3.e.$allocate();
                        o5 = ((api.E.c) self).b;
                        o1 = ((api.java.io.File) o1).getAbsolutePath();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "file://";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o6).$toString();
                        o3 = ((api.java.io.File) o3).getAbsolutePath();
                        o6 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o6).$init();
                        o7 = "file://";
                        ((api.java.lang.StringBuilder) o6).append(o7);
                        ((api.java.lang.StringBuilder) o6).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o6).$toString();
                        o6 = api.java.util.Locale.getDefault();
                        o6 = ((api.java.util.Locale) o6).getLanguage();
                        o7 = "getLanguage(...)";
                        api.kotlin.jvm.internal.p.f(o6, o7);
                        ((api.f3.e) o4).$init(o5, o1, o3, o6);
                        o1 = api.f3.d.j;
                        o1 = ((api.f3.d$a) o1).a(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o3 = ((api.f3.d) o1).i();
                        ((api.com.adguard.flm.FlmAdapter) o3).pullMetadata();
                        o3 = ((api.f3.d) o1).i();
                        o3 = ((api.com.adguard.flm.FlmAdapter) o3).getStoredFiltersMetadata();
                        if (o3 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o3 = api.f7.q.m();
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o4 = api.D.f.a;
                        o5 = ((api.E.c) self).a;
                        o4 = ((api.D.f) o4).a(o5);
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        i6 = ((api.java.util.Iterator) o3).hasNext();
                        i7 = 10;
                        if (i6 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o6 = ((api.java.util.Iterator) o3).next();
                        o8 = o6;
                        o8 = bridge.Runtime.cast(o8, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                        o9 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o8).getTags();
                        i10 = (o9 instanceof api.java.util.Collection ? 1 : 0);
                        if (i10 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        i10 = ((api.java.util.Collection) o9).isEmpty();
                        if (i10 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        o9 = ((api.java.lang.Iterable) o9).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        i10 = ((api.java.util.Iterator) o9).hasNext();
                        if (i10 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        o10 = ((api.java.util.Iterator) o9).next();
                        o10 = bridge.Runtime.cast(o10, api.com.adguard.flm.protobuf.FilterTag.class);
                        i10 = ((api.com.adguard.flm.protobuf.FilterTag) o10).getId();
                        if (i10 != i7) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        o7 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o8).getLanguages();
                        o8 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o8).$init();
                        o7 = ((api.java.lang.Iterable) o7).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        i9 = ((api.java.util.Iterator) o7).hasNext();
                        if (i9 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        o9 = ((api.java.util.Iterator) o7).next();
                        o10 = o9;
                        o10 = bridge.Runtime.cast(o10, api.java.lang.String.class);
                        i10 = ((api.java.lang.CharSequence) o10).length();
                        if (i10 <= 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        ((api.java.util.Collection) o8).add(o9);
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        i7 = ((api.java.util.List) o8).isEmpty();
                        if (i7 != 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        i7 = ((api.java.util.Collection) o8).isEmpty();
                        if (i7 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 26:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        o7 = ((api.java.lang.Iterable) o8).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 28:
                    try {
                        i8 = ((api.java.util.Iterator) o7).hasNext();
                        if (i8 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 29:
                    try {
                        o8 = ((api.java.util.Iterator) o7).next();
                        o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                        i8 = ((api.java.util.Set) o4).contains(o8);
                        if (i8 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        ((api.java.util.Collection) o5).add(o6);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 31:
                    try {
                        o3 = api.java.util.ArrayList.$allocate();
                        i4 = api.f7.q.x(o5, i7);
                        ((api.java.util.ArrayList) o3).$init(i4);
                        o4 = ((api.java.lang.Iterable) o5).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 32:
                    try {
                        i5 = ((api.java.util.Iterator) o4).hasNext();
                        if (i5 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 33:
                    try {
                        o5 = ((api.java.util.Iterator) o4).next();
                        o5 = bridge.Runtime.cast(o5, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                        i5 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o5).getId();
                        o5 = api.java.lang.Integer.valueOf(i5);
                        ((api.java.util.Collection) o3).add(o5);
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 34:
                    try {
                        i4 = ((api.java.util.Collection) o3).isEmpty();
                        i5 = 1;
                        i4 = i4 ^ i5;
                        if (i4 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 35:
                    try {
                        o4 = api.E.c.d;
                        i6 = ((api.java.util.List) o3).size();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "FlmBootstrap: enabling ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        ((api.java.lang.StringBuilder) o7).append(i6);
                        o6 = " recommended filters";
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        o6 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.C3.n) o4).debug(o6);
                        o4 = ((api.f3.d) o1).i();
                        ((api.com.adguard.flm.FlmAdapter) o4).enableFilterLists(o3, i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 36:
                    try {
                        ((api.f3.d) o1).close();
                        ((api.E.c) self).d(o2);
                        o0 = ((api.android.content.SharedPreferences) o0).edit();
                        o1 = "initialized";
                        o0 = ((api.android.content.SharedPreferences$Editor) o0).putBoolean(o1, i5);
                        ((api.android.content.SharedPreferences$Editor) o0).apply();
                        o0 = api.E.c.d;
                        o1 = "FlmBootstrap: initialization complete";
                        ((api.C3.n) o0).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 37:
                    bridge.Runtime.unlock(self);
                    return;
                case 38:
                    try {
                        ((api.f3.d) o1).close();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 39:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/io/File;Ljava/io/File;)Ljava/io/File; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.json.JSONObject.$allocate();
                    o1 = api.java.io.File.$allocate();
                    o2 = "dns_filters.json";
                    ((api.java.io.File) o1).$init(arg1, o2);
                    o2 = "preset/dns_filters.json";
                    o1 = ((api.E.c) self).c(o2, o1);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    o1 = api.q7.i.f(o1, o2, i3, o2);
                    ((api.org.json.JSONObject) o0).$init(o1);
                    o1 = "filters";
                    o1 = ((api.org.json.JSONObject) o0).getJSONArray(o1);
                    i4 = ((api.org.json.JSONArray) o1).length();
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i5 >= i4) { block = 5; continue; }
                case 2:
                    o6 = ((api.org.json.JSONArray) o1).getJSONObject(i5);
                    o7 = "filterId";
                    i7 = ((api.org.json.JSONObject) o6).getInt(o7);
                    if (i7 != i3) { block = 4; continue; }
                case 3:
                    arg2 = ((api.java.io.File) arg2).getAbsolutePath();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "file://";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "downloadUrl";
                    ((api.org.json.JSONObject) o6).put(o1, arg2);
                    block = 5; continue;
                case 4:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 5:
                    arg2 = api.java.io.File.$allocate();
                    o1 = "dns_filters_preset.json";
                    ((api.java.io.File) arg2).$init(arg1, o1);
                    arg1 = ((api.org.json.JSONObject) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = 2;
                    api.q7.i.i(arg2, arg1, o2, i0, o2);
                    return arg2;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/io/File;)Ljava/io/File; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.c) self).a;
                    o0 = ((api.android.content.Context) o0).getAssets();
                    arg1 = ((api.android.content.res.AssetManager) o0).open(arg1);
                case 1:
                    try {
                        o0 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o0).$init(arg2);
                        o0 = api.io.sentry.instrumentation.file.l$b.a(o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.p.d(arg1);
                        i1 = 0;
                        o1 = null;
                        i2 = 2;
                        i3 = 0;
                        o3 = null;
                        api.q7.b.b(arg1, o0, i1, i2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.c.a(o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.c.a(arg1, o3);
                    return arg2;
                case 5:
                    arg2 = caughtError;
                    block = 10; continue;
                case 6:
                    arg2 = caughtError;
                case 7:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        api.q7.c.a(o0, arg2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o0 = caughtError;
                    api.q7.c.a(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ljava/io/File;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = "dns_filter_1.txt";
                    ((api.java.io.File) o0).$init(arg1, o1);
                    o1 = "preset/dns_filter_1.txt";
                    o0 = ((api.E.c) self).c(o1, o0);
                    o1 = api.java.io.File.$allocate();
                    o2 = "dns_filters_i18n.json";
                    ((api.java.io.File) o1).$init(arg1, o2);
                    o2 = "preset/dns_filters_i18n.json";
                    o1 = ((api.E.c) self).c(o2, o1);
                    arg1 = ((api.E.c) self).b(arg1, o0);
                    o0 = api.f3.e.$allocate();
                    o2 = ((api.E.c) self).b;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "file://";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.java.util.Locale.getDefault();
                    o3 = ((api.java.util.Locale) o3).getLanguage();
                    o4 = "getLanguage(...)";
                    api.kotlin.jvm.internal.p.f(o3, o4);
                    ((api.f3.e) o0).$init(o2, arg1, o1, o3);
                    arg1 = api.f3.d.j;
                    arg1 = ((api.f3.d$a) arg1).a(o0);
                case 1:
                    try {
                        o0 = ((api.f3.d) arg1).f();
                        ((api.com.adguard.flm.FlmAdapter) o0).pullMetadata();
                        o0 = ((api.f3.d) arg1).f();
                        i1 = 1;
                        o2 = api.java.lang.Integer.valueOf(i1);
                        o2 = api.f7.q.e(o2);
                        i3 = 2;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        api.com.adguard.flm.FlmAdapter$DefaultImpls.forceUpdateFiltersByIds$default(o0, o2, i5, i3, o4);
                        o0 = ((api.f3.d) arg1).f();
                        o2 = api.D.f.a;
                        o2 = ((api.D.f) o2).b();
                        ((api.com.adguard.flm.FlmAdapter) o0).enableFilterLists(o2, i1);
                        o0 = api.E.c.d;
                        o1 = "FlmBootstrap: DNS preset filter initialized with rules";
                        ((api.C3.n) o0).debug(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.f3.d) arg1).close();
                    return;
                case 3:
                    o0 = caughtError;
                    ((api.f3.d) arg1).close();
                    throw (Throwable) o0;
            }
        }
    }
}
