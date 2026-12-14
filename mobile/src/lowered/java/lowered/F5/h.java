package lowered.F5;

/** F5.h */
public final class h {
    /** LF5/h$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Ljava/util/Map; */
    public static Object e;
    /** Landroid/content/Context; */
    public Object a;
    /** Ljava/util/Set; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.F5.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F5.h$a) o0).$init(o1);
        api.F5.h.c = o0;
        o0 = api.C3.q.a;
        o1 = api.F5.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.F5.h.d = o0;
        o0 = "zh-Hans";
        o1 = "zh-CN";
        o0 = api.e7.t.a(o0, o1);
        o1 = "zh-Hant";
        o2 = "zh-TW";
        o1 = api.e7.t.a(o1, o2);
        o0 = new api.e7.n[] {(api.e7.n) o0, (api.e7.n) o1};
        o0 = api.f7.L.k(o0);
        api.F5.h.e = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.F5.h) self).a = arg1;
        arg1 = api.f7.V.d();
        ((api.F5.h) self).b = arg1;
        return;
    }

    /** a(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/Context; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.core.app.LocaleManagerCompat.getApplicationLocales(arg1);
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.core.os.LocaleListCompat) o0).get(i1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg2 = o0;
                    block = 8; continue;
                case 6:
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    o0 = api.F5.h.d;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Creating localized context with locale: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(o1);
                    o0 = api.android.content.res.Configuration.$allocate();
                    o1 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.android.content.res.Resources) o1).getConfiguration();
                    ((api.android.content.res.Configuration) o0).$init(o1);
                    ((api.android.content.res.Configuration) o0).setLocale(arg2);
                    ((api.android.content.res.Configuration) o0).setLayoutDirection(arg2);
                    arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o0);
                    arg2 = "createConfigurationContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F5.h) self).a;
                    o0 = api.androidx.core.app.LocaleManagerCompat.getApplicationLocales(o0);
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    i1 = i1 ^ 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.F5.h.d;
                    o1 = "Per-app locales is empty";
                    ((api.C3.n) o0).warn(o1);
                    return o2;
                case 5:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.core.os.LocaleListCompat) o0).get(i1);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.F5.h.d;
                    o1 = "First per-app locale is null";
                    ((api.C3.n) o0).warn(o1);
                    return o2;
                case 7:
                    o0 = ((api.F5.h) self).f(o0);
                    return o0;
            }
        }
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F5.h) self).b;
        return o0;
    }

    /** d(Ljava/lang/String;)Ljava/util/Locale; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "languageCode";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.F5.h.e;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o1 = api.e7.t.a(o1, o3);
                    o3 = ((api.e7.n) o1).c();
                    o1 = ((api.e7.n) o1).d();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.util.Map) o2).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    arg1 = api.java.util.Locale.forLanguageTag(arg1);
                    o0 = ((api.java.util.Locale) arg1).getCountry();
                    o1 = "getCountry(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = ((api.java.util.Locale) arg1).getScript();
                    o2 = "getScript(...)";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 <= 0) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.p.d(arg1);
                    return arg1;
                case 10:
                    o0 = api.android.icu.util.ULocale.$allocate();
                    o2 = ((api.java.util.Locale) arg1).getLanguage();
                    ((api.android.icu.util.ULocale) o0).$init(o2);
                    o0 = api.android.icu.util.ULocale.addLikelySubtags(o0);
                    o2 = ((api.android.icu.util.ULocale) o0).getCountry();
                    api.kotlin.jvm.internal.p.f(o2, o1);
                    i1 = ((api.java.lang.CharSequence) o2).length();
                    if (i1 <= 0) { block = 12; continue; }
                case 11:
                    arg1 = api.java.util.Locale.$allocate();
                    o1 = ((api.android.icu.util.ULocale) o0).getLanguage();
                    o0 = ((api.android.icu.util.ULocale) o0).getCountry();
                    ((api.java.util.Locale) arg1).$init(o1, o0);
                    return arg1;
                case 12:
                    api.kotlin.jvm.internal.p.d(arg1);
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = ((api.F5.h) self).d(arg1);
                        o0 = new api.java.util.Locale[] {(api.java.util.Locale) o0};
                        o0 = api.androidx.core.os.LocaleListCompat.create(o0);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.os.LocaleListCompat.getEmptyLocaleList();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.p.d(o0);
                        o1 = api.F5.h.d;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Applying ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o0);
                        o3 = " for languageCode=";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).info(o2);
                        api.androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.F5.h.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to set application locales with language code: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(arg1, o0);
                case 8:
                    return;
            }
        }
    }

    /** f(Ljava/util/Locale;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o1 = ((api.java.util.Locale) arg1).toLanguageTag();
                    o0 = "toLanguageTag(...)";
                    api.kotlin.jvm.internal.p.f(o1, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i2 = 95;
                    i3 = 45;
                    i4 = 0;
                    o4 = null;
                    o0 = api.N8.o.D(o1, i2, i3, i4, i5, o6);
                    i1 = 2;
                    i2 = 45;
                    i3 = 0;
                    o3 = null;
                    o1 = api.N8.o.X0(o0, i2, o3, i1, o3);
                    o2 = ((api.F5.h) self).c();
                    i2 = ((api.java.util.Set) o2).contains(o0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o2 = ((api.java.util.Locale) arg1).getScript();
                    o4 = "getScript(...)";
                    api.kotlin.jvm.internal.p.f(o2, o4);
                    i2 = ((api.java.lang.CharSequence) o2).length();
                    if (i2 <= 0) { block = 9; continue; }
                case 3:
                    o2 = api.F5.h.e;
                    o4 = ((api.java.util.Locale) arg1).getScript();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o6 = "-";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = ((api.java.util.Map) o2).get(o4);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    o4 = ((api.F5.h) self).c();
                    i4 = ((api.java.util.Set) o4).contains(o2);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o3;
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o2 = ((api.F5.h) self).c();
                    i2 = ((api.java.util.Set) o2).contains(o1);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o1 = api.F5.h.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "No match for locale=";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = ", tag=";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).warn(arg1);
                    return o3;
            }
        }
    }
}
