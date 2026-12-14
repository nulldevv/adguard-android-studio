package X2;

/** UserRulesViewModel.kt */
public final class c$x extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final X2.a i;
    public final android.net.Uri j;

    public c$x(X2.c item, X2.a item2, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = uri;
    }

    public final X2.c$g a() {
        X2.c item = this.e;
        X2.c$f item2 = X2.c.k(item);
        X2.a item3 = this.i;
        android.net.Uri uri = this.j;
        X2.c$g item4 = item2.e(item3, uri);
        X2.c item5 = this.e;
        X2.a item6 = this.i;
        X2.c.Q(item5, item6, (w3.c) null, 2, (Object) null);
        return item4;
    }

    public Object invoke() {
        X2.c$g item = this.a();
        return item;
    }
}
