package K1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public abstract class a implements X3.b {
    public static final K1.a$f e;

    static {
        K1.a$f item = new K1.a$f((kotlin.jvm.internal.h) null);
        e = item;
    }

    public a() {}

    public a(kotlin.jvm.internal.h item) {
        this();
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        boolean flag = this instanceof K1.a$a;
        if (!flag) {
            boolean flag2 = this instanceof K1.a$b;
            if (!flag2) {
                boolean flag3 = this instanceof K1.a$c;
                if (!flag3) {
                    boolean flag4 = this instanceof K1.a$d;
                    if (!flag4) {
                        boolean flag5 = this instanceof K1.a$e;
                        if (!flag5) {
                            boolean flag6 = this instanceof K1.a$k;
                            if (!flag6) {
                                boolean flag7 = this instanceof K1.a$i;
                                if (!flag7) {
                                    boolean flag8 = this instanceof K1.a$j;
                                    if (!flag8) {
                                        boolean flag9 = this instanceof K1.a$h;
                                        if (!flag9) {
                                            boolean flag10 = this instanceof K1.a$g;
                                            if (!flag10) {
                                                return;
                                            }
                                            K1.a$l item = new K1.a$l(this);
                                            view.b("dnsRequest", (kotlin.jvm.functions.Function1) item);
                                            return;
                                        }
                                        K1.a$u item2 = new K1.a$u(this);
                                        view.b("modifiedCookie", (kotlin.jvm.functions.Function1) item2);
                                        return;
                                    }
                                    K1.a$t item3 = new K1.a$t(this);
                                    view.b("removedHtmlElement", (kotlin.jvm.functions.Function1) item3);
                                    return;
                                }
                                K1.a$s item4 = new K1.a$s(this);
                                view.b("processedProxyRequest", (kotlin.jvm.functions.Function1) item4);
                                return;
                            }
                            K1.a$r item5 = new K1.a$r(this);
                            view.b("whitelistedByNetworkRuleRequest", (kotlin.jvm.functions.Function1) item5);
                            return;
                        }
                        K1.a$q item6 = new K1.a$q(this);
                        view.b("bypassedRequest", (kotlin.jvm.functions.Function1) item6);
                        return;
                    }
                    K1.a$p item7 = new K1.a$p(this);
                    view.b("blockedStunRequest", (kotlin.jvm.functions.Function1) item7);
                    return;
                }
                K1.a$o item8 = new K1.a$o(this);
                view.b("blockedGQuicRequest", (kotlin.jvm.functions.Function1) item8);
                return;
            }
            K1.a$n item9 = new K1.a$n(this);
            view.b("blockedByNetworkRuleRequest", (kotlin.jvm.functions.Function1) item9);
            return;
        }
        K1.a$m item10 = new K1.a$m(this);
        view.b("blockedByFirewallRequest", (kotlin.jvm.functions.Function1) item10);
    }
}
