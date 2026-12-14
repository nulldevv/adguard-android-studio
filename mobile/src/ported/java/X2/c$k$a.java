package X2;

/** UserRulesViewModel.kt */
public final class c$k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final X2.c e;

    public c$k$a(X2.c item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        X2.c item = this.e;
        com.adguard.android.management.filtering.a item2 = X2.c.g(item);
        item2.h0(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
