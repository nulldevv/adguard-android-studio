package z1;

/** FilteringLogEvent_N92_fabac9d7.kt */
public abstract class a implements a3.b {
    public static final z1.a$f e;

    static {
        z1.a$f item = new z1.a$f((kotlin.jvm.internal.h) null);
        e = item;
    }

    public a() {}

    public a(kotlin.jvm.internal.h item) {
        this();
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        boolean flag = this instanceof z1.a$a;
        if (!flag) {
            boolean flag2 = this instanceof z1.a$b;
            if (!flag2) {
                boolean flag3 = this instanceof z1.a$c;
                if (!flag3) {
                    boolean flag4 = this instanceof z1.a$d;
                    if (!flag4) {
                        boolean flag5 = this instanceof z1.a$e;
                        if (!flag5) {
                            boolean flag6 = this instanceof z1.a$k;
                            if (!flag6) {
                                boolean flag7 = this instanceof z1.a$i;
                                if (!flag7) {
                                    boolean flag8 = this instanceof z1.a$j;
                                    if (!flag8) {
                                        boolean flag9 = this instanceof z1.a$h;
                                        if (!flag9) {
                                            boolean flag10 = this instanceof z1.a$g;
                                            if (!flag10) {
                                                return;
                                            }
                                            z1.a$l item = new z1.a$l(this);
                                            view.a("dnsRequest", (kotlin.jvm.functions.Function1) item);
                                            return;
                                        }
                                        z1.a$u item2 = new z1.a$u(this);
                                        view.a("modifiedCookie", (kotlin.jvm.functions.Function1) item2);
                                        return;
                                    }
                                    z1.a$t item3 = new z1.a$t(this);
                                    view.a("removedHtmlElement", (kotlin.jvm.functions.Function1) item3);
                                    return;
                                }
                                z1.a$s item4 = new z1.a$s(this);
                                view.a("processedProxyRequest", (kotlin.jvm.functions.Function1) item4);
                                return;
                            }
                            z1.a$r item5 = new z1.a$r(this);
                            view.a("whitelistedByNetworkRuleRequest", (kotlin.jvm.functions.Function1) item5);
                            return;
                        }
                        z1.a$q item6 = new z1.a$q(this);
                        view.a("bypassedRequest", (kotlin.jvm.functions.Function1) item6);
                        return;
                    }
                    z1.a$p item7 = new z1.a$p(this);
                    view.a("blockedStunRequest", (kotlin.jvm.functions.Function1) item7);
                    return;
                }
                z1.a$o item8 = new z1.a$o(this);
                view.a("blockedGQuicRequest", (kotlin.jvm.functions.Function1) item8);
                return;
            }
            z1.a$n item9 = new z1.a$n(this);
            view.a("blockedByNetworkRuleRequest", (kotlin.jvm.functions.Function1) item9);
            return;
        }
        z1.a$m item10 = new z1.a$m(this);
        view.a("blockedByFirewallRequest", (kotlin.jvm.functions.Function1) item10);
    }
}
