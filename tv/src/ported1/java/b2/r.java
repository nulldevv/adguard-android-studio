package b2;
import w.b;
import p2.O;
import p2.M;
import p2.K;
import c4.h;
import b2.r$b;
import B6.a;

/** TvDialogRemoveCustomServersViewModel.kt */
public final class r extends androidx.lifecycle.ViewModel {
    public final b a;
    public final h b;
    public final y4.b c;
    public final K d;

    public r(b dnsFilteringManager, M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) dnsFilteringManager, "dnsFilteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = dnsFilteringManager;
        h item = new h();
        this.b = item;
        y4.b item2 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.c = item2;
        K item3 = threading.b("remove-dns-custom-servers");
        this.d = item3;
    }

    public static final y4.b a(b2.r item) {
        return item.c;
    }

    public static final b b(b2.r item) {
        return item.a;
    }

    public final h c() {
        return this.b;
    }

    public final void d() {
        K item = this.d;
        r$b item2 = new r$b(this);
        ((O) item).a((a) item2);
    }

    public final void e(int value) {
        b item = this.a;
        item.r1(value);
        this.d();
    }
}
