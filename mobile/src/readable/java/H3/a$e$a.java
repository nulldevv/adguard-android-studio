package H3;

import H3.a$e;
import H3.a$g;
import X3.a;
import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** DnsProvidersParser.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LH3/a$e$a;", "LX3/a;", "LH3/a$e;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH3/a$e;", "dns_servers_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a$e$a implements a {
    public a$e$a() {
    }

    public a$e$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public a$e b(c4.a view) {
        p.g(view, "view");
        Integer integer = view.b("providerId");
        int number;
        if (integer != null) {
            number = integer;
        } else {
            number = 0;
        }

        String text = view.p("name");
        if (text == null) {
            text = "";
        }

        String text2 = view.p("description");
        if (text2 == null) {
            text2 = "";
        }

        String text3 = view.p("logo");
        String text4 = view.p("homepage");
        List list = view.f("servers", a$g.g);
        List list2 = list;
        if (list == null) {
            list2 = q.m();
        }

        return new a$e(number, text, text2, text3, text4, list2);
    }
}
