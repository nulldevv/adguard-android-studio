package lowered.G;

/** FilteringLogEvents.kt (G.h$i$o) */
public final class FilteringLogEvents$i$o {
    /** LG/h$i$o; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$o.$allocate();
        ((api.G.FilteringLogEvents$i$o) o0).$init();
        api.G.FilteringLogEvents$i$o.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)LG/h$s; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o14 = null;
        long l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.G.FilteringLogEvents$s.$allocate();
                    o2 = "packageName";
                    o2 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "";
                case 2:
                    o3 = o2;
                    o2 = api.G.h.e;
                    o4 = "destinationAddress";
                    o4 = api.G.h$i.f(o2, o0, o4);
                    o5 = "domain";
                    o5 = ((api.c4.DeserializedJsonView) o0).p(o5);
                    o6 = "requestUrl";
                    o6 = ((api.c4.DeserializedJsonView) o0).p(o6);
                    o7 = "creationTime";
                    o7 = ((api.c4.DeserializedJsonView) o0).a(o7);
                    l8 = 0L;
                    if (o7 == null) { block = 4; continue; }
                case 3:
                    l10 = ((api.java.lang.Long) o7).longValue();
                    block = 5; continue;
                case 4:
                    l10 = l8;
                case 5:
                    o7 = "elapsedTime";
                    o7 = ((api.c4.DeserializedJsonView) o0).a(o7);
                    if (o7 == null) { block = 7; continue; }
                case 6:
                    l12 = ((api.java.lang.Long) o7).longValue();
                    block = 8; continue;
                case 7:
                    l12 = l8;
                case 8:
                    o7 = "appliedRule";
                    o14 = api.G.h$i.d(o2, o0, o7);
                    o2 = "sent";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    l15 = ((api.java.lang.Long) o2).longValue();
                    block = 11; continue;
                case 10:
                    l15 = l8;
                case 11:
                    o2 = "received";
                    o0 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    l7 = ((api.java.lang.Long) o0).longValue();
                    l17 = l7;
                    block = 14; continue;
                case 13:
                    l17 = l8;
                case 14:
                    o2 = o1;
                    l7 = l10;
                    l9 = l12;
                    o11 = o14;
                    l12 = l15;
                    l14 = l17;
                    ((api.G.FilteringLogEvents$s) o2).$init(o3, o4, o5, o6, l7, l9, o11, l12, l14);
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.G.FilteringLogEvents$i$o) self).a(arg1);
        return arg1;
    }
}
