package X2;

/** UserRulesViewModel.kt */
public final class c$r extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final String i;
    public final String j;
    public final boolean k;

    public c$r(X2.c item, String text, String text2, boolean flag) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = text2;
        this.k = flag;
    }

    public final X2.c$c a() {
        X2.c item = this.e;
        String text = this.i;
        String text2 = this.j;
        boolean flag = this.k;
        com.adguard.android.management.filtering.a item2 = X2.c.g(item);
        java.util.List list = item2.a();
        X2.c item3 = this.e;
        com.adguard.android.management.filtering.a item4 = X2.c.g(item3);
        java.util.List list2 = item4.c();
        X2.c item5 = this.e;
        com.adguard.android.management.filtering.a item6 = X2.c.g(item5);
        X2.c$r$a item7 = new X2.c$r$a((Object) item6);
        return X2.c.d(item, text, text2, flag, list, list2, (kotlin.jvm.functions.Function2) item7);
    }

    public Object invoke() {
        X2.c$c item = this.a();
        return item;
    }
}
