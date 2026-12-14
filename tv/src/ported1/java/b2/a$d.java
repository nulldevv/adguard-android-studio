package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b2.a e;

    public a$d(b2.a item) {
        super(1);
        this.e = item;
    }

    public final String a(String text) {
        b2.a item = this.e;
        s1.h item2 = b2.a.a(item);
        if (text != null) {
            return item2.k(text);
        }
        return null;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
