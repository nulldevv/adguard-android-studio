package b2;

/** TvLogInLicenseKeyViewModel.kt */
public final class x$a extends kotlin.jvm.internal.r implements B6.a {
    public final b2.x e;
    public final String i;

    public x$a(b2.x item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.x item = this.e;
        c4.h item2 = item.c();
        b2.x item3 = this.e;
        E0.a item4 = b2.x.a(item3);
        String text = this.i;
        H0.d item5 = item4.O(text);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item5);
    }
}
