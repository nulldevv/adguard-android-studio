package b2;

/** TvResetLicenseViewModel.kt */
public final class D$b extends kotlin.jvm.internal.r implements B6.a {
    public final b2.D e;

    public D$b(b2.D item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.D item = this.e;
        E0.a item2 = b2.D.a(item);
        H0.i item3 = item2.L1();
        b2.D item4 = this.e;
        E0.a item5 = b2.D.a(item4);
        H0.i item6 = item5.B0();
        boolean flag = kotlin.jvm.internal.p.a((Object) item6, (Object) item3);
        if (!flag) {
            return;
        }
        b2.D item7 = this.e;
        c4.h item8 = item7.b();
        b2.D$a item9 = new b2.D$a(true);
        ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item9);
    }
}
