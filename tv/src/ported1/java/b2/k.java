package b2;

/** TvDialogAllowlistRemoveItemViewModel.kt */
public final class k extends androidx.lifecycle.ViewModel {
    public final com.adguard.android.management.filtering.a a;
    public final c4.h b;
    public final y4.b c;
    public final p2.K d;

    public k(com.adguard.android.management.filtering.a filteringManager, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) filteringManager, "filteringManager");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = filteringManager;
        c4.h item = new c4.h();
        this.b = item;
        y4.b item2 = new y4.b((Object) null, 1, (kotlin.jvm.internal.h) null);
        this.c = item2;
        p2.K item3 = threading.b("tv-allow-list-remove-item-view-model");
        this.d = item3;
    }

    public static final java.util.List a(b2.k item) {
        return item.e();
    }

    public static final y4.b b(b2.k item) {
        return item.c;
    }

    public static final java.util.List c(b2.k item) {
        return item.g();
    }

    public static final com.adguard.android.management.filtering.a d(b2.k item) {
        return item.a;
    }

    private final java.util.List e() {
        com.adguard.android.management.filtering.a item = this.a;
        String text = item.v1();
        return A2.e.e((CharSequence) text, "\n", false, 2, (Object) null);
    }

    public final c4.h f() {
        return this.b;
    }

    public final java.util.List g() {
        com.adguard.android.management.filtering.a item = this.a;
        String text = item.r0();
        return A2.e.e((CharSequence) text, "\n", false, 2, (Object) null);
    }

    public final void h() {
        p2.K item = this.d;
        b2.k$b item2 = new b2.k$b(this);
        ((p2.O) item).a((B6.a) item2);
    }

    public final void i(String rule) {
        kotlin.jvm.internal.p.f((Object) rule, "rule");
        p2.K item = this.d;
        b2.k$c item2 = new b2.k$c(this, rule);
        ((p2.O) item).a((B6.a) item2);
    }
}
