package j2;

/** IntegrationEmbryo.kt */
public final class b$h extends kotlin.jvm.internal.r implements B6.a {
    public final j2.b e;

    public b$h(j2.b item) {
        super(0);
        this.e = item;
    }

    public final j2.d a() {
        F2.n item = j2.b.Z1();
        item.info("Request \'synchronize integration state\' is starting to process...");
        j2.b item2 = this.e;
        return item2.g2();
    }

    public Object invoke() {
        j2.d item = this.a();
        return item;
    }
}
