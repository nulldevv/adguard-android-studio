package I2;

/** HomeViewModel.kt */
public final class G$H$a extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G e;

    public G$H$a(I2.G item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        I2.G item = this.e;
        j1.c item2 = I2.G.w(item);
        boolean flag = item2.G7();
        if (!flag) {
            return Boolean.valueOf(false);
        }
        I2.G item3 = this.e;
        boolean flag2 = I2.G.c(item3);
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
