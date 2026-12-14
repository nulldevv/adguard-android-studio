package X2;

/** UserRulesViewModel.kt */
public final class c$B$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$B$a(Object object) {
        super(1, object, com.adguard.android.management.filtering.a.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
    }

    public final void b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.management.filtering.a item = (com.adguard.android.management.filtering.a) object;
        item.g3(p0);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.b(text);
        e7.E item = e7.E.a;
        return item;
    }
}
