package X2;

/** UserRulesViewModel.kt */
public final class c$u extends kotlin.jvm.internal.r implements t7.a {
    public final X2.c e;
    public final X2.a i;
    public final android.net.Uri j;

    public c$u(X2.c item, X2.a item2, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = uri;
    }

    public final X2.c$e a() {
        X2.c item = this.e;
        X2.c$f item2 = X2.c.k(item);
        X2.a item3 = this.i;
        android.net.Uri uri = this.j;
        return item2.b(item3, uri);
    }

    public Object invoke() {
        X2.c$e item = this.a();
        return item;
    }
}
