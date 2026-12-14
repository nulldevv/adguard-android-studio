package I2;

/** AppsManagementViewModel.kt */
public final class k$n extends kotlin.jvm.internal.r implements t7.a {
    public final I2.k e;

    public k$n(I2.k item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.k item = this.e;
        C5.b item2 = I2.k.e(item);
        item2.d();
        I2.k item3 = this.e;
        g5.l item4 = item3.v();
        I2.k item5 = this.e;
        C5.b item6 = I2.k.e(item5);
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item6);
        I2.k item7 = this.e;
        I2.k.o(item7);
    }
}
