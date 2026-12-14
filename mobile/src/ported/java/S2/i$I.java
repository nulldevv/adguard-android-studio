package S2;

/** SecurityCertificateViewModel.kt */
public final class i$I extends kotlin.jvm.internal.r implements t7.a {
    public final S2.i e;

    public i$I(S2.i item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I5.c item = I5.c.a;
        I5.b item2 = item.f();
        S2.i item3 = this.e;
        J.i item4 = S2.i.d(item3);
        J.l item5 = item4.B4();
        S2.i item6 = this.e;
        J.n item7 = S2.i.e(item6);
        int value = item7.b();
        boolean flag = item5.f();
        S2.i item8 = this.e;
        C5.b item9 = S2.i.c(item8);
        S2.i item10 = this.e;
        boolean flag2 = item5.d();
        S2.i$d item11 = S2.i.b(item10, item2, item5, value, flag, flag2);
        item9.e((Object) item11);
        S2.i item12 = this.e;
        g5.l item13 = item12.p();
        S2.i item14 = this.e;
        C5.b item15 = S2.i.c(item14);
        ((androidx.lifecycle.MutableLiveData) item13).postValue((Object) item15);
    }
}
