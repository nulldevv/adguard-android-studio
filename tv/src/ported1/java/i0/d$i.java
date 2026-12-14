package i0;

/** IntegrationManagerImpl.kt */
public final class d$i extends kotlin.jvm.internal.r implements B6.a {
    public final i0.d e;

    public d$i(i0.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        j2.b$b item = j2.b.l;
        F2.n item2 = i0.d.j2();
        item2.info("Request \'resynchronize protection functionality state\' is starting to process...");
        i0.d item3 = this.e;
        i0.e item4 = i0.d.p2(item3);
        if (item4 != null) {
            F2.n item5 = i0.d.j2();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'resynchronize protection functionality state\' is finished, state: ");
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            item5.info(text);
            return;
        }
        F2.n item6 = i0.d.j2();
        item6.warn("Protection functionality state is unavailable, won\'t react");
    }
}
