package lowered.G;

/** FilteringLogEventFilter.kt (G.k$a) */
public final class FilteringLogEventFilter$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G.FilteringLogEventFilter$a) self).$init();
        return;
    }

    /** a(LG/h;)LG/e; */
    public static Object a(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = api.G.FilterEventType.DNS;
                    block = 24; continue;
                case 2:
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getType();
                    o0 = api.G.FilteringLogEventFilter$a$a.a;
                    iA1 = ((api.java.lang.Enum) event).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    event = api.G.FilterEventType.Connection;
                    block = 24; continue;
                case 7:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
                case 8:
                    event = api.G.FilterEventType.HttpsTunnel;
                    block = 24; continue;
                case 9:
                    event = api.G.FilterEventType.WebRequest;
                    block = 24; continue;
                case 10:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    event = api.G.FilterEventType.WebRequest;
                    block = 24; continue;
                case 12:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    event = api.G.FilterEventType.WebRequest;
                    block = 24; continue;
                case 14:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    event = api.G.FilterEventType.Connection;
                    block = 24; continue;
                case 16:
                    i0 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    event = api.G.FilterEventType.Firewall;
                    block = 24; continue;
                case 18:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    event = api.G.FilterEventType.Connection;
                    block = 24; continue;
                case 20:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    event = api.G.FilterEventType.RemovedHtmlElement;
                    block = 24; continue;
                case 22:
                    iA1 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 23:
                    event = api.G.FilterEventType.CookieModified;
                case 24:
                    return event;
                case 25:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** b(LG/h;)Ljava/lang/String; */
    public static Object b(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$c.class);
                    event = ((api.G.FilteringLogEvents$c) event).getPackageName();
                    block = 18; continue;
                case 2:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$d.class);
                    event = ((api.G.FilteringLogEvents$d) event).getPackageName();
                    block = 18; continue;
                case 4:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$f.class);
                    event = ((api.G.FilteringLogEvents$f) event).getPackageName();
                    block = 18; continue;
                case 6:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$h.class);
                    event = ((api.G.FilteringLogEvents$h) event).getPackageName();
                    block = 18; continue;
                case 8:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$s.class);
                    event = ((api.G.FilteringLogEvents$s) event).getPackageName();
                    block = 18; continue;
                case 10:
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getPackageName();
                    block = 18; continue;
                case 12:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$r.class);
                    event = ((api.G.FilteringLogEvents$r) event).getPackageName();
                    block = 18; continue;
                case 14:
                    i0 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$n.class);
                    event = ((api.G.FilteringLogEvents$n) event).getPackageName();
                    block = 18; continue;
                case 16:
                    i0 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$k.class);
                    event = ((api.G.FilteringLogEvents$k) event).b();
                    event = ((api.G.DnsRequestInfo) event).getPackageName();
                case 18:
                    return event;
                case 19:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** c(LG/h;)Ljava/lang/String; */
    public static Object c(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$c.class);
                    o0 = ((api.G.FilteringLogEvents$c) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 2:
                    o0 = ((api.G.FilteringLogEvents$c) event).getDomain();
                    block = 27; continue;
                case 3:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$d.class);
                    o0 = ((api.G.FilteringLogEvents$d) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 5:
                    o0 = ((api.G.FilteringLogEvents$d) event).getDomain();
                    block = 27; continue;
                case 6:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$f.class);
                    o0 = ((api.G.FilteringLogEvents$f) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 8:
                    o0 = ((api.G.FilteringLogEvents$f) event).getDomain();
                    block = 27; continue;
                case 9:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$h.class);
                    o0 = ((api.G.FilteringLogEvents$h) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 11:
                    o0 = ((api.G.FilteringLogEvents$h) event).getDomain();
                    block = 27; continue;
                case 12:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$s.class);
                    o0 = ((api.G.FilteringLogEvents$s) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 14:
                    o0 = ((api.G.FilteringLogEvents$s) event).getDomain();
                    block = 27; continue;
                case 15:
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = ((api.G.FilteringLogEvents$o) event).b();
                    o0 = ((api.G.ProxyRequestInfo) o0).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 17:
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    o0 = ((api.G.ProxyRequestInfo) event).getDomain();
                    block = 27; continue;
                case 18:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 20:
                    o0 = ((api.G.FilteringLogEvents$r) event).getDomain();
                    block = 27; continue;
                case 21:
                    i0 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$n.class);
                    o0 = ((api.G.FilteringLogEvents$n) event).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 23:
                    o0 = ((api.G.FilteringLogEvents$n) event).getDomain();
                    block = 27; continue;
                case 24:
                    i0 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 25:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$k.class);
                    o0 = ((api.G.FilteringLogEvents$k) event).b();
                    o0 = ((api.G.DnsRequestInfo) o0).getRequestUrl();
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    event = ((api.G.FilteringLogEvents$k) event).b();
                    o0 = ((api.G.DnsRequestInfo) event).getDomain();
                case 27:
                    return o0;
                case 28:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** d(LG/h;)Ljava/util/Set; */
    public static Object d(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getResourceTypes();
                    block = 3; continue;
                case 2:
                    event = o1;
                case 3:
                    if (event == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) event).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o1 = event;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    event = api.d3.ResourceType.OTHER;
                    o1 = api.java.util.EnumSet.of(event);
                    event = "of(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, event);
                case 9:
                    return o1;
            }
        }
    }
}
