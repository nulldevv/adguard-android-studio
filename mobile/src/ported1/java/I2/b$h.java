package I2;

/** AboutLicenseViewModel.kt */
public final class b$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I2.b e;

    public b$h(I2.b item) {
        super(1);
        this.e = item;
    }

    public final String a(String text) {
        I2.b item = this.e;
        D1.h item2 = I2.b.d(item);
        if (text != null) {
            return item2.Z(text);
        }
        return item2.Z("");
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
