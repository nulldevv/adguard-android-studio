package k;

import X3.a;
import f7.q;
import java.util.List;
import k.b$a$c;
import k.b$a$d;
import k.b$a$e;
import k.b$a$f;
import k.b$a$g;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** RawData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"Lk/b$a;", "LX3/a;", "Lk/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lk/b;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a implements a {
    public b$a() {
    }

    public b$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public b b(c4.a view) {
        p.g(view, "view");
        List list = view.m("cb_filter_default", b$a$f.e);
        List list2 = null;
        if (list != null) {
            list = q.i0(list);
        } else {
            list = null;
        }

        List list3 = view.m("cb_filter_custom", k.b$a$b.e);
        if (list3 != null) {
            list3 = q.i0(list3);
        } else {
            list3 = null;
        }

        List list4 = view.m("dns_filter_list", b$a$d.e);
        if (list4 != null) {
            list4 = q.i0(list4);
        } else {
            list4 = null;
        }

        List list5 = view.m("disabled_apps", b$a$c.e);
        if (list5 != null) {
            list5 = q.i0(list5);
        } else {
            list5 = null;
        }

        List list6 = view.m("user_rules", b$a$g.e);
        if (list6 != null) {
            list6 = q.i0(list6);
        } else {
            list6 = null;
        }

        List list7 = view.m("dns_user_rules", b$a$e.e);
        if (list7 != null) {
            list7 = q.i0(list7);
        } else {
            list7 = null;
        }

        List list8 = view.m("allowlist_rules", k.b$a$a.e);
        if (list8 != null) {
            list2 = q.i0(list8);
        }

        return new b(
            view.p("license"),
            view.g("cb_filter_default_override"),
            list,
            view.g("cb_filter_custom_override"),
            list3,
            list4,
            view.g("dns_filter_list_override"),
            view.b("dns_server_id"),
            view.b("stealth_mode"),
            list5,
            view.g("browsing_security"),
            view.g("user_rules_override"),
            list6,
            view.g("dns_user_rules_override"),
            list7,
            list2,
            view.g("disable_youtube_feature"),
            view.g("disable_integration_feature"),
            view.g("disable_security_related_features"),
            view.g("disable_pause_protection_feature"),
            view.g("simplified_ui_mode")
        );
    }
}
