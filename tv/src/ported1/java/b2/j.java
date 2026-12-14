package b2;

/** TvDialogAllowlistAddItemViewModel.kt */
public final class j extends androidx.lifecycle.ViewModel {
    public final com.adguard.android.management.filtering.a a;
    public final p2.K b;

    public j(com.adguard.android.management.filtering.a filteringManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = filteringManager;
        p2.K item = threading.b("tv-allow-list-add-item-view-model");
        this.b = item;
    }

    public static final java.util.List a(b2.j item) {
        return item.d();
    }

    public static final com.adguard.android.management.filtering.a b(b2.j item) {
        return item.a;
    }

    public final p2.r c(String text) {
        p2.K item = this.b;
        b2.j$a item2 = new b2.j$a(text, this);
        return p2.P.a((p2.O) item, (B6.a) item2);
    }

    public final java.util.List d() {
        com.adguard.android.management.filtering.a item = this.a;
        String text = item.v1();
        return A2.e.e((CharSequence) text, "\n", false, 2, (Object) null);
    }
}
