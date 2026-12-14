package b2;

/** TvDialogRenewViewModel.kt */
public final class s$d extends kotlin.jvm.internal.r implements B6.a {
    public final b2.s e;

    public s$d(b2.s item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.s item = this.e;
        p2.G item2 = b2.s.a(item);
        if (item2 != null) {
            b2.s item3 = this.e;
            c4.h item4 = item3.h();
            b2.s$a$a item5 = b2.s$a$a.a;
            ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
            b2.s item6 = this.e;
            p2.K item7 = b2.s.c(item6);
            b2.s item8 = this.e;
            b2.s$d$a item9 = new b2.s$d$a(item8);
            ((p2.O) item7).a((B6.a) item9);
            return;
        }
    }
}
