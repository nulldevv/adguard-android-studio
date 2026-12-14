package n0;

/** IntegrationManagerImpl.kt */
public final class c$i extends kotlin.jvm.internal.r implements t7.a {
    public final n0.c e;

    public c$i(n0.c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        e3.b$b item = e3.b.l;
        C3.n item2 = n0.c.Ab();
        item2.info("Request \'resynchronize protection functionality state\' is starting to process...");
        n0.c item3 = this.e;
        n0.d item4 = n0.c.Gb(item3);
        if (item4 != null) {
            C3.n item5 = n0.c.Ab();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Request \'resynchronize protection functionality state\' is finished, state: ");
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            item5.info(text);
            return;
        }
        C3.n item6 = n0.c.Ab();
        item6.warn("Protection functionality state is unavailable, won\'t react");
    }
}
