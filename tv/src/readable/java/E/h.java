package E;

import E.h$A;
import E.h$B;
import E.h$C;
import E.h$D;
import E.h$E;
import E.h$F;
import E.h$G;
import E.h$H;
import E.h$I;
import E.h$c;
import E.h$d;
import E.h$f;
import E.h$g;
import E.h$i;
import E.h$n;
import E.h$r;
import E.h$s;
import E.h$t;
import E.h$u;
import E.h$w;
import E.h$x;
import E.h$y;
import E.h$z;
import a3.b;
import kotlin.jvm.internal.p;

/** FilteringLogEvents.kt */
@kotlin.Metadata(
    d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\u0013\n\u000b\f\r\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u0082\u0001\t\u001c\u001d\u001e\u001f !\"#$\u00a8\u0006%"},
    d2 = {"LE/h;", "La3/b;", "<init>", "()V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "e", "a", "b", "c", "d", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "LE/h$c;", "LE/h$d;", "LE/h$f;", "LE/h$h;", "LE/h$k;", "LE/h$n;", "LE/h$o;", "LE/h$r;", "LE/h$s;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class h implements b {
    public static final h$i e = new h$i(null);

    public h() {
    }

    public h(kotlin.jvm.internal.h value) {
        this();
    }

    public void serialize(f3.b view) {
        p.f(view, "view");
        if (this instanceof h$c) {
            view.a("blockedByFirewallRequest", new h$A(this));
        } else if (this instanceof h$d) {
            view.a("blockedByNetworkRuleRequest", new h$B(this));
        } else if (this instanceof h$f) {
            view.a("blockedGQuicRequest", new h$C(this));
        } else if (this instanceof E.h$h) {
            view.a("bypassedRequest", new h$D(this));
        } else if (this instanceof h$s) {
            view.a("whitelistedByNetworkRuleRequest", new h$E(this));
        } else if (this instanceof h$g) {
            view.a("blockedProxyRequest", new h$F(this));
        } else if (this instanceof h$b) {
            view.a("allowedProxyRequest", new h$G(this));
        } else if (this instanceof h$m) {
            view.a("metaModifiedProxyRequest", new h$H(this));
        } else if (this instanceof h$j) {
            view.a("contentModifiedProxyRequest", new h$I(this));
        } else if (this instanceof h$q) {
            view.a("regularProxyRequest", new h$t(this));
        } else if (this instanceof h$l) {
            view.a("failedProxyRequest", new h$u(this));
        } else if (this instanceof h$r) {
            view.a("removedHtmlElement", new h$v(this));
        } else if (this instanceof h$n) {
            view.a("modifiedCookie", new h$w(this));
        } else if (this instanceof h$e) {
            view.a("blockedDnsRequest", new h$x(this));
        } else if (this instanceof h$a) {
            view.a("allowedDnsRequest", new h$y(this));
        } else if (this instanceof E.h$p) {
            view.a("regularDnsRequest", new h$z(this));
        }
    }
}
