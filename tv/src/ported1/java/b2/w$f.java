package b2;

/** TvHomeViewModel.kt */
public final class w$f extends kotlin.jvm.internal.r implements B6.a {
    public final b2.w e;

    public w$f(b2.w item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        b2.w item = this.e;
        E0.a item2 = b2.w.d(item);
        H0.i item3 = E0.a$b.a(item2, (E0.a$a) null, (E0.a$e) null, 3, (Object) null);
        F0.b item4 = G0.a.b(item3);
        b2.w item5 = this.e;
        y4.b item6 = b2.w.a(item5);
        Object object = item6.a();
        boolean flag = kotlin.jvm.internal.p.a((Object) item4, object);
        if (!flag) {
            b2.w item7 = this.e;
            y4.b item8 = b2.w.a(item7);
            item8.d((Object) item4);
            b2.w item9 = this.e;
            c4.h item10 = item9.l();
            ((androidx.lifecycle.MutableLiveData) item10).postValue((Object) item4);
            return;
        }
    }
}
