package I2;

/** HomeViewModel.kt */
public final class G$x$a extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G e;

    public G$x$a(I2.G item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        I2.G item = this.e;
        C5.a item2 = I2.G.s(item);
        Object object = item2.a();
        I2.G$m item3 = (I2.G$m) object;
        T0.i item4 = item3.c();
        T0.i$d item5 = item4.f();
        T0.i$d item6 = T0.i$d.Started;
        if (item5 != item6) {
            return Boolean.valueOf(false);
        }
        I2.G item7 = this.e;
        boolean flag = item7.Y();
        if (flag) {
            return Boolean.valueOf(false);
        }
        I2.G item8 = this.e;
        boolean flag2 = I2.G.c(item8);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
