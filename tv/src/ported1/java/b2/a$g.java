package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$g extends kotlin.jvm.internal.r implements B6.a {
    public final b2.a e;

    public a$g(b2.a item) {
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
        c4.h item2 = item.f();
        b2.a$c$b item3 = b2.a$c$b.a;
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item3);
        b2.a item4 = this.e;
        E0.a item5 = b2.a.b(item4);
        E0.a$a$b$b item6 = E0.a$a$b$b.a;
        E0.a$e$c item7 = new E0.a$e$c(0, 1, (kotlin.jvm.internal.h) null);
        H0.i item8 = item5.Y0((E0.a$a) item6, (E0.a$e) item7);
        b2.a item9 = this.e;
        c4.h item10 = item9.f();
        b2.a item11 = this.e;
        b2.a$c item12 = b2.a.c(item11, item8);
        ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item12);
    }
}
