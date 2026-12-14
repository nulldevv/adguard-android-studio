package I2;

/** FiltersGroupViewModel.kt */
public final class z$o extends kotlin.jvm.internal.r implements t7.a {
    public final I2.z e;
    public final p1.d i;
    public final boolean j;
    public final com.adguard.android.model.filter.FilterGroup k;

    public z$o(I2.z item, p1.d item2, boolean flag, com.adguard.android.model.filter.FilterGroup filterGroup) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = flag;
        this.k = filterGroup;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.z item = this.e;
        com.adguard.android.management.filtering.a item2 = I2.z.d(item);
        p1.d item3 = this.i;
        boolean flag = this.j;
        boolean flag2 = t2.a.b(item2, item3, flag);
        if (!flag2) {
            I2.z item4 = this.e;
            com.adguard.android.management.filtering.a item5 = I2.z.d(item4);
            p1.d item6 = this.i;
            boolean flag3 = this.j;
            item5.Y9(item6, flag3);
            I2.z item7 = this.e;
            com.adguard.android.model.filter.FilterGroup filterGroup = this.k;
            I2.z.e(item7, filterGroup, false);
            return;
        }
        I2.z item8 = this.e;
        androidx.lifecycle.MutableLiveData mutableLiveData = item8.k();
        p1.d item9 = this.i;
        java.util.List list = f7.q.e((Object) item9);
        p1.d item10 = this.i;
        p1.a item11 = item10.a();
        com.adguard.android.model.filter.FilterGroup filterGroup2 = item11.c();
        I2.z$b$b item12 = new I2.z$b$b(list, filterGroup2);
        mutableLiveData.postValue((Object) item12);
    }
}
