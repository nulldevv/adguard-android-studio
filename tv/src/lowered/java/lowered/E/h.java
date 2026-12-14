package lowered.E;

/** E.h */
public final class h {
    /** LE/h$i; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E.h$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E.h$i) o0).$init(o1);
        api.E.h.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.E.h) self).$init();
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (self instanceof api.E.h$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E.h$A.$allocate();
                    ((api.E.h$A) o0).$init(self);
                    o1 = "blockedByFirewallRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 2:
                    i0 = (self instanceof api.E.h$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.E.h$B.$allocate();
                    ((api.E.h$B) o0).$init(self);
                    o1 = "blockedByNetworkRuleRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 4:
                    i0 = (self instanceof api.E.h$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.E.h$C.$allocate();
                    ((api.E.h$C) o0).$init(self);
                    o1 = "blockedGQuicRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 6:
                    i0 = (self instanceof api.E.h$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.E.h$D.$allocate();
                    ((api.E.h$D) o0).$init(self);
                    o1 = "bypassedRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 8:
                    i0 = (self instanceof api.E.h$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.E.h$E.$allocate();
                    ((api.E.h$E) o0).$init(self);
                    o1 = "whitelistedByNetworkRuleRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 10:
                    i0 = (self instanceof api.E.h$g ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.E.h$F.$allocate();
                    ((api.E.h$F) o0).$init(self);
                    o1 = "blockedProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 12:
                    i0 = (self instanceof api.E.h$b ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.E.h$G.$allocate();
                    ((api.E.h$G) o0).$init(self);
                    o1 = "allowedProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 14:
                    i0 = (self instanceof api.E.h$m ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = api.E.h$H.$allocate();
                    ((api.E.h$H) o0).$init(self);
                    o1 = "metaModifiedProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 16:
                    i0 = (self instanceof api.E.h$j ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.E.h$I.$allocate();
                    ((api.E.h$I) o0).$init(self);
                    o1 = "contentModifiedProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 18:
                    i0 = (self instanceof api.E.h$q ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.E.h$t.$allocate();
                    ((api.E.h$t) o0).$init(self);
                    o1 = "regularProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 20:
                    i0 = (self instanceof api.E.h$l ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.E.h$u.$allocate();
                    ((api.E.h$u) o0).$init(self);
                    o1 = "failedProxyRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 22:
                    i0 = (self instanceof api.E.h$r ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.E.h$v.$allocate();
                    ((api.E.h$v) o0).$init(self);
                    o1 = "removedHtmlElement";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 24:
                    i0 = (self instanceof api.E.h$n ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.E.h$w.$allocate();
                    ((api.E.h$w) o0).$init(self);
                    o1 = "modifiedCookie";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 26:
                    i0 = (self instanceof api.E.h$e ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.E.h$x.$allocate();
                    ((api.E.h$x) o0).$init(self);
                    o1 = "blockedDnsRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 28:
                    i0 = (self instanceof api.E.h$a ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = api.E.h$y.$allocate();
                    ((api.E.h$y) o0).$init(self);
                    o1 = "allowedDnsRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                    block = 32; continue;
                case 30:
                    i0 = (self instanceof api.E.h$p ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    o0 = api.E.h$z.$allocate();
                    ((api.E.h$z) o0).$init(self);
                    o1 = "regularDnsRequest";
                    ((api.f3.b) arg1).a(o1, o0);
                case 32:
                    return;
            }
        }
    }
}
