package j2;

/** IntegrationEmbryo.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.a {
    public final j2.b e;

    public b$a(j2.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = j2.b.Z1();
        j2.b item2 = this.e;
        String text = j2.b.R1(item2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append(" is initializing...");
        String text2 = stringBuilder.toString();
        item.info(text2);
        j2.b item3 = this.e;
        item3.b2();
        j2.b item4 = this.e;
        item4.g2();
        F2.n item5 = j2.b.Z1();
        j2.b item6 = this.e;
        String text3 = j2.b.R1(item6);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(text3);
        stringBuilder2.append(" is initialized");
        String text4 = stringBuilder2.toString();
        item5.info(text4);
    }
}
