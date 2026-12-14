package lowered.G;

/** G.h */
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
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (self instanceof api.G.h$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.G.h$A.$allocate();
                    ((api.G.h$A) o0).$init(self);
                    o1 = "blockedByFirewallRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 2:
                    i0 = (self instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.G.h$B.$allocate();
                    ((api.G.h$B) o0).$init(self);
                    o1 = "blockedByNetworkRuleRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 4:
                    i0 = (self instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.G.h$C.$allocate();
                    ((api.G.h$C) o0).$init(self);
                    o1 = "blockedGQuicRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 6:
                    i0 = (self instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.G.h$D.$allocate();
                    ((api.G.h$D) o0).$init(self);
                    o1 = "bypassedRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 8:
                    i0 = (self instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.G.h$E.$allocate();
                    ((api.G.h$E) o0).$init(self);
                    o1 = "whitelistedByNetworkRuleRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 10:
                    i0 = (self instanceof api.G.h$g ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.G.h$F.$allocate();
                    ((api.G.h$F) o0).$init(self);
                    o1 = "blockedProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 12:
                    i0 = (self instanceof api.G.h$b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.G.h$G.$allocate();
                    ((api.G.h$G) o0).$init(self);
                    o1 = "allowedProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 14:
                    i0 = (self instanceof api.G.h$m ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.G.h$H.$allocate();
                    ((api.G.h$H) o0).$init(self);
                    o1 = "metaModifiedProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 16:
                    i0 = (self instanceof api.G.h$j ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.G.h$I.$allocate();
                    ((api.G.h$I) o0).$init(self);
                    o1 = "contentModifiedProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 18:
                    i0 = (self instanceof api.G.h$q ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.G.h$t.$allocate();
                    ((api.G.h$t) o0).$init(self);
                    o1 = "regularProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 20:
                    i0 = (self instanceof api.G.h$l ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.G.h$u.$allocate();
                    ((api.G.h$u) o0).$init(self);
                    o1 = "failedProxyRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 22:
                    i0 = (self instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.G.h$v.$allocate();
                    ((api.G.h$v) o0).$init(self);
                    o1 = "removedHtmlElement";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 24:
                    i0 = (self instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.G.h$w.$allocate();
                    ((api.G.h$w) o0).$init(self);
                    o1 = "modifiedCookie";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 26:
                    i0 = (self instanceof api.G.h$e ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.G.h$x.$allocate();
                    ((api.G.h$x) o0).$init(self);
                    o1 = "blockedDnsRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 28:
                    i0 = (self instanceof api.G.h$a ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = api.G.h$y.$allocate();
                    ((api.G.h$y) o0).$init(self);
                    o1 = "allowedDnsRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                    block = 32; continue;
                case 30:
                    i0 = (self instanceof api.G.h$p ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o0 = api.G.h$z.$allocate();
                    ((api.G.h$z) o0).$init(self);
                    o1 = "regularDnsRequest";
                    ((api.c4.b) arg1).b(o1, o0);
                case 32:
                    return;
            }
        }
    }
}
