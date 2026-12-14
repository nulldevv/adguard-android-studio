package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final b2.a e;

    public a$f(b2.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.a item = this.e;
        E0.a item2 = b2.a.b(item);
        H0.i item3 = item2.L1();
        b2.a item4 = this.e;
        c4.h item5 = item4.f();
        b2.a item6 = this.e;
        b2.a$c item7 = b2.a.c(item6, item3);
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item7);
        b2.a item8 = this.e;
        E0.a item9 = b2.a.b(item8);
        E0.a$a$b$b item10 = E0.a$a$b$b.a;
        E0.a$e$c item11 = new E0.a$e$c(0, 1, (kotlin.jvm.internal.h) null);
        H0.i item12 = item9.Y0((E0.a$a) item10, (E0.a$e) item11);
        b2.a item13 = this.e;
        c4.h item14 = item13.f();
        b2.a item15 = this.e;
        b2.a$c item16 = b2.a.c(item15, item12);
        ((androidx.lifecycle.MutableLiveData) item14).postValue((Object) item16);
    }
}
