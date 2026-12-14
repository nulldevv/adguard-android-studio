package J3;

/** EventsManagerImpl.kt */
public final class u$e extends kotlin.jvm.internal.r implements t7.a {
    public final J3.u e;
    public final J3.b i;

    public u$e(J3.u item, J3.b item2) {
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
        J3.u item = this.e;
        J3.s item2 = J3.u.f(item);
        boolean flag = item2.f();
        if (flag) {
            J3.u item3 = this.e;
            J3.b item4 = this.i;
            J3.u.d(item3, item4, (J3.h) null);
            return;
        }
        J3.u$b item5 = J3.u.e();
        C3.n item6 = item5.a();
        J3.b item7 = this.i;
        String text = item7.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Skip sending event with name=");
        stringBuilder.append(text);
        stringBuilder.append(", permission restricted by user");
        String text2 = stringBuilder.toString();
        item6.debug(text2);
    }
}
