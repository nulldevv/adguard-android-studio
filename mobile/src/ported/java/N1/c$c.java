package N1;

/** BaseSplashActivity.kt */
public final class c$c extends kotlin.jvm.internal.r implements t7.a {
    public final U2.a e;
    public final N1.c i;

    public c$c(U2.a item, N1.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = N1.c.u();
        U2.a item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App is initialized, the first start-up step: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        N1.c item3 = this.i;
        O1.c item4 = N1.c.v(item3);
        N1.c item5 = this.i;
        U2.a item6 = this.e;
        android.os.Bundle bundle = item5.D();
        item4.f((android.app.Activity) item5, item6, bundle);
    }
}
