package w;
import w.c$d$b;
import w.c$d$a;
import w.c;
import k.b;
import e.j;

/** DnsFilteringManagerImpl.kt */
public final class c$d {
    public final c a;

    public c$d(c item) {
        this.a = item;
    }

    public final void a() {
        c item = this.a;
        b item2 = c.S1(item);
        c item3 = this.a;
        c$d$a item4 = new c$d$a(item3);
        item2.T0("dns_filtering", (k.a) item4);
    }

    public final void b() {
        c item = this.a;
        android.content.Context context = c.U1(item);
        int value = j.N;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        c item2 = this.a;
        b item3 = c.S1(item2);
        c item4 = this.a;
        c$d$b item5 = new c$d$b(item4, text);
        item3.T0("dns_server", (k.a) item5);
    }

    public final void c() {
        this.a();
        this.b();
    }
}
