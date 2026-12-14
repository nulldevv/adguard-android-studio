package b2;

/** TvDialogAdGuardVpnQrViewModel.kt */
public final class g extends androidx.lifecycle.ViewModel {
    public static final b2.g$a c;
    public final s1.h a;
    public final c4.h b;

    static {
        b2.g$a item = new b2.g$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public g(s1.h links) {
        super();
        kotlin.jvm.internal.p.f((Object) links, "links");
        this.a = links;
        c4.h item = new c4.h();
        this.b = item;
    }

    public final c4.h a() {
        return this.b;
    }

    public final void b(String text) {
        if (text != null) {
            c4.h item = this.b;
            b2.g$b$a item2 = new b2.g$b$a(text);
            ((androidx.lifecycle.MutableLiveData) item).postValue((Object) item2);
            return;
        }
        s1.h item3 = this.a;
        String text2 = item3.w("tv_dialog_adguard_vpn_qr_view_model");
        c4.h item4 = this.b;
        b2.g$b$a item5 = new b2.g$b$a(text2);
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
    }
}
