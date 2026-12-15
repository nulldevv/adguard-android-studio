package lowered.D;

/** FilteringDefaults.kt (D.f) */
public final class FilteringDefaults {
    /** LD/f; */
    public static Object a;
    /** Ljava/util/List; */
    public static Object dnsFilterListIds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.D.FilteringDefaults.$allocate();
        ((api.D.FilteringDefaults) o0).$init();
        api.D.FilteringDefaults.a = o0;
        i0 = 1;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        api.D.FilteringDefaults.dnsFilterListIds = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Ljava/util/Set; */
    public static Object a(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    context = api.androidx.core.app.LocaleManagerCompat.getSystemLocales(context);
                    o0 = "getSystemLocales(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    i0 = ((api.androidx.core.os.LocaleListCompat) context).size();
                    i1 = 0;
                    o1 = null;
                    o0 = api.z7.l.q(i1, i0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.f7.PrimitiveIterators$I.class);
                    i2 = ((api.f7.PrimitiveIterators$I) o2).nextInt();
                    o2 = ((api.androidx.core.os.LocaleListCompat) context).get(i2);
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Locale) o2).getLanguage();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i4 = ((api.java.lang.CharSequence) o2).length();
                    if (i4 <= 0) { block = 6; continue; }
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 1; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 8:
                    context = api.f7.q.d1(o1);
                    i0 = ((api.java.util.Collection) context).isEmpty();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    context = api.java.util.Locale.getDefault();
                    context = ((api.java.util.Locale) context).getLanguage();
                    context = api.f7.V.c(context);
                case 10:
                    return context;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object getDnsFilterListIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.D.FilteringDefaults.dnsFilterListIds;
        return o0;
    }
}
