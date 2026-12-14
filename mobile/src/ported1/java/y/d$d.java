package y;
import y.d$d$b;
import y.d$d$a;
import y.d;
import m.b;
import e.l;

/** DnsFilteringManagerImpl.kt */
public final class d$d {
    public final d a;

    public d$d(d item) {
        this.a = item;
    }

    public final void a() {
        d item = this.a;
        b item2 = d.U0(item);
        d item3 = this.a;
        d$d$a item4 = new d$d$a(item3);
        item2.K9("dns_filtering", (m.a) item4);
    }

    public final void b() {
        d item = this.a;
        android.content.Context context = d.e2(item);
        int value = l.w5;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        d item2 = this.a;
        b item3 = d.U0(item2);
        d item4 = this.a;
        d$d$b item5 = new d$d$b(item4, text);
        item3.K9("dns_server", (m.a) item5);
    }

    public final void c() {
        this.a();
        this.b();
    }
}
