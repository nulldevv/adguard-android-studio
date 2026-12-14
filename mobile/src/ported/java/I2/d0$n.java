package I2;

/** UpdatesViewModel.kt */
public final class d0$n extends kotlin.jvm.internal.r implements t7.a {
    public final I2.d0 e;

    public d0$n(I2.d0 item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.d0 item = this.e;
        com.adguard.android.management.filtering.a item2 = item.w();
        boolean flag = item2.f8();
        if (flag) {
            I2.d0 item3 = this.e;
            I2.d0$i item4 = I2.d0$i.Filters;
            I2.d0.k(item3, item4);
            I2.d0 item5 = this.e;
            g5.l item6 = item5.x();
            I2.d0$f$c item7 = I2.d0$f$c.a;
            ((androidx.lifecycle.MutableLiveData) item6).postValue((Object) item7);
            I2.d0 item8 = this.e;
            k1.d item9 = item8.D();
            I2.d0 item10 = this.e;
            I2.d0$n$a item11 = new I2.d0$n$a(item10);
            ((M3.c) item9).c("filters-forced-with-locales", (kotlin.jvm.functions.Function1) item11);
            return;
        }
        I2.d0 item12 = this.e;
        g5.l item13 = item12.x();
        I2.d0$f$b item14 = I2.d0$f$b.a;
        ((androidx.lifecycle.MutableLiveData) item13).postValue((Object) item14);
    }
}
