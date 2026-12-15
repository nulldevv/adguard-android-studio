package lowered.G;

/** FilteringLogEvents.kt (G.h$i$n) */
public final class FilteringLogEvents$i$n {
    /** LG/h$i$n; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$n.$allocate();
        ((api.G.FilteringLogEvents$i$n) o0).$init();
        api.G.FilteringLogEvents$i$n.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)LG/h$h; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        long l4 = 0L, l6 = 0L, l8 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.G.FilteringLogEvents$h.$allocate();
                    o2 = "packageName";
                    o2 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "";
                case 2:
                    o3 = o2;
                    o2 = "creationTime";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    l4 = 0L;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    l6 = ((api.java.lang.Long) o2).longValue();
                    block = 5; continue;
                case 4:
                    l6 = l4;
                case 5:
                    o2 = "elapsedTime";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    l8 = ((api.java.lang.Long) o2).longValue();
                    block = 8; continue;
                case 7:
                    l8 = l4;
                case 8:
                    o2 = api.G.h.e;
                    o10 = "destinationAddress";
                    o10 = api.G.h$i.f(o2, o0, o10);
                    o2 = "domain";
                    o11 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = "requestUrl";
                    o12 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = "sent";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    l13 = ((api.java.lang.Long) o2).longValue();
                    block = 11; continue;
                case 10:
                    l13 = l4;
                case 11:
                    o2 = "received";
                    o0 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    l4 = ((api.java.lang.Long) o0).longValue();
                case 13:
                    l15 = l4;
                    o2 = o1;
                    l4 = l6;
                    l6 = l8;
                    o8 = o10;
                    o9 = o11;
                    o10 = o12;
                    l11 = l13;
                    l13 = l15;
                    ((api.G.FilteringLogEvents$h) o2).$init(o3, l4, l6, o8, o9, o10, l11, l13);
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.G.FilteringLogEvents$i$n) self).a(arg1);
        return arg1;
    }
}
