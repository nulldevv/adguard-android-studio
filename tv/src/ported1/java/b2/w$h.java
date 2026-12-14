package b2;

/** TvHomeViewModel.kt */
public final class w$h extends kotlin.jvm.internal.r implements B6.a {
    public final b2.w e;

    public w$h(b2.w item) {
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
        c4.h item2 = item.m();
        b2.w item3 = this.e;
        y4.a item4 = b2.w.e(item3);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item4);
    }
}
