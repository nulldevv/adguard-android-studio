package I2;

/** PreferencesViewModel.kt */
public final class P$c extends kotlin.jvm.internal.r implements t7.a {
    public final I2.P e;

    public P$c(I2.P item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.P item = this.e;
        g5.l item2 = item.G();
        I2.P item3 = this.e;
        a1.a item4 = I2.P.o(item3);
        com.adguard.android.storage.Theme theme = item4.e();
        I2.P item5 = this.e;
        a1.a item6 = I2.P.o(item5);
        boolean flag = item6.J3();
        I2.P$a item7 = new I2.P$a(theme, flag);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item7);
    }
}
