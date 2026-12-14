package I2;

/** HomeViewModel.kt */
public final class G$w extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G e;
    public final N0.l i;

    public G$w(I2.G item, N0.l item2) {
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
        I2.G item = this.e;
        C5.a item2 = I2.G.s(item);
        Object object = item2.a();
        I2.G$m item3 = (I2.G$m) object;
        I2.G item4 = this.e;
        C5.a item5 = I2.G.s(item4);
        T0.i item6 = item3.c();
        I2.G$f item7 = item3.a();
        I2.G item8 = this.e;
        N0.l item9 = this.i;
        N0.k item10 = item9.a();
        I2.G$o item11 = I2.G.v(item8, item10);
        N0.l item12 = this.i;
        N0.k item13 = item12.a();
        boolean flag = M0.a.a(item13);
        if (flag) {
            I2.G$m item14 = new I2.G$m(item6, item7, item11, false);
            item5.b((Object) item14);
            I2.G item15 = this.e;
            g5.l item16 = item15.X();
            I2.G item17 = this.e;
            C5.a item18 = I2.G.s(item17);
            ((androidx.lifecycle.MutableLiveData) item16).postValue((Object) item18);
            return;
        }
        I2.G item19 = this.e;
        boolean flag2 = I2.G.F(item19);
        if (!flag2) {
            I2.G$m item20 = new I2.G$m(item6, item7, item11, false);
            item5.b((Object) item20);
            I2.G item21 = this.e;
            g5.l item22 = item21.X();
            I2.G item23 = this.e;
            C5.a item24 = I2.G.s(item23);
            ((androidx.lifecycle.MutableLiveData) item22).postValue((Object) item24);
            return;
        }
        I2.G$m item25 = new I2.G$m(item6, item7, item11, true);
        item5.b((Object) item25);
        I2.G item26 = this.e;
        g5.l item27 = item26.X();
        I2.G item28 = this.e;
        C5.a item29 = I2.G.s(item28);
        ((androidx.lifecycle.MutableLiveData) item27).postValue((Object) item29);
    }
}
