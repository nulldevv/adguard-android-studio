package I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$k extends kotlin.jvm.internal.r implements t7.a {
    public final I2.l e;

    public l$k(I2.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.l item = this.e;
        C5.b item2 = I2.l.a(item);
        item2.d();
        I2.l item3 = this.e;
        g5.l item4 = item3.j();
        I2.l item5 = this.e;
        C5.b item6 = I2.l.a(item5);
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item6);
        I2.l item7 = this.e;
        I2.l.e(item7);
    }
}
