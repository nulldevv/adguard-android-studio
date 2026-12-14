package b2;
import w.b;
import p2.e;
import p2.O;
import p2.M;
import p2.K;
import b2.h$c;
import L2.c;
import B6.a;

/** TvDialogAddCustomServerViewModel.kt */
public final class h extends androidx.lifecycle.ViewModel {
    public final b a;
    public final e b;
    public final c4.h c;
    public android.os.Bundle d;
    public final y4.b e;
    public final K f;

    public h(b dnsFilteringManager, e bus, M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = dnsFilteringManager;
        this.b = bus;
        c4.h item = new c4.h();
        this.c = item;
        y4.b item2 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.e = item2;
        K item3 = threading.b("tv-add-custom-dns-server");
        this.f = item3;
    }

    public static final e a(b2.h item) {
        return item.b;
    }

    public static final y4.b b(b2.h item) {
        return item.e;
    }

    public static final b c(b2.h item) {
        return item.a;
    }

    public final void d(String name, java.util.List upstreams, c type) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) upstreams, "upstreams");
        kotlin.jvm.internal.p.f((Object) type, "type");
        K item = this.f;
        h$c item2 = new h$c(upstreams, name, type, this);
        ((O) item).a((a) item2);
    }

    public final void e() {
        this.d = null;
    }

    public final c4.h f() {
        return this.c;
    }

    public final android.os.Bundle g() {
        return this.d;
    }

    public final void h(android.os.Bundle bundle) {
        this.d = bundle;
    }
}
