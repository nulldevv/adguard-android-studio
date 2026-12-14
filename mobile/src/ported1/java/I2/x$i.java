package I2;

/** FilterDetailsViewModel.kt */
public final class x$i extends kotlin.jvm.internal.r implements t7.a {
    public final I2.x e;
    public final p1.d i;
    public final boolean j;

    public x$i(I2.x item, p1.d item2, boolean flag) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.x item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.x.a(item);
        p1.d item3 = this.i;
        boolean flag = this.j;
        boolean flag2 = t2.a.b(item2, item3, flag);
        if (!flag2) {
            I2.x item4 = this.e;
            com.adguard.android.management.filtering.a item5 = I2.x.a(item4);
            p1.d item6 = this.i;
            boolean flag3 = this.j;
            item5.Y9(item6, flag3);
            I2.x item7 = this.e;
            p1.d item8 = this.i;
            int value = item8.b();
            I2.x.b(item7, value);
            return;
        }
        I2.x item9 = this.e;
        androidx.lifecycle.MutableLiveData mutableLiveData = item9.e();
        p1.d item10 = this.i;
        java.util.List list = f7.q.e((Object) item10);
        p1.d item11 = this.i;
        I2.x$b$b item12 = new I2.x$b$b(list, item11);
        mutableLiveData.postValue((Object) item12);
    }
}
