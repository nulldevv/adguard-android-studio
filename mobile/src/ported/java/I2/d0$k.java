package I2;

/** UpdatesViewModel.kt */
public final class d0$k extends kotlin.jvm.internal.r implements t7.a {
    public final I2.d0 e;

    public d0$k(I2.d0 item) {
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
        I2.d0$i item2 = I2.d0$i.Application;
        I2.d0.k(item, item2);
        long value = System.currentTimeMillis();
        I2.d0 item3 = this.e;
        g5.l item4 = item3.o();
        I2.d0$a$c item5 = I2.d0$a$c.a;
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
        I2.d0 item6 = this.e;
        k1.d item7 = item6.D();
        I2.d0 item8 = this.e;
        I2.d0$k$a item9 = new I2.d0$k$a(item8, value);
        ((M3.c) item7).c("application", (kotlin.jvm.functions.Function1) item9);
    }
}
