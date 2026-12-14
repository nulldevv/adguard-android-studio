package lowered.r0;

/** r0.d */
public final class d {
    /** Lr0/d$a; */
    public static Object b;
    /** Landroid/content/Context; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.r0.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.r0.d$a) o0).$init(o1);
        api.r0.d.b = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r0.d) self).a = arg1;
        return;
    }

    /** a(Lr0/f;Ll4/c;Ll4/e;)Lr0/e; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "preset";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "fs";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "root";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "files";
                    arg3 = ((api.l4.e) arg3).b(o0);
                    o0 = "flm_preset";
                    arg3 = ((api.l4.e) arg3).b(o0);
                    ((api.l4.c) arg2).f(arg3);
                    o0 = api.r0.d$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.r0.d) self).c(arg2, arg3);
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.r0.d) self).d(arg2, arg3);
                case 5:
                    return arg1;
            }
        }
    }

    /** b(Ll4/c;Ljava/lang/String;Ll4/e;)Ll4/e; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r0.d) self).a;
                    o0 = ((api.android.content.Context) o0).getAssets();
                    o0 = ((api.android.content.res.AssetManager) o0).open(arg2);
                case 1:
                    try {
                        api.kotlin.jvm.internal.p.d(o0);
                        o1 = api.q7.b.c(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                    api.q7.c.a(o0, o2);
                    iA1 = ((api.l4.c) arg1).h(arg3, o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    arg1 = ((api.l4.e) arg3).a();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "The bundled ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = " could not be written to ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 5:
                    arg1 = caughtError;
                case 6:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    arg2 = caughtError;
                    api.q7.c.a(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** c(Ll4/c;Ll4/e;)Lr0/e; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "dns_filter_1.txt";
        o0 = ((api.l4.e) arg2).b(o0);
        o1 = "preset/dns_filter_1.txt";
        o0 = ((api.r0.d) self).b(arg1, o1, o0);
        o1 = "dns_filters_i18n.json";
        o1 = ((api.l4.e) arg2).b(o1);
        o2 = "preset/dns_filters_i18n.json";
        o1 = ((api.r0.d) self).b(arg1, o2, o1);
        o2 = "dns_filters.json";
        o2 = ((api.l4.e) arg2).b(o2);
        o3 = "preset/dns_filters.json";
        o2 = ((api.r0.d) self).b(arg1, o3, o2);
        o3 = api.r0.e.$allocate();
        o4 = "dns_filters_preset.json";
        arg2 = ((api.l4.e) arg2).b(o4);
        arg1 = ((api.r0.d) self).e(arg1, o2, o0, arg2);
        ((api.r0.e) o3).$init(arg1, o1);
        return o3;
    }

    /** d(Ll4/c;Ll4/e;)Lr0/e; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.r0.e.$allocate();
        o1 = "filters.json";
        o1 = ((api.l4.e) arg2).b(o1);
        o2 = "preset/filters.json";
        o1 = ((api.r0.d) self).b(arg1, o2, o1);
        o2 = "filters_i18n.json";
        arg2 = ((api.l4.e) arg2).b(o2);
        o2 = "preset/filters_i18n.json";
        arg1 = ((api.r0.d) self).b(arg1, o2, arg2);
        ((api.r0.e) o0).$init(o1, arg1);
        return o0;
    }

    /** e(Ll4/c;Ll4/e;Ll4/e;Ll4/e;)Ll4/e; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l4.c) arg1).p(arg2);
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    arg2 = api.org.json.JSONObject.$allocate();
                    ((api.org.json.JSONObject) arg2).$init(o0);
                    o0 = "filters";
                    o0 = ((api.org.json.JSONObject) arg2).getJSONArray(o0);
                    i1 = ((api.org.json.JSONArray) o0).length();
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((api.org.json.JSONArray) o0).getJSONObject(i2);
                    o4 = "filterId";
                    i4 = ((api.org.json.JSONObject) o3).getInt(o4);
                    i5 = 1;
                    if (i4 != i5) { block = 5; continue; }
                case 4:
                    arg3 = ((api.l4.e) arg3).a();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "downloadUrl";
                    ((api.org.json.JSONObject) o3).put(o0, arg3);
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    arg2 = ((api.org.json.JSONObject) arg2).$toString();
                    arg3 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg3);
                    iA1 = ((api.l4.c) arg1).j(arg4, arg2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    return arg4;
                case 8:
                    arg1 = ((api.l4.e) arg4).a();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "The DNS catalogue could not be written to ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 9:
                    arg1 = ((api.l4.e) arg2).a();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "The DNS catalogue could not be read back from ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
