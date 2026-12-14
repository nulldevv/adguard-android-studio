package I2;

/** HomeViewModel.kt */
public final class G$q extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G e;

    public G$q(I2.G item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.G item = this.e;
        I2.G.G(item, (m3.H) null);
        I2.G item2 = this.e;
        C5.a item3 = I2.G.s(item2);
        Object object = item3.a();
        I2.G$m item4 = (I2.G$m) object;
        I2.G$o item5 = item4.d();
        I2.G$f item6 = item4.a();
        I2.G$f$a item7 = I2.G$f$a.a;
        boolean flag = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
        if (!flag) {
            I2.G item8 = this.e;
            C5.a item9 = I2.G.s(item8);
            T0.i item10 = item4.c();
            boolean flag2 = item4.b();
            I2.G$m item11 = new I2.G$m(item10, (I2.G$f) item7, item5, flag2);
            item9.b((Object) item11);
            I2.G item12 = this.e;
            g5.l item13 = item12.X();
            I2.G item14 = this.e;
            C5.a item15 = I2.G.s(item14);
            ((androidx.lifecycle.MutableLiveData) item13).postValue((Object) item15);
            return;
        }
    }
}
