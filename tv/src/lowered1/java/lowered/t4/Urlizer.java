package lowered.t4;

/** Urlizer.kt (t4.x) */
public final class Urlizer {
    /** Lt4/x; */
    public static Object a;
    /** LF2/n; */
    public static Object LOG;
    /** LV7/k; */
    public static Object SANITIZING_PATTERN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.t4.Urlizer.$allocate();
        ((api.t4.Urlizer) o0).$init();
        api.t4.Urlizer.a = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t4.Urlizer.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t4.Urlizer.LOG = o0;
        o0 = api.V7.Regex$k.$allocate();
        o1 = "(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+";
        o2 = api.V7.Regex$m.IGNORE_CASE;
        ((api.V7.Regex$k) o0).$init(o1, o2);
        api.t4.Urlizer.SANITIZING_PATTERN = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/List;LG4/b;)LG4/b; */
    public static Object a(Object self, Object parameters, Object sb) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parameters";
                    api.kotlin.jvm.internal.Intrinsics.f(parameters, o0);
                    o0 = "sb";
                    api.kotlin.jvm.internal.Intrinsics.f(sb, o0);
                    o0 = ((api.java.lang.Iterable) parameters).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    i1 = i1 + 1;
                    o3 = api.t4.Urlizer.a;
                    o4 = ((api.m6.Tuples$n) o2).d();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.t4.Urlizer) o3).f(o4);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = ((api.m6.Tuples$n) o2).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                case 4:
                    o2 = ((api.m6.Tuples$n) o2).c();
                    o2 = ((api.G4.StringBuilder) sb).e(o2);
                    o4 = "=";
                    o2 = ((api.G4.StringBuilder) o2).e(o4);
                    o2 = ((api.G4.StringBuilder) o2).e(o3);
                    i3 = ((api.java.util.List) parameters).size();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    o3 = "&";
                    block = 7; continue;
                case 6:
                    o3 = "";
                case 7:
                    ((api.G4.StringBuilder) o2).e(o3);
                    block = 1; continue;
                case 8:
                    return sb;
            }
        }
    }

    /** b(Ljava/util/Map;LG4/b;)LG4/b; */
    public static Object b(Object self, Object parameters, Object sb) throws Throwable {
        Object o0 = null;
        o0 = "parameters";
        api.kotlin.jvm.internal.Intrinsics.f(parameters, o0);
        o0 = "sb";
        api.kotlin.jvm.internal.Intrinsics.f(sb, o0);
        parameters = api.n6.L.y(parameters);
        parameters = ((api.t4.Urlizer) self).a(parameters, sb);
        return parameters;
    }

    /** c(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object c(Object self, Object baseUrl, Object parameters) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.Intrinsics.f(baseUrl, o0);
                    o0 = "parameters";
                    api.kotlin.jvm.internal.Intrinsics.f(parameters, o0);
                    o0 = api.G4.StringBuilder.$allocate();
                    ((api.G4.StringBuilder) o0).$init(baseUrl);
                    i1 = ((api.java.util.Collection) parameters).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 63;
                    i4 = 0;
                    o4 = null;
                    i1 = api.V7.o.O(baseUrl, i3, i4, i1, o2);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    baseUrl = "?";
                    ((api.G4.StringBuilder) o0).e(baseUrl);
                    block = 5; continue;
                case 3:
                    iA1 = api.V7.o.j1(baseUrl);
                    if (iA1 == i3) { block = 5; continue; }
                case 4:
                    baseUrl = "&";
                    ((api.G4.StringBuilder) o0).e(baseUrl);
                case 5:
                    baseUrl = ((api.t4.Urlizer) self).a(parameters, o0);
                    baseUrl = ((api.G4.StringBuilderBase) baseUrl).$toString();
                    block = 7; continue;
                case 6:
                    baseUrl = ((api.G4.StringBuilderBase) o0).c();
                case 7:
                    return baseUrl;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String; */
    public static Object d(Object self, Object baseUrl, Object parameters) throws Throwable {
        Object o0 = null;
        o0 = "baseUrl";
        api.kotlin.jvm.internal.Intrinsics.f(baseUrl, o0);
        o0 = "parameters";
        api.kotlin.jvm.internal.Intrinsics.f(parameters, o0);
        parameters = api.n6.L.y(parameters);
        baseUrl = ((api.t4.Urlizer) self).c(baseUrl, parameters);
        return baseUrl;
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                case 1:
                    try {
                        text = api.t4.UrlizerExtensions.a(self, text);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.t4.Urlizer.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error decoding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(text);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(o2, o0);
                case 4:
                    return text;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                case 1:
                    try {
                        text = api.t4.UrlizerExtensions.b(self, text);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.t4.Urlizer.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error encoding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(text);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(o2, o0);
                case 4:
                    return text;
            }
        }
    }

    /** g(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object paramName, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (data == null) { block = 9; continue; }
                case 1:
                    if (paramName != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = data;
                    o2 = paramName;
                    i1 = api.V7.o.c0(o1, o2, i3, i4, i5, o6);
                    if (i1 > 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    i0 = ((api.java.lang.String) paramName).length();
                    i4 = i1 + i0;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o3 = "&";
                    i5 = 0;
                    o5 = null;
                    o2 = data;
                    i0 = api.V7.o.c0(o2, o3, i4, i5, i6, o7);
                    o2 = "substring(...)";
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.String) paramName).length();
                    i1 = i1 + iA1;
                    paramName = ((api.java.lang.String) data).substring(i1, i0);
                    api.kotlin.jvm.internal.Intrinsics.e(paramName, o2);
                    block = 8; continue;
                case 7:
                    iA1 = ((api.java.lang.String) paramName).length();
                    i1 = i1 + iA1;
                    paramName = ((api.java.lang.String) data).substring(i1);
                    api.kotlin.jvm.internal.Intrinsics.e(paramName, o2);
                case 8:
                    paramName = ((api.t4.Urlizer) self).e(paramName);
                    return paramName;
                case 9:
                    return o0;
            }
        }
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    o0 = "content://";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.V7.o.K(url, o0, i1, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = "file://";
                    i0 = api.V7.o.K(url, o0, i1, i2, o3);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = "storage";
                    iA1 = api.V7.o.K(url, o0, i1, i2, o3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** i(Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    o0 = api.t4.Urlizer.SANITIZING_PATTERN;
                    i1 = ((api.V7.Regex$k) o0).a(url);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return url;
                case 2:
                    o1 = api.t4.Urlizer$a.e;
                    url = ((api.V7.Regex$k) o0).g(url, o1);
                    return url;
            }
        }
    }
}
