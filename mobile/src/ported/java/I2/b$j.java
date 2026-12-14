package I2;

/** AboutLicenseViewModel.kt */
public final class b$j extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b e;

    public b$j(I2.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.b item = this.e;
        K0.a item2 = I2.b.e(item);
        N0.k item3 = item2.cb();
        I2.b item4 = this.e;
        K0.a item5 = I2.b.e(item4);
        N0.k item6 = item5.V4();
        boolean flag = kotlin.jvm.internal.p.b((Object) item6, (Object) item3);
        if (!flag) {
            return;
        }
        I2.b item7 = this.e;
        androidx.lifecycle.MutableLiveData mutableLiveData = item7.l();
        I2.b item8 = this.e;
        I2.b$d item9 = I2.b.f(item8, item6);
        mutableLiveData.postValue((Object) item9);
    }
}
