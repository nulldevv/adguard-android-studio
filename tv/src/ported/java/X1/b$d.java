package X1;

/** TvLicenseOrTrialExpiredViewModel.kt */
public final class b$d extends kotlin.jvm.internal.r implements B6.a {
    public final X1.b e;

    public b$d(X1.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        X1.b item = this.e;
        d1.c item2 = X1.b.d(item);
        item2.D1(true);
        X1.b item3 = this.e;
        c4.h item4 = item3.h();
        X1.b item5 = this.e;
        X1.b$b item6 = X1.b.a(item5);
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item6);
    }
}
