package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$e extends kotlin.jvm.internal.r implements B6.a {
    public final b2.a e;
    public final H0.j i;

    public a$e(b2.a item, H0.j item2) {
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
        b2.a item = this.e;
        c4.h item2 = item.f();
        b2.a item3 = this.e;
        H0.j item4 = this.i;
        H0.i item5 = item4.a();
        b2.a$c item6 = b2.a.c(item3, item5);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item6);
    }
}
