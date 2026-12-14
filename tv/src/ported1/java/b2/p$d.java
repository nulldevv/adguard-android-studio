package b2;

/** TvDialogPurchaseViewModel.kt */
public final class p$d extends kotlin.jvm.internal.r implements B6.a {
    public final b2.p e;

    public p$d(b2.p item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.p item = this.e;
        p2.G item2 = b2.p.a(item);
        if (item2 != null) {
            b2.p item3 = this.e;
            c4.h item4 = item3.g();
            b2.p$b$a item5 = b2.p$b$a.a;
            ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
            b2.p item6 = this.e;
            p2.K item7 = b2.p.c(item6);
            b2.p item8 = this.e;
            b2.p$d$a item9 = new b2.p$d$a(item8);
            ((p2.O) item7).a((B6.a) item9);
            return;
        }
    }
}
