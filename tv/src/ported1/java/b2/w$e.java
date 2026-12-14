package b2;

/** TvHomeViewModel.kt */
public final class w$e extends kotlin.jvm.internal.r implements B6.a {
    public final N0.i e;
    public final b2.w i;

    public w$e(N0.i item, b2.w item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = b2.w.c();
        N0.i item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The protection state info received: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        b2.w item3 = this.i;
        y4.a item4 = b2.w.e(item3);
        N0.i item5 = this.e;
        item4.b((Object) item5);
        b2.w item6 = this.i;
        c4.h item7 = item6.m();
        b2.w item8 = this.i;
        y4.a item9 = b2.w.e(item8);
        ((androidx.lifecycle.MutableLiveData) item7).postValue((Object) item9);
    }
}
