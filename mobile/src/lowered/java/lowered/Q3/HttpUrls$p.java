package lowered.Q3;

/** HttpUrls.kt (Q3.p) */
public final class HttpUrls$p {
    /** LN8/k; */
    public static Object SANITIZING_PATTERN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.N8.Regex$k.$allocate();
        o1 = "(license_key|purchase_token|access_token|refresh_token|token|email|key|app_id)=[^&]+";
        o2 = api.N8.Regex$m.IGNORE_CASE;
        ((api.N8.Regex$k) o0).$init(o1, o2);
        api.Q3.HttpUrls$p.SANITIZING_PATTERN = o0;
        return;
    }

    /** a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String; */
    public static Object a(Object baseUrl, Object parameters) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "baseUrl";
                    api.kotlin.jvm.internal.Intrinsics.g(baseUrl, o0);
                    o0 = "parameters";
                    api.kotlin.jvm.internal.Intrinsics.g(parameters, o0);
                    i0 = ((api.java.util.List) parameters).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return baseUrl;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init$2(baseUrl);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 63;
                    i4 = 0;
                    o4 = null;
                    i1 = api.N8.o.O(baseUrl, i3, i4, i1, o2);
                    o2 = "&";
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    baseUrl = "?";
                    ((api.java.lang.StringBuilder) o0).append(baseUrl);
                    block = 6; continue;
                case 4:
                    iA0 = api.N8.o.k1(baseUrl);
                    if (iA0 == i3) { block = 6; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 6:
                    baseUrl = ((api.java.lang.Iterable) parameters).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) baseUrl).hasNext();
                    if (iA1 == 0) { block = 13; continue; }
                case 8:
                    parameters = ((api.java.util.Iterator) baseUrl).next();
                    i1 = i4 + 1;
                    if (i4 >= 0) { block = 10; continue; }
                case 9:
                    api.f7.q.w();
                case 10:
                    parameters = bridge.Runtime.cast(parameters, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) parameters).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    parameters = ((api.e7.Tuples$n) parameters).b();
                    parameters = bridge.Runtime.cast(parameters, api.java.lang.String.class);
                    if (i4 <= 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 12:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = "=";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    parameters = api.Q3.HttpUrls$q.a(parameters);
                    ((api.java.lang.StringBuilder) o0).append(parameters);
                    i4 = i1;
                    block = 7; continue;
                case 13:
                    baseUrl = ((api.java.lang.StringBuilder) o0).$toString();
                    parameters = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(baseUrl, parameters);
                    return baseUrl;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object url) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = api.Q3.HttpUrls$p.SANITIZING_PATTERN;
                    i1 = ((api.N8.Regex$k) o0).a(url);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return url;
                case 2:
                    o1 = api.Q3.HttpUrls$a.e;
                    url = ((api.N8.Regex$k) o0).g(url, o1);
                    return url;
            }
        }
    }
}
