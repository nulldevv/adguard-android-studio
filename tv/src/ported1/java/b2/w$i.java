package b2;

/** TvHomeViewModel.kt */
public final class w$i extends kotlin.jvm.internal.r implements B6.a {
    public final b2.w e;

    public w$i(b2.w item) {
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
        y4.b item2 = b2.w.g(item);
        b2.w item3 = this.e;
        b2.w$c item4 = b2.w.f(item3);
        item2.d((Object) item4);
        b2.w item5 = this.e;
        c4.h item6 = item5.o();
        b2.w item7 = this.e;
        y4.b item8 = b2.w.g(item7);
        ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item8);
    }
}
