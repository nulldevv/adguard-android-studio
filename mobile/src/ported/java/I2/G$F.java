package I2;

/** HomeViewModel.kt */
public final class G$F extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G e;

    public G$F(I2.G item) {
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
        g5.l item2 = item.X();
        I2.G item3 = this.e;
        C5.a item4 = I2.G.s(item3);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item4);
    }
}
