package e3;

/** IntegrationEmbryo.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final e3.b e;

    public b$a(e3.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = e3.b.s6();
        e3.b item2 = this.e;
        String text = e3.b.R0(item2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append(" is initializing...");
        String text2 = stringBuilder.toString();
        item.info(text2);
        e3.b item3 = this.e;
        item3.o7();
        e3.b item4 = this.e;
        item4.xb();
        C3.n item5 = e3.b.s6();
        e3.b item6 = this.e;
        String text3 = e3.b.R0(item6);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(text3);
        stringBuilder2.append(" is initialized");
        String text4 = stringBuilder2.toString();
        item5.info(text4);
    }
}
