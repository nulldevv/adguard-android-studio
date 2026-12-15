package lowered.G;

/** FilteringLogEvents.kt (G.h$i$f) */
public final class FilteringLogEvents$i$f {
    /** LG/h$i$f; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$f.$allocate();
        ((api.G.FilteringLogEvents$i$f) o0).$init();
        api.G.FilteringLogEvents$i$f.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)LG/h$n; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0;
        long l0 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = "packageName";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o2 = "";
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o4 = o2;
                    block = 3; continue;
                case 2:
                    o4 = o1;
                case 3:
                    o1 = "source";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = api.com.adguard.corelibs.proxy.CookieModifiedEvent$CookieModifySource.valueOf(o1);
                case 5:
                    o5 = o1;
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 7:
                    o1 = "originalCookieValue";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o6 = o2;
                    block = 10; continue;
                case 9:
                    o6 = o1;
                case 10:
                    o1 = "originalCookieName";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o7 = o2;
                    block = 13; continue;
                case 12:
                    o7 = o1;
                case 13:
                    o1 = "modifiedCookieValue";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    o8 = o2;
                    block = 16; continue;
                case 15:
                    o8 = o1;
                case 16:
                    o1 = "modifiedCookieName";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    if (o1 != null) { block = 18; continue; }
                case 17:
                    o9 = o2;
                    block = 19; continue;
                case 18:
                    o9 = o1;
                case 19:
                    o1 = api.G.h.e;
                    o2 = "appliedRules";
                    o10 = api.G.h$i.e(o1, o0, o2);
                    o1 = "requestUrl";
                    o11 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "referrerUrl";
                    o12 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "domain";
                    o13 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o1 = "creationTime";
                    o0 = ((api.c4.DeserializedJsonView) o0).a(o1);
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    l0 = ((api.java.lang.Long) o0).longValue();
                case 21:
                    l14 = l0;
                    block = 23; continue;
                case 22:
                    l0 = 0L;
                    block = 21; continue;
                case 23:
                    o0 = api.G.FilteringLogEvents$n.$allocate();
                    o3 = o0;
                    ((api.G.FilteringLogEvents$n) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, l14);
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.G.FilteringLogEvents$i$f) self).a(arg1);
        return arg1;
    }
}
