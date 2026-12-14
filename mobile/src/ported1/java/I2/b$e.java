package I2;

/** AboutLicenseViewModel.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b e;
    public final String i;

    public b$e(I2.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final N0.f a() {
        I2.b item = this.e;
        K0.a item2 = I2.b.e(item);
        String text = this.i;
        N0.f item3 = item2.Y1(text);
        I2.b item4 = this.e;
        C3.n item5 = I2.b.c();
        String text2 = I2.b.g(item4, item3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("license activation state is: ");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        item5.debug(text3);
        return item3;
    }

    public Object invoke() {
        N0.f item = this.a();
        return item;
    }
}
