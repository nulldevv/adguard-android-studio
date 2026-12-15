package lowered.G;

/** FilteringLogEvents.kt (G.h$v) */
public final class FilteringLogEvents$v {
    /** LG/h; */
    public Object e;

    /** <init>(LG/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogEvents$v) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getPackageName();
                    o1 = "packageName";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getHtmlElementName();
                    o1 = "htmlElementName";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getHtmlElement();
                    o1 = "htmlElement";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                    o0 = api.G.h.e;
                    o1 = ((api.G.FilteringLogEvents$v) self).e;
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
                    o1 = ((api.G.FilteringLogEvents$r) o1).getAppliedRule();
                    o2 = "appliedRule";
                    api.G.h$i.i(o0, arg1, o2, o1);
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getBlockedUrl();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "blockedUrl";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                case 2:
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getRequestUrl();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "requestUrl";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                case 4:
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getReferrerUrl();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "referrerUrl";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                case 6:
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getDomain();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "domain";
                    ((api.c4.SerializedJsonView) arg1).e(o1, o0);
                case 8:
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    l0 = ((api.G.FilteringLogEvents$r) o0).getCreationTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "creationTime";
                    ((api.c4.SerializedJsonView) arg1).f(o1, o0);
                    o0 = ((api.G.FilteringLogEvents$v) self).e;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getResourceTypes();
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$v$a.e;
                    o2 = "resourceTypes";
                    ((api.c4.SerializedJsonView) arg1).h(o2, o0, o1);
                case 11:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.SerializedJsonView.class);
        ((api.G.FilteringLogEvents$v) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
