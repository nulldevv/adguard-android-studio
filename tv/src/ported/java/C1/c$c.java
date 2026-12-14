package C1;

/** BaseSplashActivity.kt */
public final class c$c extends kotlin.jvm.internal.r implements B6.a {
    public final Z1.a e;
    public final C1.c i;

    public c$c(Z1.a item, C1.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = C1.c.n();
        Z1.a item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("App is initialized, the first start-up step: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        C1.c item3 = this.i;
        D1.b item4 = C1.c.o(item3);
        C1.c item5 = this.i;
        Z1.a item6 = this.e;
        android.os.Bundle bundle = item5.w();
        item4.f((android.app.Activity) item5, item6, bundle);
    }
}
