package b2;

/** TvAddUserRuleViewModel.kt */
public final class d$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.d e;

    public d$b$a(b2.d item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        b2.d item = this.e;
        com.adguard.android.management.filtering.a item2 = b2.d.c(item);
        item2.t(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
