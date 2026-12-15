package lowered.G;

/** FilteringLogEvents.kt (G.h$i$l) */
public final class FilteringLogEvents$i$l {
    /** LG/h$i$l; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$l.$allocate();
        ((api.G.FilteringLogEvents$i$l) o0).$init();
        api.G.FilteringLogEvents$i$l.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lc4/a;)LG/h$d; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i6 = 0, i12 = 0, iA1 = 0;
        long l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "packageName";
                    o0 = ((api.c4.DeserializedJsonView) arg1).p(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o2 = o0;
                    o0 = api.G.h.e;
                    o1 = "destinationAddress";
                    o3 = api.G.h$i.f(o0, arg1, o1);
                    o1 = "domain";
                    o4 = ((api.c4.DeserializedJsonView) arg1).p(o1);
                    o1 = "requestUrl";
                    o5 = ((api.c4.DeserializedJsonView) arg1).p(o1);
                    o1 = "creationTime";
                    o1 = ((api.c4.DeserializedJsonView) arg1).a(o1);
                    l6 = 0L;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    l8 = ((api.java.lang.Long) o1).longValue();
                    block = 5; continue;
                case 4:
                    l8 = l6;
                case 5:
                    o1 = "elapsedTime";
                    o1 = ((api.c4.DeserializedJsonView) arg1).a(o1);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    l6 = ((api.java.lang.Long) o1).longValue();
                case 7:
                    l10 = l6;
                    o1 = "appliedRule";
                    o0 = api.G.h$i.d(o0, arg1, o1);
                    o1 = "requestBlockedReason";
                    o6 = api.G.FilteringLogEvents$i.e;
                    arg1 = ((api.c4.DeserializedJsonView) arg1).m(o1, o6);
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i6 = ((api.java.util.List) arg1).isEmpty();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    arg1 = o1;
                    block = 18; continue;
                case 12:
                    o6 = api.com.adguard.corelibs.proxy.RequestBlockedReason.class;
                    o7 = api.java.util.EnumSet.noneOf(o6);
                    o12 = "noneOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o12);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 13:
                    i12 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i12 == 0) { block = 15; continue; }
                case 14:
                    o12 = ((api.java.util.Iterator) arg1).next();
                    o12 = bridge.Runtime.cast(o12, api.java.lang.String.class);
                    o12 = api.java.lang.Enum.valueOf(o6, o12);
                    ((api.java.util.AbstractCollection) o7).add(o12);
                    block = 13; continue;
                case 15:
                    iA1 = ((api.java.util.AbstractCollection) o7).isEmpty();
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 11; continue;
                case 17:
                    arg1 = o7;
                case 18:
                    o12 = api.G.FilteringLogEvents$d.$allocate();
                    o1 = o12;
                    l6 = l8;
                    l8 = l10;
                    o10 = o0;
                    o11 = arg1;
                    ((api.G.FilteringLogEvents$d) o1).$init(o2, o3, o4, o5, l6, l8, o10, o11);
                    return o12;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        arg1 = ((api.G.FilteringLogEvents$i$l) self).a(arg1);
        return arg1;
    }
}
