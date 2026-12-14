package X2;

/** UserRulesViewModel.kt */
public final class c$r$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public c$r$a(Object object) {
        super(2, object, com.adguard.android.management.filtering.a.class, "replaceUserRules", "replaceUserRules(Ljava/util/List;Ljava/util/List;)V", 0);
    }

    public final void b(java.util.List p0, java.util.List p1) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        com.adguard.android.management.filtering.a item = (com.adguard.android.management.filtering.a) object;
        item.b1(p0, p1);
    }

    public Object invoke(Object object, Object object2) {
        java.util.List list = (java.util.List) object;
        java.util.List list2 = (java.util.List) object2;
        this.b(list, list2);
        e7.E item = e7.E.a;
        return item;
    }
}
