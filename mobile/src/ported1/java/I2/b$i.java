package I2;

/** AboutLicenseViewModel.kt */
public final class b$i extends kotlin.jvm.internal.r implements t7.a {
    public final I2.b e;
    public final boolean i;

    public b$i(I2.b item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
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
        androidx.lifecycle.MutableLiveData mutableLiveData = item4.l();
        I2.b item5 = this.e;
        I2.b$d item6 = I2.b.f(item5, item3);
        mutableLiveData.postValue((Object) item6);
        I2.b item7 = this.e;
        K0.a item8 = I2.b.e(item7);
        boolean flag = this.i;
        if (!flag) {
            K0.a$a$a item9 = K0.a$a$a.a;
            if (!flag) {
                K0.a$e$b item10 = K0.a$e$b.b;
                N0.k item11 = item8.l7((K0.a$a) item9, (K0.a$e) item10);
                I2.b item12 = this.e;
                androidx.lifecycle.MutableLiveData mutableLiveData2 = item12.l();
                I2.b item13 = this.e;
                I2.b$d item14 = I2.b.f(item13, item11);
                mutableLiveData2.postValue((Object) item14);
                return;
            }
            K0.a$e$c item15 = new K0.a$e$c(0, 1, (kotlin.jvm.internal.h) null);
            N0.k item16 = item8.l7((K0.a$a) item9, (K0.a$e) item15);
            I2.b item17 = this.e;
            androidx.lifecycle.MutableLiveData mutableLiveData3 = item17.l();
            I2.b item18 = this.e;
            I2.b$d item19 = I2.b.f(item18, item16);
            mutableLiveData3.postValue((Object) item19);
            return;
        }
        K0.a$a$b$b item20 = K0.a$a$b$b.a;
        if (!flag) {
            K0.a$e$b item21 = K0.a$e$b.b;
            N0.k item22 = item8.l7((K0.a$a) item20, (K0.a$e) item21);
            I2.b item23 = this.e;
            androidx.lifecycle.MutableLiveData mutableLiveData4 = item23.l();
            I2.b item24 = this.e;
            I2.b$d item25 = I2.b.f(item24, item22);
            mutableLiveData4.postValue((Object) item25);
            return;
        }
        K0.a$e$c item26 = new K0.a$e$c(0, 1, (kotlin.jvm.internal.h) null);
        N0.k item27 = item8.l7((K0.a$a) item20, (K0.a$e) item26);
        I2.b item28 = this.e;
        androidx.lifecycle.MutableLiveData mutableLiveData5 = item28.l();
        I2.b item29 = this.e;
        I2.b$d item30 = I2.b.f(item29, item27);
        mutableLiveData5.postValue((Object) item30);
    }
}
