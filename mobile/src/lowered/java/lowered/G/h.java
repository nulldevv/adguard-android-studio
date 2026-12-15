package lowered.G;

/** FilteringLogEvents.kt (G.h) */
public final class h {
    /** LG/h$i; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.h$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.h$i) o0).$init(o1);
        api.G.h.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G.h) self).$init();
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    i0 = (self instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.G.FilteringLogEvents$A.$allocate();
                    ((api.G.FilteringLogEvents$A) o0).$init(self);
                    o1 = "blockedByFirewallRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 2:
                    i0 = (self instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.G.FilteringLogEvents$B.$allocate();
                    ((api.G.FilteringLogEvents$B) o0).$init(self);
                    o1 = "blockedByNetworkRuleRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 4:
                    i0 = (self instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.G.FilteringLogEvents$C.$allocate();
                    ((api.G.FilteringLogEvents$C) o0).$init(self);
                    o1 = "blockedGQuicRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 6:
                    i0 = (self instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.G.FilteringLogEvents$D.$allocate();
                    ((api.G.FilteringLogEvents$D) o0).$init(self);
                    o1 = "bypassedRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 8:
                    i0 = (self instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.G.FilteringLogEvents$E.$allocate();
                    ((api.G.FilteringLogEvents$E) o0).$init(self);
                    o1 = "whitelistedByNetworkRuleRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 10:
                    i0 = (self instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.G.FilteringLogEvents$F.$allocate();
                    ((api.G.FilteringLogEvents$F) o0).$init(self);
                    o1 = "blockedProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 12:
                    i0 = (self instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.G.FilteringLogEvents$G.$allocate();
                    ((api.G.FilteringLogEvents$G) o0).$init(self);
                    o1 = "allowedProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 14:
                    i0 = (self instanceof api.G.FilteringLogEvents$m ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.G.FilteringLogEvents$H.$allocate();
                    ((api.G.FilteringLogEvents$H) o0).$init(self);
                    o1 = "metaModifiedProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 16:
                    i0 = (self instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.G.FilteringLogEvents$I.$allocate();
                    ((api.G.FilteringLogEvents$I) o0).$init(self);
                    o1 = "contentModifiedProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 18:
                    i0 = (self instanceof api.G.FilteringLogEvents$q ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.G.FilteringLogEvents$t.$allocate();
                    ((api.G.FilteringLogEvents$t) o0).$init(self);
                    o1 = "regularProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 20:
                    i0 = (self instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.G.FilteringLogEvents$u.$allocate();
                    ((api.G.FilteringLogEvents$u) o0).$init(self);
                    o1 = "failedProxyRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 22:
                    i0 = (self instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.G.FilteringLogEvents$v.$allocate();
                    ((api.G.FilteringLogEvents$v) o0).$init(self);
                    o1 = "removedHtmlElement";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 24:
                    i0 = (self instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.G.FilteringLogEvents$w.$allocate();
                    ((api.G.FilteringLogEvents$w) o0).$init(self);
                    o1 = "modifiedCookie";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 26:
                    i0 = (self instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.G.FilteringLogEvents$x.$allocate();
                    ((api.G.FilteringLogEvents$x) o0).$init(self);
                    o1 = "blockedDnsRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 28:
                    i0 = (self instanceof api.G.FilteringLogEvents$a ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = api.G.FilteringLogEvents$y.$allocate();
                    ((api.G.FilteringLogEvents$y) o0).$init(self);
                    o1 = "allowedDnsRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                    block = 32; continue;
                case 30:
                    i0 = (self instanceof api.G.FilteringLogEvents$p ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o0 = api.G.FilteringLogEvents$z.$allocate();
                    ((api.G.FilteringLogEvents$z) o0).$init(self);
                    o1 = "regularDnsRequest";
                    ((api.c4.SerializedJsonView) view).b(o1, o0);
                case 32:
                    return;
            }
        }
    }
}
