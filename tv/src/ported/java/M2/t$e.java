package M2;

/** EventsManagerImpl.kt */
public final class t$e extends kotlin.jvm.internal.r implements B6.a {
    public final M2.t e;
    public final M2.b i;

    public t$e(M2.t item, M2.b item2) {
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
        M2.t item = this.e;
        M2.r item2 = M2.t.e(item);
        boolean flag = item2.h();
        if (flag) {
            M2.t item3 = this.e;
            M2.b item4 = this.i;
            M2.t.c(item3, item4, (M2.g) null);
            return;
        }
        M2.t$b item5 = M2.t.d();
        F2.n item6 = item5.a();
        M2.b item7 = this.i;
        String text = item7.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Skip sending event with name=");
        stringBuilder.append(text);
        stringBuilder.append(", permission restricted by user");
        String text2 = stringBuilder.toString();
        item6.debug(text2);
    }
}
