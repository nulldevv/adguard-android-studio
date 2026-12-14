package L;

/** StorageImpExManagerImpl.kt */
public final class r$f extends kotlin.jvm.internal.r implements t7.a {
    public final L.r e;
    public final j0.d i;
    public final android.net.Uri j;

    public r$f(L.r item, j0.d item2, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = uri;
    }

    public final j0.c a() {
        C3.n item = L.r.x();
        item.info("Request \'export settings\' received, let\'s start");
        L.r item2 = this.e;
        L.e item3 = L.r.m(item2);
        k0.b item4 = item3.c();
        if (item4 != null) {
            L.r item5 = this.e;
            M.a item6 = L.r.i(item5);
            j0.d item7 = this.i;
            L.d item8 = item7.b();
            j0.d item9 = this.i;
            java.util.List list = item9.a();
            L.d item10 = item6.a(item8, list);
            L.r item11 = this.e;
            M.c item12 = L.r.l(item11);
            android.net.Uri uri = this.j;
            return item12.a(uri, item4, item10);
        }
        j0.c$b item13 = new j0.c$b("Actual Terminal is not found");
        return item13;
    }

    public Object invoke() {
        j0.c item = this.a();
        return item;
    }
}
