package I2;

/** UpdatesViewModel.kt */
public final class d0$m$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final I2.d0 e;
    public final I2.d0$e i;

    public d0$m$a$a(I2.d0 item, I2.d0$e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.d0 item = this.e;
        g5.l item2 = item.u();
        I2.d0$e item3 = this.i;
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item3);
        I2.d0 item4 = this.e;
        I2.d0$i item5 = I2.d0$i.Extensions;
        I2.d0.j(item4, item5);
    }
}
