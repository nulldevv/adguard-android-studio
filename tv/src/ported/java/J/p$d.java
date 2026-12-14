package J;

/** StorageImpExManagerImpl.kt */
public final class p$d extends kotlin.jvm.internal.r implements B6.a {
    public final J.p e;
    public final f0.c i;
    public final android.net.Uri j;

    public p$d(J.p item, f0.c item2, android.net.Uri uri) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = uri;
    }

    public final f0.b a() {
        F2.n item = J.p.p();
        item.info("Request \'export settings\' received, let\'s start");
        J.p item2 = this.e;
        J.d item3 = J.p.h(item2);
        g0.b item4 = item3.a();
        if (item4 != null) {
            J.p item5 = this.e;
            K.a item6 = J.p.d(item5);
            f0.c item7 = this.i;
            J.c item8 = item7.b();
            f0.c item9 = this.i;
            java.util.List list = item9.a();
            J.c item10 = item6.a(item8, list);
            J.p item11 = this.e;
            K.c item12 = J.p.g(item11);
            android.net.Uri uri = this.j;
            return item12.b(uri, item4, item10);
        }
        f0.b$b item13 = new f0.b$b("Actual Terminal is not found");
        return item13;
    }

    public Object invoke() {
        f0.b item = this.a();
        return item;
    }
}
