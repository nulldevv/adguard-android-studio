package I2;

/** ImportSettingsByLinkViewModel.kt */
public final class L$j extends kotlin.jvm.internal.r implements t7.a {
    public final java.util.Map e;
    public final I2.L i;

    public L$j(java.util.Map map, I2.L item) {
        super(0);
        this.e = map;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        java.util.Map map = this.e;
        if (map != null) {
            I2.L item = this.i;
            m0.b item2 = I2.L.c(item);
            m0.a item3 = item2.b(map);
            if (item3 != null) {
                I2.L$f item4 = new I2.L$f(item3);
                I2.L item5 = this.i;
                I2.L.d(item5, item4, item3);
                I2.L item6 = this.i;
                C5.b item7 = I2.L.b(item6);
                item7.e((Object) item4);
                I2.L item8 = this.i;
                g5.l item9 = item8.j();
                ((androidx.lifecycle.MutableLiveData) item9).postValue((Object) item4);
                return;
            }
            I2.L item10 = this.i;
            g5.l item11 = item10.j();
            I2.L$b item12 = I2.L$b.a;
            ((androidx.lifecycle.MutableLiveData) item11).postValue((Object) item12);
            return;
        }
        I2.L item13 = this.i;
        g5.l item14 = item13.j();
        I2.L item15 = this.i;
        C5.b item16 = I2.L.b(item15);
        Object object = item16.a();
        ((androidx.lifecycle.MutableLiveData) item14).postValue(object);
    }
}
